package cl.biosur.app

import android.app.Application
import cl.biosur.app.data.local.BiosurDatabase
import cl.biosur.app.data.local.entity.UserEntity
import cl.biosur.app.data.model.UserRole
import cl.biosur.app.util.BiosurAppContextHolder
import cl.biosur.app.util.OfflineManager
import cl.biosur.app.util.SessionManager
import cl.biosur.app.util.ThemeManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch


class BiosurApp : Application() {

    override fun onCreate() {
        super.onCreate()
        BiosurAppContextHolder.init(this)
        ThemeManager.init(this)
        OfflineManager.init(this)
        ensureDefaultAccounts()
    }


    private fun ensureDefaultAccounts() {
        appScope.launch {
            try {
                val userDao = BiosurDatabase.get(this@BiosurApp).userDao()

                // Cuenta Empresa
                val adminEmail = "admin@biosur.cl"
                if (userDao.findByEmail(adminEmail) == null) {
                    val hash = SessionManager.hashPassword("biosur2024", adminEmail)
                    userDao.insert(
                        UserEntity(
                            email = adminEmail,
                            passwordHash = hash,
                            fullName = "Empresa BIOSUR",
                            role = UserRole.COMPANY.value
                        )
                    )
                }

                // Cuenta Supervisor
                val supEmail = "supervisor@biosur.cl"
                if (userDao.findByEmail(supEmail) == null) {
                    val hash = SessionManager.hashPassword("biosur2024", supEmail)
                    userDao.insert(
                        UserEntity(
                            email = supEmail,
                            passwordHash = hash,
                            fullName = "Supervisor Terreno",
                            role = UserRole.SUPERVISOR.value
                        )
                    )
                }

                // Cuenta Operario
                val opEmail = "operario@biosur.cl"
                if (userDao.findByEmail(opEmail) == null) {
                    val hash = SessionManager.hashPassword("biosur2024", opEmail)
                    userDao.insert(
                        UserEntity(
                            email = opEmail,
                            passwordHash = hash,
                            fullName = "Operario Terreno",
                            role = UserRole.OPERARIO.value
                        )
                    )
                }

                // Cuenta Cliente
                val cliEmail = "cliente@biosur.cl"
                if (userDao.findByEmail(cliEmail) == null) {
                    val hash = SessionManager.hashPassword("biosur2024", cliEmail)
                    userDao.insert(
                        UserEntity(
                            email = cliEmail,
                            passwordHash = hash,
                            fullName = "Cliente BIOSUR",
                            role = UserRole.CLIENTE.value
                        )
                    )
                }
            } catch (e: Throwable) {
                e.printStackTrace()
            }
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: BiosurApp? = null

        fun get(): BiosurApp = INSTANCE ?: error("BiosurApp no inicializada")

        val appScope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }

    init {
        INSTANCE = this
    }
}
