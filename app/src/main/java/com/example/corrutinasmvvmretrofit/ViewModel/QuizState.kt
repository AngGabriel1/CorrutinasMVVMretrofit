package com.example.corrutinasmvvmretrofit.ViewModel

import com.example.corrutinasmvvmretrofit.Model.Pantalla

data class QuizState(
    val pantalla: Pantalla = Pantalla.INICIO,
    val nombre: String = "",
    val indicePregunta: Int = 0,
    val seleccionada: Int? = null,
    val respondida: Boolean = false,
    val puntaje: Int = 0
)
