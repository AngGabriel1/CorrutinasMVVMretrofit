
package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.ViewModel.LoginEstado
import com.example.corrutinasmvvmretrofit.ViewModel.LoginState
import com.example.corrutinasmvvmretrofit.ViewModel.LoginViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

@Composable
fun LoginScreen(viewModel: LoginViewModel) {

    val estado by viewModel.uiState.collectAsState()

    when (estado.estado) {

        LoginEstado.EXITO -> {
            HomeScreen(
                email = estado.email,
                onLogout = {
                    viewModel.cerrarSesion()
                }
            )
        }

        else -> {
            LoginForm(
                estado = estado,
                onEmailChange = {
                    viewModel.cambiarEmail(it)
                },
                onPasswordChange = {
                    viewModel.cambiarPassword(it)
                },
                onRecordarmeChange = {
                    viewModel.cambiarRecordarme(it)
                },
                onLogin = {
                    viewModel.iniciarSesion()
                }
            )
        }
    }
}

@Composable
fun LoginForm(
    estado: LoginState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRecordarmeChange: (Boolean) -> Unit,
    onLogin: () -> Unit
) {

    val bloqueado = estado.estado == LoginEstado.BLOQUEADO

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Clínica Vida",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Inicio de sesión",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedTextField(
            value = estado.email,
            onValueChange = onEmailChange,
            label = {
                Text("Correo electrónico")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = !bloqueado,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        PasswordField(
            password = estado.password,
            onPasswordChange = onPasswordChange,
            enabled = !bloqueado
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = estado.recordarme,
                onCheckedChange = onRecordarmeChange,
                enabled = !bloqueado
            )

            Text("Recordarme")
        }

        if (estado.estado == LoginEstado.ERROR ||
            estado.estado == LoginEstado.BLOQUEADO
        ) {

            Text(
                text = estado.mensajeError,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        Button(
            onClick = onLogin,
            modifier = Modifier.fillMaxWidth(),
            enabled = !bloqueado
        ) {
            Text("Entrar")
        }

        if (!bloqueado) {

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Intentos: ${estado.intentosFallidos} / 3",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun PasswordField(
    password: String,
    onPasswordChange: (String) -> Unit,
    enabled: Boolean = true
) {

    var mostrarPassword by remember {
        mutableStateOf(false)
    }

    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        label = {
            Text("Contraseña")
        },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        enabled = enabled,
        visualTransformation = if (mostrarPassword) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        trailingIcon = {
            TextButton(
                onClick = {
                    mostrarPassword = !mostrarPassword
                }
            ) {
                Text(
                    if (mostrarPassword) "Ocultar"
                    else "Mostrar"
                )
            }
        }
    )
}

@Composable
fun HomeScreen(
    email: String,
    onLogout: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "¡Bienvenido!",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Has iniciado sesión correctamente."
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = email,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = onLogout
        ) {
            Text("Cerrar sesión")
        }
    }
}

