package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import com.example.corrutinasmvvmretrofit.Model.CuentaState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CuentaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CuentaState())

    val uiState: StateFlow<CuentaState> = _uiState

    fun cambiarMonto(monto: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                montoTexto = monto
            )
        }
    }

    fun cambiarPropina(porcentaje: Int) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                propinaPct = porcentaje,
                usaOtro = false
            )
        }
    }

    fun seleccionarOtro() {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                usaOtro = true
            )
        }
    }

    fun cambiarPropinaPersonalizada(porcentaje: Int) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                propinaPct = porcentaje.coerceIn(0, 30),
                usaOtro = true
            )
        }
    }

    fun cambiarPersonas(cantidad: Int) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                personas = cantidad.coerceIn(1, 20)
            )
        }
    }

    fun cambiarRedondeo(activar: Boolean) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                redondear = activar
            )
        }
    }

    fun limpiarCuenta() {
        _uiState.update {
            CuentaState()
        }
    }
}