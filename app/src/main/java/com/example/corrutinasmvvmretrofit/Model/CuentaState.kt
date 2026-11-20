package com.example.corrutinasmvvmretrofit.Model

data class CuentaState(
    val montoTexto: String = "",
    val propinaPct: Int = 10,
    val usaOtro: Boolean = false,
    val personas: Int = 1,
    val redondear: Boolean = false
)
