package cl.biosur.app.data.remote

data class PasswordRecoveryDto(
    val email: String,
    val newPassword: String
)

data class UserUpdateDto(
    val fullName: String,
    val phone: String,
    val role: String
)
