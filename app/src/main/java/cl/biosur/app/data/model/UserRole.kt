package cl.biosur.app.data.model

enum class UserRole(val value: String) {
    COMPANY("COMPANY"),
    ADMIN("ADMIN"),
    SUPERVISOR("SUPERVISOR"),
    OPERARIO("OPERARIO"),
    CLIENTE("CLIENTE");

    companion object {
        fun from(value: String?): UserRole = entries.firstOrNull { it.value.equals(value, ignoreCase = true) } ?: SUPERVISOR
    }
}
