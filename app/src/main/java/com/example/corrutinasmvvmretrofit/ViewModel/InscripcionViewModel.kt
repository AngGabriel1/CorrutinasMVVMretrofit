
package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import com.example.corrutinasmvvmretrofit.Model.InscripcionState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class InscripcionViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(InscripcionState())

    val uiState: StateFlow<InscripcionState> = _uiState

    fun cambiarNombre(nombre: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(nombre = nombre)
        }
    }

    fun cambiarCorreo(correo: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(correo = correo)
        }
    }

    fun cambiarEdad(edad: String) {
        if (edad.all { it.isDigit() }) {
            _uiState.update { estadoActual ->
                estadoActual.copy(edad = edad)
            }
        }
    }

    fun cambiarTaller(taller: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(taller = taller)
        }
    }

    fun cambiarAviso(aceptado: Boolean) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                avisoPrivacidad = aceptado
            )
        }
    }

    fun validarInscripcion() {

        _uiState.update { estadoActual ->

            estadoActual.copy(
                mostrarErrores = true,
                inscrito = nombreValido(estadoActual) &&
                        correoValido(estadoActual) &&
                        edadValida(estadoActual) &&
                        estadoActual.taller.isNotBlank() &&
                        estadoActual.avisoPrivacidad
            )
        }
    }

    fun nombreValido(estado: InscripcionState): Boolean {
        return estado.nombre.trim().length >= 3
    }

    fun correoValido(estado: InscripcionState): Boolean {

        val correo = estado.correo.trim()
        val posicionArroba = correo.indexOf('@')

        return posicionArroba > 0 &&
                correo.indexOf('.', startIndex = posicionArroba + 1) > posicionArroba + 1 &&
                !correo.endsWith(".")
    }

    fun edadValida(estado: InscripcionState): Boolean {

        val edad = estado.edad.toIntOrNull()

        return edad != null && edad in 12..99
    }

    fun nuevaInscripcion() {
        _uiState.update {
            InscripcionState()
        }
    }
}
