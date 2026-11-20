
package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.ViewModel.ResenaState
import com.example.corrutinasmvvmretrofit.ViewModel.ResenaViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

private val etiquetasDisponibles = listOf(
    "Familiar",
    "Romántico",
    "Económico",
    "Vegetariano",
    "Rápido"
)

private fun descripcionRating(valor: Int): String {
    return when (valor) {
        1 -> "Malo"
        2 -> "Regular"
        3 -> "Bueno"
        4 -> "Muy bueno"
        5 -> "Excelente"
        else -> "Sin calificar"
    }
}

@Composable
fun ResenaScreen(viewModel: ResenaViewModel) {

    val estado by viewModel.uiState.collectAsState()

    if (estado.publicada) {

        ResumenResena(
            estado = estado,
            onNueva = {
                viewModel.nuevaResena()
            }
        )

    } else {

        ResenaForm(
            estado = estado,
            onComidaChange = {
                viewModel.cambiarComida(it)
            },
            onServicioChange = {
                viewModel.cambiarServicio(it)
            },
            onAmbienteChange = {
                viewModel.cambiarAmbiente(it)
            },
            onComentarioChange = {
                viewModel.cambiarComentario(it)
            },
            onEtiquetaChange = {
                viewModel.cambiarEtiqueta(it)
            },
            onPublicar = {
                viewModel.publicarResena()
            }
        )
    }
}

@Composable
fun ResenaForm(
    estado: ResenaState,
    onComidaChange: (Int) -> Unit,
    onServicioChange: (Int) -> Unit,
    onAmbienteChange: (Int) -> Unit,
    onComentarioChange: (String) -> Unit,
    onEtiquetaChange: (String) -> Unit,
    onPublicar: () -> Unit
) {

    val puedePublicar =
        estado.comida > 0 &&
                estado.servicio > 0 &&
                estado.ambiente > 0 &&
                estado.comentario.length >= 20

    val promedio = if (
        estado.comida > 0 &&
        estado.servicio > 0 &&
        estado.ambiente > 0
    ) {
        (estado.comida + estado.servicio + estado.ambiente) / 3.0
    } else {
        null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Reseñas de restaurantes",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Comparte tu experiencia"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Califica tu experiencia",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        RatingBar(
            titulo = "Comida",
            rating = estado.comida,
            onRatingChange = onComidaChange
        )

        Spacer(modifier = Modifier.height(12.dp))

        RatingBar(
            titulo = "Servicio",
            rating = estado.servicio,
            onRatingChange = onServicioChange
        )

        Spacer(modifier = Modifier.height(12.dp))

        RatingBar(
            titulo = "Ambiente",
            rating = estado.ambiente,
            onRatingChange = onAmbienteChange
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (promedio != null) {
            Text(
                text = "Calificación general: ${
                    String.format("%.1f", promedio)
                } / 5",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        ComentarioField(
            texto = estado.comentario,
            onChange = onComentarioChange
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Etiquetas",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "Selecciona las que describan el restaurante"
        )

        Spacer(modifier = Modifier.height(12.dp))

        EtiquetasResena(
            seleccionadas = estado.etiquetas,
            onEtiquetaChange = onEtiquetaChange
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onPublicar,
            enabled = puedePublicar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Publicar reseña")
        }

        if (!puedePublicar) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Completa las tres calificaciones y escribe al menos 20 caracteres.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
fun RatingBar(
    titulo: String,
    rating: Int,
    onRatingChange: (Int) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = titulo,
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            for (numero in 1..5) {

                Text(
                    text = if (numero <= rating) "★" else "☆",
                    color = if (numero <= rating) {
                        Color(0xFFFFB300)
                    } else {
                        Color.Gray
                    },
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier
                        .clickable {
                            onRatingChange(
                                if (numero == rating) 0 else numero
                            )
                        }
                        .padding(end = 6.dp)
                )
            }
        }

        Text(
            text = descripcionRating(rating),
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
fun ComentarioField(
    texto: String,
    onChange: (String) -> Unit,
    maximo: Int = 200
) {

    val colorContador = if (texto.length >= 180) {
        Color.Red
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        OutlinedTextField(
            value = texto,
            onValueChange = {
                if (it.length <= maximo) {
                    onChange(it)
                }
            },
            label = {
                Text("Escribe tu comentario")
            },
            placeholder = {
                Text("Cuéntanos tu experiencia...")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp),
            maxLines = 5
        )

        Text(
            text = "${texto.length}/$maximo",
            color = colorContador,
            modifier = Modifier.align(Alignment.End)
        )
    }
}

@Composable
fun EtiquetasResena(
    seleccionadas: Set<String>,
    onEtiquetaChange: (String) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        etiquetasDisponibles.chunked(2).forEach { grupo ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                grupo.forEach { etiqueta ->

                    FilterChip(
                        selected = etiqueta in seleccionadas,
                        onClick = {
                            onEtiquetaChange(etiqueta)
                        },
                        label = {
                            Text(etiqueta)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ResumenResena(
    estado: ResenaState,
    onNueva: () -> Unit
) {

    val promedio = (
            estado.comida +
                    estado.servicio +
                    estado.ambiente
            ) / 3.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "¡Reseña publicada!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Calificación general: ${
                        String.format("%.1f", promedio)
                    } / 5"
                )

                Text("Comida: ${estado.comida}/5")
                Text("Servicio: ${estado.servicio}/5")
                Text("Ambiente: ${estado.ambiente}/5")

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Comentario",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(estado.comentario)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Etiquetas",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = if (estado.etiquetas.isEmpty()) {
                        "Sin etiquetas"
                    } else {
                        estado.etiquetas.joinToString(", ")
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onNueva,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Nueva reseña")
        }
    }
}




