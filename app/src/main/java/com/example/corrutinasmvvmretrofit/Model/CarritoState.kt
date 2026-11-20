package com.example.corrutinasmvvmretrofit.Model

data class CarritoState(
    val cantidades: List<Int> = listOf(0, 0, 0, 0),
    val pedidoConfirmado: Boolean = false
)
