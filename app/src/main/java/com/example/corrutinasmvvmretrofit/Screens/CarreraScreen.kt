package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*
import kotlin.random.Random

@Composable
fun CarreraScreen() {

    val jugador1 = remember {
        mutableStateListOf<String>()
    }

    val jugador2 = remember {
        mutableStateListOf<String>()
    }

    var corriendo by remember { mutableStateOf(false) }
    var tiempoRestante by remember { mutableIntStateOf(60) }
    var mostrarGanador by remember { mutableStateOf(false) }

    val ganador = when {
        jugador1.size > jugador2.size -> "¡Ganó el Jugador 1!"
        jugador2.size > jugador1.size -> "¡Ganó el Jugador 2!"
        else -> "¡La carrera terminó en empate!"
    }

    LaunchedEffect(corriendo) {
        if (corriendo) {

            coroutineScope {

                // Primera corrutina
                val carrera1 = launch {
                    while (isActive) {
                        delay(Random.nextLong(700L, 1301L))
                        jugador1.add("Jugador 1")
                    }
                }

                // Segunda corrutina
                val carrera2 = launch {
                    while (isActive) {
                        delay(Random.nextLong(700L, 1301L))
                        jugador2.add("Jugador 2")
                    }
                }

                // Contador de 60 segundos
                for (segundo in 60 downTo 1) {
                    delay(1000)
                    tiempoRestante = segundo - 1
                }

                // Terminar las dos corrutinas
                carrera1.cancelAndJoin()
                carrera2.cancelAndJoin()
            }

            corriendo = false
            mostrarGanador = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Carrera de corrutinas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Tiempo: $tiempoRestante segundos",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ColumnaCarrera(
                nombre = "Jugador 1",
                mensajes = jugador1,
                modifier = Modifier.weight(1f)
            )

            ColumnaCarrera(
                nombre = "Jugador 2",
                mensajes = jugador2,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                jugador1.clear()
                jugador2.clear()
                tiempoRestante = 60
                mostrarGanador = false
                corriendo = true
            },
            enabled = !corriendo
        ) {
            Text(
                if (corriendo) "Carrera en curso..."
                else if (mostrarGanador) "Jugar otra vez"
                else "Start"
            )
        }
    }

    // Ventana emergente del ganador
    if (mostrarGanador) {
        AlertDialog(
            onDismissRequest = {
                mostrarGanador = false
            },
            title = {
                Text("¡Carrera terminada!")
            },
            text = {
                Text(
                    "$ganador\n\n" +
                            "Jugador 1: ${jugador1.size} avances\n" +
                            "Jugador 2: ${jugador2.size} avances"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        mostrarGanador = false
                    }
                ) {
                    Text("Aceptar")
                }
            }
        )
    }
}
