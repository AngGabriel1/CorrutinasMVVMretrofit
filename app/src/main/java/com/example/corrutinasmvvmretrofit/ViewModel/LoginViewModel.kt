package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginState())

    val uiState: StateFlow<LoginState> = _uiState

    fun cambiarEmail(email: String) {
        _uiState.update {
            it.copy(email = email)
        }
    }

    fun cambiarPassword(password: String) {
        _uiState.update {
            it.copy(password = password)
        }
    }

    fun cambiarRecordarme(valor: Boolean) {
        _uiState.update {
            it.copy(recordarme = valor)
        }
    }

    fun iniciarSesion() {

        val estadoActual = _uiState.value

        if (estadoActual.intentosFallidos >= 3) {
            return
        }

        if (
            estadoActual.email == "paciente@vida.mx" &&
            estadoActual.password == "Vida2025"
        ) {

            _uiState.update {
                it.copy(
                    estado = LoginEstado.EXITO,
                    mensajeError = ""
                )
            }

        } else {

            val nuevosIntentos = estadoActual.intentosFallidos + 1

            if (nuevosIntentos >= 3) {

                _uiState.update {
                    it.copy(
                        intentosFallidos = nuevosIntentos,
                        estado = LoginEstado.BLOQUEADO,
                        mensajeError = "Cuenta bloqueada. Intenta más tarde."
                    )
                }

            } else {

                _uiState.update {
                    it.copy(
                        intentosFallidos = nuevosIntentos,
                        estado = LoginEstado.ERROR,
                        mensajeError = "Correo o contraseña incorrectos " +
                                "(intento $nuevosIntentos de 3)"
                    )
                }
            }
        }
    }

    fun cerrarSesion() {
        _uiState.update {
            LoginState()
        }
    }
}
