package cl.biosur.app.data.repository

import cl.biosur.app.data.local.dao.UserDao
import cl.biosur.app.data.local.entity.UserEntity
import cl.biosur.app.data.model.Resource
import cl.biosur.app.data.model.UserRole
import cl.biosur.app.data.remote.BiosurApiService
import cl.biosur.app.data.remote.PasswordRecoveryDto
import cl.biosur.app.data.remote.UserUpdateDto
import cl.biosur.app.util.SessionManager
import kotlinx.coroutines.flow.Flow

class AuthRepository(
    private val userDao: UserDao,
    private val apiService: BiosurApiService
) {

    suspend fun login(email: String, password: String): Resource<UserEntity> {
        val trimmedEmail = email.trim().lowercase()
        val hash = SessionManager.hashPassword(password, trimmedEmail)

        return try {
            val response = apiService.login(UserEntity(email = trimmedEmail, passwordHash = hash, fullName = "", role = ""))
            if (response.isSuccessful && response.body() != null) {
                val user = response.body()!!
                SessionManager.saveSession(user.id, user.email, user.role, user.fullName)
                Resource.Success(user)
            } else {
                checkLocalLogin(trimmedEmail, hash)
            }
        } catch (_: Exception) {
            checkLocalLogin(trimmedEmail, hash)
        }
    }

    private suspend fun checkLocalLogin(email: String, hash: String): Resource<UserEntity> {
        return try {
            val localUser: UserEntity? = userDao.findByEmail(email)
            if (localUser != null && localUser.passwordHash.contentEquals(hash)) {
                if (!localUser.active) {
                    Resource.Error("Cuenta inactiva")
                } else {
                    SessionManager.saveSession(localUser.id, localUser.email, localUser.role, localUser.fullName)
                    Resource.Success(localUser)
                }
            } else {
                Resource.Error("Credenciales inválidas o sin conexión")
            }
        } catch (ex: Exception) {
            Resource.Error("Error controlado: ${ex.localizedMessage}")
        }
    }

    suspend fun createSupervisorAccount(
        email: String,
        password: String,
        fullName: String
    ): Long {
        require(email.isNotBlank() && password.length >= 6) {
            "Email inválido o contraseña muy corta (mín 6 caracteres)"
        }
        val trimmedEmail = email.trim().lowercase()
        val hash = SessionManager.hashPassword(password, trimmedEmail)
        val user = UserEntity(
            email = trimmedEmail,
            passwordHash = hash,
            fullName = fullName,
            role = UserRole.SUPERVISOR.value
        )
        val id = userDao.insert(user)
        try {
            apiService.register(user)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return id
    }

    suspend fun register(email: String, password: String, fullName: String, phone: String, role: String): Resource<UserEntity> {
        return try {
            val trimmedEmail = email.trim().lowercase()
            
            // Validar si ya existe localmente
            val existing = userDao.findByEmail(trimmedEmail)
            if (existing != null) {
                return Resource.Error("Este correo electrónico ya está registrado en el sistema")
            }

            val hash = SessionManager.hashPassword(password, trimmedEmail)
            val user = UserEntity(
                email = trimmedEmail,
                passwordHash = hash,
                fullName = fullName,
                phone = phone,
                role = role
            )
            val remoteUser = try {
                apiService.register(user)
            } catch (_: Exception) {
                user
            }
            val id = userDao.insert(remoteUser)
            val savedUser = remoteUser.copy(id = if (remoteUser.id == 0L) id else remoteUser.id)
            SessionManager.saveSession(savedUser.id, savedUser.email, savedUser.role, savedUser.fullName)
            Resource.Success(savedUser)
        } catch (e: Exception) {
            if (e.message?.contains("UNIQUE constraint failed") == true) {
                Resource.Error("Este correo electrónico ya está registrado")
            } else {
                Resource.Error("Error al registrar usuario: ${e.localizedMessage}")
            }
        }
    }

    suspend fun recoverPassword(email: String, newPassword: String): Resource<Boolean> {
        return try {
            val trimmedEmail = email.trim().lowercase()
            val hash = SessionManager.hashPassword(newPassword, trimmedEmail)
            val response = apiService.recoverPassword(PasswordRecoveryDto(email = trimmedEmail, newPassword = hash))
            if (response.isSuccessful) {
                Resource.Success(true)
            } else {
                Resource.Error("No se pudo recuperar la contraseña en el servidor")
            }
        } catch (e: Exception) {
            Resource.Error("Error de red al recuperar contraseña: ${e.localizedMessage}")
        }
    }

    suspend fun updateUserProfile(userId: Long, fullName: String, phone: String, role: String): Resource<UserEntity> {
        return try {
            val response = apiService.updateUser(userId, UserUpdateDto(fullName = fullName, phone = phone, role = role))
            if (response.isSuccessful && response.body() != null) {
                val updated = response.body()!!
                val local: UserEntity? = userDao.findById(userId)
                if (local != null) {
                    userDao.update(local.copy(fullName = fullName, phone = phone, role = role))
                }
                Resource.Success(updated)
            } else {
                Resource.Error("Error al actualizar perfil en el servidor")
            }
        } catch (e: Exception) {
            Resource.Error("Error de red al actualizar perfil: ${e.localizedMessage}")
        }
    }

    suspend fun toggleActive(userId: Long, active: Boolean) {
        userDao.setActive(userId, active)
    }

    fun observeSupervisors(): Flow<List<UserEntity>> = userDao.observeSupervisors()
    fun observeSupervisorCount(): Flow<Int> = userDao.observeSupervisorCount()

    fun logout() = SessionManager.clear()
}
