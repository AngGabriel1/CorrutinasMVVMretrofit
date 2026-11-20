package com.example.corrutinasmvvmretrofit.ViewModel

data class ResenaState(
    val comida: Int = 0,
    val servicio: Int = 0,
    val ambiente: Int = 0,
    val comentario: String = "",
    val etiquetas: Set<String> = emptySet(),
    val publicada: Boolean = false
)
