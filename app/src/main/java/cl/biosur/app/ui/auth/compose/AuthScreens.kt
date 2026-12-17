package cl.biosur.app.ui.auth.compose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import cl.biosur.app.R
import cl.biosur.app.data.model.UserRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onLoginSuccess: (String) -> Unit,
    onNavigateRegister: () -> Unit,
    onNavigateRecover: () -> Unit
) {
    val email by viewModel.emailState.collectAsState()
    val password by viewModel.passwordState.collectAsState()
    val emailErr by viewModel.emailError.collectAsState()
    val passErr by viewModel.passwordError.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState) {
        if (uiState is AuthViewModel.AuthUiState.Success) {
            onLoginSuccess((uiState as AuthViewModel.AuthUiState.Success).role)
        }
    }

    val blueDeep = Color(0xFF0D2A4E)
    val orangePrimary = Color(0xFFFF6B1A)

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header corporativo BIOSUR
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(blueDeep),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_logo),
                        contentDescription = "Logo BIOSUR",
                        modifier = Modifier.size(72.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "BIOSUR",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Baños Químicos Sanitarios",
                        style = MaterialTheme.typography.bodyMedium,
                        color = orangePrimary
                    )
                }
            }

            // Tarjeta de Formulario de Login
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Iniciar Sesión",
                        style = MaterialTheme.typography.titleLarge,
                        color = blueDeep
                    )
                    Text(
                        text = "Tu cuenta fue entregada por la empresa BIOSUR",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { viewModel.emailState.value = it },
                        label = { Text("Correo electrónico") },
                        isError = emailErr != null,
                        modifier = Modifier.fillMaxWidth().animateContentSize()
                    )
                    AnimatedVisibility(visible = emailErr != null) {
                        Text(emailErr ?: "", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { viewModel.passwordState.value = it },
                        label = { Text("Contraseña") },
                        visualTransformation = PasswordVisualTransformation(),
                        isError = passErr != null,
                        modifier = Modifier.fillMaxWidth().animateContentSize()
                    )
                    AnimatedVisibility(visible = passErr != null) {
                        Text(passErr ?: "", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { viewModel.login() },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = blueDeep)
                    ) {
                        Text("Ingresar", color = Color.White)
                    }

                    TextButton(onClick = onNavigateRegister) {
                        Text("¿No tienes cuenta? Regístrate", color = orangePrimary)
                    }

                    TextButton(onClick = onNavigateRecover) {
                        Text("¿Olvidaste tu contraseña?", color = blueDeep)
                    }

                    AnimatedVisibility(visible = uiState is AuthViewModel.AuthUiState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
                    }

                    AnimatedVisibility(visible = uiState is AuthViewModel.AuthUiState.Error) {
                        Text(
                            text = (uiState as? AuthViewModel.AuthUiState.Error)?.message ?: "",
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    viewModel: AuthViewModel,
    onRegisterSuccess: (String) -> Unit,
    onBack: () -> Unit
) {
    val email by viewModel.emailState.collectAsState()
    val password by viewModel.passwordState.collectAsState()
    val fullName by viewModel.fullNameState.collectAsState()
    val phone by viewModel.phoneState.collectAsState()
    val role by viewModel.roleState.collectAsState()
    val emailErr by viewModel.emailError.collectAsState()
    val passErr by viewModel.passwordError.collectAsState()
    val nameErr by viewModel.nameError.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState) {
        if (uiState is AuthViewModel.AuthUiState.Success) {
            onRegisterSuccess((uiState as AuthViewModel.AuthUiState.Success).role)
        }
    }

    val blueDeep = Color(0xFF0D2A4E)

    Scaffold(
        topBar = { TopAppBar(title = { Text("Registro de Usuario") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = fullName,
                onValueChange = { viewModel.fullNameState.value = it },
                label = { Text("Nombre Completo") },
                isError = nameErr != null,
                modifier = Modifier.fillMaxWidth()
            )
            AnimatedVisibility(visible = nameErr != null) {
                Text(nameErr ?: "", color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { viewModel.emailState.value = it },
                label = { Text("Correo electrónico") },
                isError = emailErr != null,
                modifier = Modifier.fillMaxWidth()
            )
            AnimatedVisibility(visible = emailErr != null) {
                Text(emailErr ?: "", color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { viewModel.passwordState.value = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                isError = passErr != null,
                modifier = Modifier.fillMaxWidth()
            )
            AnimatedVisibility(visible = passErr != null) {
                Text(passErr ?: "", color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = { viewModel.phoneState.value = it },
                label = { Text("Teléfono") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Selecciona tu Rol:", style = MaterialTheme.typography.titleMedium, color = blueDeep)
            Spacer(modifier = Modifier.height(8.dp))

            // Selector de roles ordenado en cuadrícula (Excluyendo ADMIN por seguridad)
            val availableRoles = listOf(UserRole.SUPERVISOR, UserRole.OPERARIO, UserRole.CLIENTE)
            availableRoles.chunked(2).forEach { rowRoles ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowRoles.forEach { r ->
                        val isSelected = role == r.value
                        OutlinedButton(
                            onClick = { viewModel.roleState.value = r.value },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = if (isSelected) blueDeep else Color.Transparent,
                                contentColor = if (isSelected) Color.White else blueDeep
                            ),
                            border = androidx.compose.foundation.BorderStroke(1.dp, blueDeep)
                        ) {
                            Text(r.name, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    if (rowRoles.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.register() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = blueDeep)
            ) {
                Text("Registrarse", color = Color.White)
            }

            TextButton(onClick = onBack) {
                Text("Volver al Login", color = blueDeep)
            }

            AnimatedVisibility(visible = uiState is AuthViewModel.AuthUiState.Loading) {
                CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
            }

            AnimatedVisibility(visible = uiState is AuthViewModel.AuthUiState.Error) {
                Text(
                    text = (uiState as? AuthViewModel.AuthUiState.Error)?.message ?: "",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecoverPasswordScreen(
    viewModel: AuthViewModel,
    onBack: () -> Unit
) {
    val email by viewModel.emailState.collectAsState()
    val newPassword by viewModel.passwordState.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    val blueDeep = Color(0xFF0D2A4E)

    Scaffold(
        topBar = { TopAppBar(title = { Text("Recuperar Contraseña") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = email,
                onValueChange = { viewModel.emailState.value = it },
                label = { Text("Correo electrónico") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = newPassword,
                onValueChange = { viewModel.passwordState.value = it },
                label = { Text("Nueva Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { viewModel.recoverPassword() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = blueDeep)
            ) {
                Text("Actualizar Contraseña")
            }
            TextButton(onClick = onBack) {
                Text("Volver", color = blueDeep)
            }

            AnimatedVisibility(visible = uiState is AuthViewModel.AuthUiState.Message) {
                Text(
                    text = (uiState as? AuthViewModel.AuthUiState.Message)?.text ?: "",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}

@Composable
fun MainDashboardScreen(role: String) {
    val blueDeep = Color(0xFF0D2A4E)
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Bienvenido a BIOSURApp", style = MaterialTheme.typography.headlineMedium, color = blueDeep)
            Spacer(modifier = Modifier.height(16.dp))

            when (role.uppercase()) {
                "ADMIN" -> {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Panel de Administrador (ADMIN)", style = MaterialTheme.typography.titleLarge)
                            Text("• Gestión total de usuarios y supervisores")
                            Text("• Auditoría y reportes consolidados")
                        }
                    }
                }
                "SUPERVISOR" -> {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Panel de Supervisor (SUPERVISOR)", style = MaterialTheme.typography.titleLarge)
                            Text("• Creación de informes de terreno (GPS, Cámara)")
                            Text("• Gestión de empleados y materiales")
                        }
                    }
                }
                "OPERARIO" -> {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Panel de Operario (OPERARIO)", style = MaterialTheme.typography.titleLarge)
                            Text("• Visualización de tareas asignadas")
                            Text("• Registro de horas en terreno")
                        }
                    }
                }
                "CLIENTE" -> {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Portal de Cliente (CLIENTE)", style = MaterialTheme.typography.titleLarge)
                            Text("• Consulta de estado de servicios")
                            Text("• Descarga de informes en PDF")
                        }
                    }
                }
                else -> {
                    Text("Rol no reconocido: $role")
                }
            }
        }
    }
}
