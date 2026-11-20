
package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CuentaTaskViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CuentaTaskState())

    val uiState: StateFlow<CuentaTaskState> = _uiState

    fun cambiarTitulo(nuevoTitulo: String) {
        _uiState.update { estado ->
            estado.copy(titulo = nuevoTitulo)
        }
    }

    fun cambiarDescripcion(nuevaDescripcion: String) {
        _uiState.update { estado ->
            estado.copy(descripcion = nuevaDescripcion)
        }
    }

    fun cambiarFiltro(nuevoFiltro: String) {
        _uiState.update { estado ->
            estado.copy(filtro = nuevoFiltro)
        }
    }

    fun agregarTarea() {
        val estado = _uiState.value

        if (estado.titulo.isBlank()) {
            mostrarMensaje("Escribe el título de la tarea")
            return
        }

        val nuevaTarea = Tarea(
            id = (estado.tareas.maxOfOrNull { it.id } ?: 0) + 1,
            titulo = estado.titulo,
            descripcion = estado.descripcion
        )

        _uiState.update {
            it.copy(
                tareas = it.tareas + nuevaTarea,
                titulo = "",
                descripcion = "",
                mensaje = "Tarea agregada correctamente",
                mostrarDialogo = true
            )
        }
    }

    fun cambiarEstadoTarea(id: Int) {
        _uiState.update { estado ->
            estado.copy(
                tareas = estado.tareas.map { tarea ->
                    if (tarea.id == id) {
                        tarea.copy(completada = !tarea.completada)
                    } else {
                        tarea
                    }
                }
            )
        }
    }

    fun eliminarTarea(id: Int) {
        _uiState.update { estado ->
            estado.copy(
                tareas = estado.tareas.filter { it.id != id },
                mensaje = "Tarea eliminada",
                mostrarDialogo = true
            )
        }
    }

    fun limpiarTareas() {
        _uiState.update {
            it.copy(
                tareas = emptyList(),
                mensaje = "Se eliminaron todas las tareas",
                mostrarDialogo = true
            )
        }
    }

    fun mostrarMensaje(mensaje: String) {
        _uiState.update {
            it.copy(
                mensaje = mensaje,
                mostrarDialogo = true
            )
        }
    }

    fun cerrarDialogo() {
        _uiState.update {
            it.copy(
                mostrarDialogo = false,
                mensaje = ""
            )
        }
    }
}
