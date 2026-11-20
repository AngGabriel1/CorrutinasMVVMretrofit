package com.example.corrutinasmvvmretrofit.Model

data class InscripcionState(
    val nombre: String = "",
    val correo: String = "",
    val edad: String = "",
    val taller: String = "",
    val avisoPrivacidad: Boolean = false,
    val mostrarErrores: Boolean = false,
    val inscrito: Boolean = false
)
