package cl.biosur.app.data.model

enum class UserRole(val value: String) {
    COMPANY("COMPANY"),
    SUPERVISOR("SUPERVISOR");

    companion object {
        fun from(value: String?): UserRole = entries.firstOrNull { it.value == value } ?: SUPERVISOR
    }
}
