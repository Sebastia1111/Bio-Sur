package cl.biosur.app.data.remote

import cl.biosur.app.data.local.entity.EmployeeEntity
import cl.biosur.app.data.local.entity.UserEntity
import retrofit2.Response
import retrofit2.http.*

interface BiosurApiService {

    // Users & Auth
    @GET("users")
    suspend fun getUsers(): List<UserEntity>

    @POST("users/login")
    suspend fun login(@Body user: UserEntity): Response<UserEntity>

    @POST("users/register")
    suspend fun register(@Body user: UserEntity): UserEntity

    @POST("users/recover-password")
    suspend fun recoverPassword(@Body body: PasswordRecoveryDto): Response<Void>

    @PUT("users/{id}")
    suspend fun updateUser(@Path("id") id: Long, @Body body: UserUpdateDto): Response<UserEntity>

    @POST("users")
    suspend fun createUser(@Body user: UserEntity): UserEntity

    // Employees
    @GET("employees")
    suspend fun getEmployees(): List<EmployeeEntity>

    @POST("employees")
    suspend fun createEmployee(@Body employee: EmployeeEntity): EmployeeEntity

    @PUT("employees/{id}")
    suspend fun updateEmployee(@Path("id") id: Long, @Body employee: EmployeeEntity): Response<EmployeeEntity>

    @DELETE("employees/{id}")
    suspend fun deleteEmployee(@Path("id") id: Long): Response<Void>

    // Reports
    @GET("reports")
    suspend fun getReports(): List<ReportRequestDto>

    @GET("reports/{id}")
    suspend fun getReportById(@Path("id") id: Long): Response<ReportRequestDto>

    @POST("reports")
    suspend fun createReport(@Body report: ReportRequestDto): ReportRequestDto

    @DELETE("reports/{id}")
    suspend fun deleteReport(@Path("id") id: Long): Response<Void>
}
