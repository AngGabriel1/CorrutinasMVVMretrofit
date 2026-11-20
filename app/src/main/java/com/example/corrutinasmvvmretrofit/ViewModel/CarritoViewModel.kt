package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import com.example.corrutinasmvvmretrofit.Model.CarritoState
import com.example.corrutinasmvvmretrofit.Model.productos
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CarritoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CarritoState())

    val uiState: StateFlow<CarritoState> = _uiState

    fun aumentarCantidad(posicion: Int) {

        _uiState.update { estadoActual ->

            val nuevasCantidades = estadoActual.cantidades.toMutableList()

            if (nuevasCantidades[posicion] < 10) {
                nuevasCantidades[posicion]++
            }

            estadoActual.copy(
                cantidades = nuevasCantidades
            )
        }
    }

    fun disminuirCantidad(posicion: Int) {

        _uiState.update { estadoActual ->

            val nuevasCantidades = estadoActual.cantidades.toMutableList()

            if (nuevasCantidades[posicion] > 0) {
                nuevasCantidades[posicion]--
            }

            estadoActual.copy(
                cantidades = nuevasCantidades
            )
        }
    }

    fun vaciarCarrito() {

        _uiState.update {
            CarritoState()
        }
    }

    fun confirmarPedido() {

        _uiState.update { estadoActual ->

            if (estadoActual.cantidades.sum() > 0) {
                estadoActual.copy(
                    pedidoConfirmado = true
                )
            } else {
                estadoActual
            }
        }
    }

    fun nuevoPedido() {
        _uiState.update {
            CarritoState()
        }
    }

    fun calcularArticulos(): Int {
        return _uiState.value.cantidades.sum()
    }

    fun calcularSubtotal(): Double {

        return productos.indices.sumOf { posicion ->

            productos[posicion].precio *
                    _uiState.value.cantidades[posicion]
        }
    }

    fun calcularDescuento(): Double {

        val subtotal = calcularSubtotal()

        return if (subtotal >= 200) {
            subtotal * 0.10
        } else {
            0.0
        }
    }

    fun calcularEnvio(): Double {

        if (calcularArticulos() == 0) {
            return 0.0
        }

        val subtotalConDescuento =
            calcularSubtotal() - calcularDescuento()

        return if (subtotalConDescuento >= 150) {
            0.0
        } else {
            25.0
        }
    }

    fun calcularTotal(): Double {

        return calcularSubtotal() -
                calcularDescuento() +
                calcularEnvio()
    }
}
