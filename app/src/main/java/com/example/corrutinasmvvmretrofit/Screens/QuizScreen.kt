
package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.corrutinasmvvmretrofit.Model.*
import com.example.corrutinasmvvmretrofit.ViewModel.*
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

@Composable
fun QuizScreen(viewModel: QuizViewModel) {

    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    QuizApp(
        estado = estado,
        preguntas = viewModel.preguntas,
        onNombreChange = viewModel::actualizarNombre,
        onComenzar = viewModel::comenzar,
        onSeleccionar = viewModel::seleccionarRespuesta,
        onConfirmar = viewModel::confirmarRespuesta,
        onSiguiente = viewModel::siguientePregunta,
        onReintentar = viewModel::reintentar,
        onCambiarJugador = viewModel::cambiarJugador
    )
}

@Composable
fun QuizApp(
    estado: QuizState,
    preguntas: List<Pregunta>,
    onNombreChange: (String) -> Unit,
    onComenzar: () -> Unit,
    onSeleccionar: (Int) -> Unit,
    onConfirmar: () -> Unit,
    onSiguiente: () -> Unit,
    onReintentar: () -> Unit,
    onCambiarJugador: () -> Unit
) {

    when (estado.pantalla) {

        Pantalla.INICIO -> {
            InicioScreen(
                nombre = estado.nombre,
                onNombreChange = onNombreChange,
                onComenzar = onComenzar
            )
        }

        Pantalla.QUIZ -> {
            PreguntaScreen(
                pregunta = preguntas[estado.indicePregunta],
                numero = estado.indicePregunta + 1,
                total = preguntas.size,
                seleccionada = estado.seleccionada,
                respondida = estado.respondida,
                onSeleccionar = onSeleccionar,
                onConfirmar = onConfirmar,
                onSiguiente = onSiguiente
            )
        }

        Pantalla.RESULTADO -> {
            ResultadoScreen(
                nombre = estado.nombre,
                puntaje = estado.puntaje,
                total = preguntas.size,
                onReintentar = onReintentar,
                onCambiarJugador = onCambiarJugador
            )
        }
    }
}

@Composable
fun InicioScreen(
    nombre: String,
    onNombreChange: (String) -> Unit,
    onComenzar: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Quiz de programación",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Pon a prueba tus conocimientos")

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = onNombreChange,
            label = { Text("Nombre del jugador") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onComenzar,
            enabled = nombre.trim().length >= 2,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Comenzar")
        }
    }
}


@Composable
fun PreguntaScreen(
    pregunta: Pregunta,
    numero: Int,
    total: Int,
    seleccionada: Int?,
    respondida: Boolean,
    onSeleccionar: (Int) -> Unit,
    onConfirmar: () -> Unit,
    onSiguiente: () -> Unit
) {

    val porcentaje = numero.toFloat() / total

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Pregunta $numero de $total",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        LinearProgressIndicator(
            progress = { porcentaje },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = pregunta.texto,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        pregunta.opciones.forEachIndexed { index, opcion ->

            val colorFondo = when {
                !respondida -> MaterialTheme.colorScheme.surfaceVariant

                index == pregunta.correcta -> Color(0xFFC8E6C9)

                index == seleccionada -> Color(0xFFFFCDD2)

                else -> MaterialTheme.colorScheme.surfaceVariant
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorFondo
                )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    RadioButton(
                        selected = seleccionada == index,
                        onClick = {
                            if (!respondida) {
                                onSeleccionar(index)
                            }
                        },
                        enabled = !respondida
                    )

                    Text(
                        text = opcion,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (respondida) {

            val respuestaCorrecta =
                pregunta.opciones[pregunta.correcta]

            if (seleccionada == pregunta.correcta) {

                Text(
                    text = "¡Respuesta correcta!",
                    color = Color(0xFF2E7D32),
                    fontWeight = FontWeight.Bold
                )

            } else {

                Text(
                    text = "Respuesta incorrecta.",
                    color = Color.Red,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "La respuesta correcta es: $respuestaCorrecta",
                    color = Color(0xFF2E7D32)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onSiguiente,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (numero == total) {
                        "Ver resultados"
                    } else {
                        "Siguiente"
                    }
                )
            }

        } else {

            Button(
                onClick = onConfirmar,
                enabled = seleccionada != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Confirmar")
            }
        }
    }
}


@Composable
fun ResultadoScreen(
    nombre: String,
    puntaje: Int,
    total: Int,
    onReintentar: () -> Unit,
    onCambiarJugador: () -> Unit
) {

    val mensaje = when (puntaje) {
        0, 1, 2 -> "Sigue practicando"
        3, 4 -> "Buen trabajo"
        5 -> "Perfecto"
        else -> "Sigue practicando"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "¡Muy bien, $nombre!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "$puntaje de $total",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = mensaje,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onReintentar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reintentar")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onCambiarJugador,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cambiar jugador")
        }
    }
}

