
package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import com.example.corrutinasmvvmretrofit.Model.AjustesLectura

class LecturaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AjustesLectura())

    val uiState: StateFlow<AjustesLectura> = _uiState

    fun cambiarTamanoLetra(nuevoTamano: Int) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                tamanoLetra = nuevoTamano
            )
        }
    }

    fun cambiarInterlineado(nuevoInterlineado: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                interlineado = nuevoInterlineado
            )
        }
    }

    fun cambiarModoOscuro(activado: Boolean) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                modoOscuro = activado
            )
        }
    }

    fun cambiarTipoFuente(nuevoTipo: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                tipoFuente = nuevoTipo
            )
        }
    }

    fun restablecerAjustes() {
        _uiState.update {
            AjustesLectura()
        }
    }
}
