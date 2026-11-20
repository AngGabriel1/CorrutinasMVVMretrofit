
package com.example.corrutinasmvvmretrofit.Model

data class Pregunta(
    val texto: String,
    val opciones: List<String>,
    val correcta: Int
)

enum class Pantalla {
    INICIO,
    QUIZ,
    RESULTADO
}
