package com.example.corrutinasmvvmretrofit.ViewModel

enum class LoginEstado {
    INACTIVO,
    ERROR,
    BLOQUEADO,
    EXITO
}

data class LoginState(
    val email: String = "",
    val password: String = "",
    val recordarme: Boolean = false,
    val intentosFallidos: Int = 0,
    val estado: LoginEstado = LoginEstado.INACTIVO,
    val mensajeError: String = ""
)
