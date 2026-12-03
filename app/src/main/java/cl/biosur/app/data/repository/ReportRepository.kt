package cl.biosur.app.data.repository

import cl.biosur.app.data.local.dao.EquipmentDao
import cl.biosur.app.data.local.dao.MaterialDao
import cl.biosur.app.data.local.dao.MediaDao
import cl.biosur.app.data.local.dao.PersonnelDao
import cl.biosur.app.data.local.dao.ReportDao
import cl.biosur.app.data.local.entity.EquipmentEntity
import cl.biosur.app.data.local.entity.MaterialEntity
import cl.biosur.app.data.local.entity.MediaEntity
import cl.biosur.app.data.local.entity.PersonnelEntity
import cl.biosur.app.data.local.entity.ReportEntity
import cl.biosur.app.data.local.relation.ReportWithDetails
import cl.biosur.app.data.model.ReportStatus
import cl.biosur.app.data.remote.BiosurApiService
import cl.biosur.app.data.remote.EquipmentDto
import cl.biosur.app.data.remote.MaterialDto
import cl.biosur.app.data.remote.MediaDto
import cl.biosur.app.data.remote.PersonnelDto
import cl.biosur.app.data.remote.ReportRequestDto
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class ReportRepository(
    private val reportDao: ReportDao,
    private val materialDao: MaterialDao,
    private val equipmentDao: EquipmentDao,
    private val personnelDao: PersonnelDao,
    private val mediaDao: MediaDao,
    private val apiService: BiosurApiService
) {

    fun observeAll(): Flow<List<ReportEntity>> = reportDao.observeAll()
    fun observeAllWithDetails(): Flow<List<ReportWithDetails>> = reportDao.observeAllWithDetails()
    fun observeBySupervisor(supervisorId: Long) = reportDao.observeBySupervisor(supervisorId)
    fun observeBySupervisorWithDetails(supervisorId: Long) =
        reportDao.observeBySupervisorWithDetails(supervisorId)
    fun observePendingSyncWithDetails() = reportDao.observePendingSyncWithDetails()
    fun observeCount() = reportDao.observeCount()
    fun observePendingSyncCount() = reportDao.observePendingSyncCount()

    suspend fun getWithDetails(id: Long) = reportDao.getWithDetails(id)

    suspend fun saveFullReport(
        report: ReportEntity,
        materials: List<MaterialEntity>,
        equipment: List<EquipmentEntity>,
        personnel: List<PersonnelEntity>,
        media: List<MediaEntity>
    ): Long {
        val reportId = reportDao.insert(report.copy(updatedAt = System.currentTimeMillis()))
        
        materialDao.deleteByReport(reportId)
        materialDao.insertAll(materials.map { it.copy(reportId = reportId) })

        equipmentDao.deleteByReport(reportId)
        equipmentDao.insertAll(equipment.map { it.copy(reportId = reportId) })

        personnelDao.deleteByReport(reportId)
        personnelDao.insertAll(personnel.map { it.copy(reportId = reportId) })

        mediaDao.deleteByReport(reportId)
        mediaDao.insertAll(media.map { it.copy(reportId = reportId) })

        try {
            val dateStr = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).format(Date(report.date))
            val dto = ReportRequestDto(
                id = reportId,
                title = "Informe Terreno #${reportId}",
                date = dateStr,
                latitude = report.latitude ?: 0.0,
                longitude = report.longitude ?: 0.0,
                status = report.status,
                supervisorName = "Supervisor Terreno",
                observations = report.comments,
                synced = true,
                equipment = equipment.map { EquipmentDto(it.name, it.quantity, it.notes) },
                materials = materials.map { MaterialDto(it.name, it.quantity, it.unit) },
                media = media.map { MediaDto(it.filePath, it.type, it.capturedAt) },
                personnel = personnel.map { PersonnelDto(it.employeeId, it.name, it.functionInWork) }
            )
            apiService.createReport(dto)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return reportId
    }

    suspend fun updateStatus(reportId: Long, status: ReportStatus) {
        val report = reportDao.findById(reportId) ?: return
        reportDao.update(
            report.copy(
                status = status.value,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun markSynced(reportId: Long) = reportDao.markSynced(reportId)

    suspend fun delete(reportId: Long) = reportDao.deleteById(reportId)
}
