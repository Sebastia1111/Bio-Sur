package cl.biosur.app.data.repository

import cl.biosur.app.data.local.dao.EmployeeDao
import cl.biosur.app.data.local.entity.EmployeeEntity
import cl.biosur.app.data.remote.BiosurApiService
import kotlinx.coroutines.flow.Flow

class EmployeeRepository(
    private val employeeDao: EmployeeDao,
    private val apiService: BiosurApiService
) {

    fun observeAll(): Flow<List<EmployeeEntity>> = employeeDao.observeAll()
    fun observeActive(): Flow<List<EmployeeEntity>> = employeeDao.observeActive()
    fun observeActiveCount(): Flow<Int> = employeeDao.observeActiveCount()

    suspend fun findById(id: Long): EmployeeEntity? = employeeDao.findById(id)

    suspend fun create(employee: EmployeeEntity): Long {
        val id = employeeDao.insert(employee)
        try {
            apiService.createEmployee(employee.copy(id = id))
        } catch (e: Exception) {
            e.printStackTrace() // Registrar error en Logcat
        }
        return id
    }

    suspend fun update(employee: EmployeeEntity) {
        employeeDao.update(employee)
        try {
            apiService.updateEmployee(employee.id, employee)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun delete(employee: EmployeeEntity) {
        employeeDao.delete(employee)
        try {
            apiService.deleteEmployee(employee.id)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
