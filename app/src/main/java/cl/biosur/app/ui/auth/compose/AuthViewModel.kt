package cl.biosur.app.ui.auth.compose

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.biosur.app.ServiceLocator
import cl.biosur.app.data.model.Resource
import cl.biosur.app.data.model.UserRole
import cl.biosur.app.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val repo: AuthRepository = ServiceLocator.authRepository

    val emailState = MutableStateFlow("")
    val passwordState = MutableStateFlow("")
    val fullNameState = MutableStateFlow("")
    val phoneState = MutableStateFlow("")
    val roleState = MutableStateFlow(UserRole.SUPERVISOR.value)

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _emailError = MutableStateFlow<String?>(null)
    val emailError: StateFlow<String?> = _emailError.asStateFlow()

    private val _passwordError = MutableStateFlow<String?>(null)
    val passwordError: StateFlow<String?> = _passwordError.asStateFlow()

    private val _nameError = MutableStateFlow<String?>(null)
    val nameError: StateFlow<String?> = _nameError.asStateFlow()

    fun validateLogin(): Boolean {
        var isValid = true
        if (emailState.value.isBlank() || !emailState.value.contains("@")) {
            _emailError.value = "Correo electrónico inválido"
            isValid = false
        } else {
            _emailError.value = null
        }

        if (passwordState.value.length < 6) {
            _passwordError.value = "La contraseña debe tener al menos 6 caracteres"
            isValid = false
        } else {
            _passwordError.value = null
        }
        return isValid
    }

    fun validateRegister(): Boolean {
        var isValid = validateLogin()
        if (fullNameState.value.isBlank()) {
            _nameError.value = "El nombre completo es requerido"
            isValid = false
        } else {
            _nameError.value = null
        }
        return isValid
    }

    fun login() {
        if (!validateLogin()) return
        _uiState.value = AuthUiState.Loading
        viewModelScope.launch {
            when (val res = repo.login(emailState.value, passwordState.value)) {
                is Resource.Success -> _uiState.value = AuthUiState.Success(res.data.role)
                is Resource.Error -> _uiState.value = AuthUiState.Error(res.message)
                Resource.Loading -> _uiState.value = AuthUiState.Loading
            }
        }
    }

    fun register() {
        if (!validateRegister()) return
        _uiState.value = AuthUiState.Loading
        viewModelScope.launch {
            when (val res = repo.register(emailState.value, passwordState.value, fullNameState.value, phoneState.value, roleState.value)) {
                is Resource.Success -> _uiState.value = AuthUiState.Success(res.data.role)
                is Resource.Error -> _uiState.value = AuthUiState.Error(res.message)
                Resource.Loading -> _uiState.value = AuthUiState.Loading
            }
        }
    }

    fun recoverPassword() {
        if (emailState.value.isBlank() || !emailState.value.contains("@")) {
            _emailError.value = "Ingresa un correo válido para recuperar"
            return
        }
        _emailError.value = null
        _uiState.value = AuthUiState.Loading
        viewModelScope.launch {
            when (val res = repo.recoverPassword(emailState.value, passwordState.value)) {
                is Resource.Success -> _uiState.value = AuthUiState.Message("Contraseña actualizada con éxito")
                is Resource.Error -> _uiState.value = AuthUiState.Error(res.message)
                Resource.Loading -> _uiState.value = AuthUiState.Loading
            }
        }
    }

    fun updateProfile(userId: Long) {
        _uiState.value = AuthUiState.Loading
        viewModelScope.launch {
            when (val res = repo.updateUserProfile(userId, fullNameState.value, phoneState.value, roleState.value)) {
                is Resource.Success -> _uiState.value = AuthUiState.Message("Perfil actualizado correctamente")
                is Resource.Error -> _uiState.value = AuthUiState.Error(res.message)
                Resource.Loading -> _uiState.value = AuthUiState.Loading
            }
        }
    }

    fun reset() {
        _uiState.value = AuthUiState.Idle
        _emailError.value = null
        _passwordError.value = null
        _nameError.value = null
    }

    sealed interface AuthUiState {
        data object Idle : AuthUiState
        data object Loading : AuthUiState
        data class Success(val role: String) : AuthUiState
        data class Message(val text: String) : AuthUiState
        data class Error(val message: String) : AuthUiState
    }
}
