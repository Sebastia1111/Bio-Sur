package cl.biosur.app

import cl.biosur.app.ui.auth.compose.AuthViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    private lateinit var viewModel: AuthViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = AuthViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testFormValidationInvalidEmail() {
        viewModel.emailState.value = "correo-invalido"
        viewModel.passwordState.value = "123456"

        val isValid = viewModel.validateLogin()

        assertFalse(isValid)
        assertEquals("Correo electrónico inválido", viewModel.emailError.value)
    }

    @Test
    fun testFormValidationShortPassword() {
        viewModel.emailState.value = "admin@biosur.cl"
        viewModel.passwordState.value = "123"

        val isValid = viewModel.validateLogin()

        assertFalse(isValid)
        assertEquals("La contraseña debe tener al menos 6 caracteres", viewModel.passwordError.value)
    }

    @Test
    fun testFormValidationSuccess() {
        viewModel.emailState.value = "admin@biosur.cl"
        viewModel.passwordState.value = "biosur2024"

        val isValid = viewModel.validateLogin()

        assertTrue(isValid)
    }
}
