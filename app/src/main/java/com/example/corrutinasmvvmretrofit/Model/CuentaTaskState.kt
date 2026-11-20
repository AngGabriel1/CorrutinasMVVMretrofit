
package com.example.corrutinasmvvmretrofit.ViewModel

data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val completada: Boolean = false
)

data class CuentaTaskState(
    val tareas: List<Tarea> = emptyList(),
    val titulo: String = "",
    val descripcion: String = "",
    val filtro: String = "Todas",
    val mostrarDialogo: Boolean = false,
    val mensaje: String = ""
)
