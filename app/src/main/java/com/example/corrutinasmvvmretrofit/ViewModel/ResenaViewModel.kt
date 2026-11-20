
package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class ResenaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ResenaState())

    val uiState: StateFlow<ResenaState> = _uiState

    fun cambiarComida(valor: Int) {
        _uiState.update {
            it.copy(comida = valor)
        }
    }

    fun cambiarServicio(valor: Int) {
        _uiState.update {
            it.copy(servicio = valor)
        }
    }

    fun cambiarAmbiente(valor: Int) {
        _uiState.update {
            it.copy(ambiente = valor)
        }
    }

    fun cambiarComentario(texto: String) {
        if (texto.length <= 200) {
            _uiState.update {
                it.copy(comentario = texto)
            }
        }
    }

    fun cambiarEtiqueta(etiqueta: String) {
        _uiState.update { estadoActual ->

            val nuevasEtiquetas = if (
                etiqueta in estadoActual.etiquetas
            ) {
                estadoActual.etiquetas - etiqueta
            } else {
                estadoActual.etiquetas + etiqueta
            }

            estadoActual.copy(
                etiquetas = nuevasEtiquetas
            )
        }
    }

    fun calcularPromedio(): Double {
        val estado = _uiState.value

        return (
                estado.comida +
                        estado.servicio +
                        estado.ambiente
                ) / 3.0
    }

    fun puedePublicar(): Boolean {
        val estado = _uiState.value

        return estado.comida > 0 &&
                estado.servicio > 0 &&
                estado.ambiente > 0 &&
                estado.comentario.length >= 20
    }

    fun publicarResena() {
        if (puedePublicar()) {
            _uiState.update {
                it.copy(publicada = true)
            }
        }
    }

    fun nuevaResena() {
        _uiState.update {
            ResenaState()
        }
    }
}
