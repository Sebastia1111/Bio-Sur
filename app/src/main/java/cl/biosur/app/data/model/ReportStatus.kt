package cl.biosur.app.data.model

enum class ReportStatus(val value: String) {
    DRAFT("DRAFT"),
    READY("READY"),
    EXPORTED("EXPORTED");

    companion object {
        fun from(value: String?): ReportStatus = entries.firstOrNull { it.value == value } ?: DRAFT
    }
}
