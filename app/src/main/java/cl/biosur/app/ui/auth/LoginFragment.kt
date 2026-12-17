package cl.biosur.app.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.*
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import cl.biosur.app.R
import cl.biosur.app.ui.auth.compose.AuthViewModel
import cl.biosur.app.ui.auth.compose.LoginScreen
import cl.biosur.app.ui.auth.compose.RecoverPasswordScreen
import cl.biosur.app.ui.auth.compose.RegisterScreen
import cl.biosur.app.util.SessionManager

class LoginFragment : Fragment() {

    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                var currentScreen by remember { mutableStateOf("LOGIN") }

                when (currentScreen) {
                    "LOGIN" -> LoginScreen(
                        viewModel = authViewModel,
                        onLoginSuccess = { _ -> navigateAccordingToRole() },
                        onNavigateRegister = { currentScreen = "REGISTER" },
                        onNavigateRecover = { currentScreen = "RECOVER" }
                    )
                    "REGISTER" -> RegisterScreen(
                        viewModel = authViewModel,
                        onRegisterSuccess = { _ -> navigateAccordingToRole() },
                        onBack = { currentScreen = "LOGIN" }
                    )
                    "RECOVER" -> RecoverPasswordScreen(
                        viewModel = authViewModel,
                        onBack = { currentScreen = "LOGIN" }
                    )
                }
            }
        }
    }

    private fun navigateAccordingToRole() {
        if (SessionManager.isCompany()) {
            findNavController().navigate(R.id.action_login_to_dashboard)
        } else {
            findNavController().navigate(R.id.action_login_to_reports)
        }
    }
}
