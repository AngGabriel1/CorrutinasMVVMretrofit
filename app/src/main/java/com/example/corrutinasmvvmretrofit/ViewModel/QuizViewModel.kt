
package com.example.corrutinasmvvmretrofit.ViewModel

import androidx.lifecycle.ViewModel
import com.example.corrutinasmvvmretrofit.Model.Pantalla
import com.example.corrutinasmvvmretrofit.Model.Pregunta
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizState())

    val uiState: StateFlow<QuizState> = _uiState

    val preguntas = listOf(

        Pregunta(
            "¿Qué es una variable?",
            listOf(
                "Un espacio para almacenar datos",
                "Un tipo de ciclo",
                "Una función",
                "Un error"
            ),
            0
        ),

        Pregunta(
            "¿Qué estructura permite repetir instrucciones?",
            listOf(
                "if",
                "for",
                "String",
                "val"
            ),
            1
        ),

        Pregunta(
            "¿Qué palabra se utiliza para declarar una variable inmutable en Kotlin?",
            listOf(
                "var",
                "fun",
                "val",
                "class"
            ),
            2
        ),

        Pregunta(
            "¿Qué estructura permite tomar decisiones?",
            listOf(
                "while",
                "if",
                "println",
                "Int"
            ),
            1
        ),

        Pregunta(
            "¿Qué tipo de dato representa un número entero?",
            listOf(
                "String",
                "Boolean",
                "Double",
                "Int"
            ),
            3
        )
    )

    fun actualizarNombre(nombre: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(nombre = nombre)
        }
    }

    fun comenzar() {
        if (_uiState.value.nombre.trim().length >= 2) {
            _uiState.update { estadoActual ->
                estadoActual.copy(
                    pantalla = Pantalla.QUIZ,
                    indicePregunta = 0,
                    seleccionada = null,
                    respondida = false,
                    puntaje = 0
                )
            }
        }
    }

    fun seleccionarRespuesta(opcion: Int) {
        _uiState.update { estadoActual ->

            if (estadoActual.respondida) {
                estadoActual
            } else {
                estadoActual.copy(
                    seleccionada = opcion
                )
            }
        }
    }

    fun confirmarRespuesta() {

        _uiState.update { estadoActual ->

            if (estadoActual.seleccionada == null ||
                estadoActual.respondida
            ) {
                estadoActual
            } else {

                val correcta = preguntas[
                    estadoActual.indicePregunta
                ].correcta

                val nuevoPuntaje =
                    if (estadoActual.seleccionada == correcta) {
                        estadoActual.puntaje + 1
                    } else {
                        estadoActual.puntaje
                    }

                estadoActual.copy(
                    respondida = true,
                    puntaje = nuevoPuntaje
                )
            }
        }
    }

    fun siguientePregunta() {

        _uiState.update { estadoActual ->

            if (estadoActual.indicePregunta < preguntas.size - 1) {

                estadoActual.copy(
                    indicePregunta = estadoActual.indicePregunta + 1,
                    seleccionada = null,
                    respondida = false
                )

            } else {

                estadoActual.copy(
                    pantalla = Pantalla.RESULTADO
                )
            }
        }
    }

    fun reintentar() {

        _uiState.update { estadoActual ->

            estadoActual.copy(
                pantalla = Pantalla.QUIZ,
                indicePregunta = 0,
                seleccionada = null,
                respondida = false,
                puntaje = 0
            )
        }
    }

    fun cambiarJugador() {

        _uiState.update { estadoActual ->

            QuizState()
        }
    }
}
