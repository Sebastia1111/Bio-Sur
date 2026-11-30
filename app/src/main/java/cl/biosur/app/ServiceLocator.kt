package cl.biosur.app

import cl.biosur.app.data.local.BiosurDatabase
import cl.biosur.app.data.remote.RetrofitClient
import cl.biosur.app.data.repository.AuthRepository
import cl.biosur.app.data.repository.CompanyRepository
import cl.biosur.app.data.repository.EmployeeRepository
import cl.biosur.app.data.repository.ReportRepository

/**
 * Service Locator actualizado con soporte para Retrofit (Spring Boot + API Externa).
 */
object ServiceLocator {

    private val db by lazy { BiosurDatabase.get(BiosurApp.get()) }
    private val api by lazy { RetrofitClient.biosurApi }
    val externalApi by lazy { RetrofitClient.externalApi }

    val authRepository: AuthRepository by lazy {
        AuthRepository(db.userDao(), api, cl.biosur.app.util.SessionManager)
    }

    val employeeRepository: EmployeeRepository by lazy {
        EmployeeRepository(db.employeeDao(), api)
    }

    val reportRepository: ReportRepository by lazy {
        ReportRepository(
            db.reportDao(),
            db.materialDao(),
            db.equipmentDao(),
            db.personnelDao(),
            db.mediaDao(),
            api
        )
    }

    val companyRepository: CompanyRepository by lazy {
        CompanyRepository(db.reportDao(), db.userDao(), db.employeeDao())
    }
}
