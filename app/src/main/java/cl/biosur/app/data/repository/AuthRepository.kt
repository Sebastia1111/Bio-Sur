package cl.biosur.app.data.repository

import cl.biosur.app.data.local.dao.UserDao
import cl.biosur.app.data.local.entity.UserEntity
import cl.biosur.app.data.model.UserRole
import cl.biosur.app.data.remote.BiosurApiService
import cl.biosur.app.util.SessionManager
import kotlinx.coroutines.flow.Flow

class AuthRepository(
    private val userDao: UserDao,
    private val apiService: BiosurApiService,
    private val sessionManager: SessionManager
) {

    suspend fun login(email: String, password: String): LoginResult {
        val trimmedEmail = email.trim().lowercase()
        val hash = SessionManager.hashPassword(password, trimmedEmail)

        try {
            val response = apiService.login(UserEntity(email = trimmedEmail, passwordHash = hash, fullName = "", role = ""))
            if (response.isSuccessful && response.body() != null) {
                val user = response.body()!!
                SessionManager.saveSession(user.id, user.email, user.role, user.fullName)
                return LoginResult.Success(user)
            }
        } catch (e: Exception) {
            // Offline fallback
        }

        val user = userDao.findByEmail(trimmedEmail)
            ?: return LoginResult.Error("Usuario no encontrado")
        if (!user.active) return LoginResult.Error("Cuenta inactiva")
        if (!hash.contentEquals(user.passwordHash)) {
            return LoginResult.Error("Contraseña incorrecta")
        }
        SessionManager.saveSession(user.id, user.email, user.role, user.fullName)
        return LoginResult.Success(user)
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
            apiService.createUser(user.copy(id = id))
        } catch (e: Exception) {
            // Offline
        }
        return id
    }

    suspend fun toggleActive(userId: Long, active: Boolean) {
        userDao.setActive(userId, active)
    }

    fun observeSupervisors(): Flow<List<UserEntity>> = userDao.observeSupervisors()
    fun observeSupervisorCount(): Flow<Int> = userDao.observeSupervisorCount()

    fun logout() = SessionManager.clear()

    sealed interface LoginResult {
        data class Success(val user: UserEntity) : LoginResult
        data class Error(val message: String) : LoginResult
    }
}
