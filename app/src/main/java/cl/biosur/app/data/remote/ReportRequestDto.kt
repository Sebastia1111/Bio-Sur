package cl.biosur.app.data.remote

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class ReportRequestDto(
    val id: Long,
    val title: String,
    val date: String,
    val latitude: Double,
    val longitude: Double,
    val status: String,
    val supervisorName: String,
    val observations: String,
    val synced: Boolean,
    val equipment: List<EquipmentDto>,
    val materials: List<MaterialDto>,
    val media: List<MediaDto>,
    val personnel: List<PersonnelDto>
)

data class EquipmentDto(val name: String, val quantity: Int, val notes: String?)
data class MaterialDto(val name: String, val quantity: Double, val unit: String)
data class MediaDto(val filePath: String, val type: String, val timestamp: Long)
data class PersonnelDto(val employeeId: Long?, val name: String, val functionInWork: String)
