package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import com.example.corrutinasmvvmretrofit.Model.Gasto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class PresupuestoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PresupuestoState())

    val uiState: StateFlow<PresupuestoState> = _uiState

    fun actualizarIngreso(ingreso: String) {
        if (ingreso.isEmpty() || ingreso.toDoubleOrNull() != null) {
            _uiState.update { estadoActual ->
                estadoActual.copy(
                    ingresoMensual = ingreso
                )
            }
        }
    }

    fun registrarGasto(
        concepto: String,
        monto: Double,
        categoria: String
    ) {
        val nuevoGasto = Gasto(
            id = System.currentTimeMillis(),
            concepto = concepto,
            monto = monto,
            categoria = categoria
        )

        _uiState.update { estadoActual ->
            estadoActual.copy(
                gastos = estadoActual.gastos + nuevoGasto
            )
        }
    }

    fun eliminarGasto(id: Long) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                gastos = estadoActual.gastos.filter {
                    it.id != id
                }
            )
        }
    }
}
