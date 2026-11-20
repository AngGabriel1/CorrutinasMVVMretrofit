
package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class AforoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AforoState())

    val uiState: StateFlow<AforoState> = _uiState

    fun registrarEntrada() {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                personasActuales = estadoActual.personasActuales + 1,
                visitasDelDia = estadoActual.visitasDelDia + 1
            )
        }
    }

    fun registrarSalida() {
        _uiState.update { estadoActual ->
            if (estadoActual.personasActuales > 0) {
                estadoActual.copy(
                    personasActuales = estadoActual.personasActuales - 1
                )
            } else {
                estadoActual
            }
        }
    }

    fun cerrarDia() {
        _uiState.update {
            AforoState()
        }
    }
}
