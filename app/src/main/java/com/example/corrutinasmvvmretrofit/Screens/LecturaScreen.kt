
package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.corrutinasmvvmretrofit.Model.AjustesLectura
import com.example.corrutinasmvvmretrofit.ViewModel.LecturaViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

@Composable
fun LecturaScreen(viewModel: LecturaViewModel) {

    val estado by viewModel.uiState.collectAsState()

    LecturaContent(
        estado = estado,
        cambiarTamanoLetra = viewModel::cambiarTamanoLetra,
        cambiarInterlineado = viewModel::cambiarInterlineado,
        cambiarModoOscuro = viewModel::cambiarModoOscuro,
        cambiarTipoFuente = viewModel::cambiarTipoFuente,
        restablecerAjustes = viewModel::restablecerAjustes
    )
}

@Composable
fun LecturaContent(
    estado: AjustesLectura,
    cambiarTamanoLetra: (Int) -> Unit,
    cambiarInterlineado: (String) -> Unit,
    cambiarModoOscuro: (Boolean) -> Unit,
    cambiarTipoFuente: (String) -> Unit,
    restablecerAjustes: () -> Unit
) {

    val fondo = if (estado.modoOscuro) {
        Color(0xFF121212)
    } else {
        Color(0xFFF5F5F5)
    }

    val texto = if (estado.modoOscuro) {
        Color.White
    } else {
        Color.Black
    }

    val fuente = if (estado.tipoFuente == "Serif") {
        FontFamily.Serif
    } else {
        FontFamily.SansSerif
    }

    val factorInterlineado = when (estado.interlineado) {
        "Compacto" -> 1.1f
        "Amplio" -> 1.8f
        else -> 1.3f
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondo)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Ajustes de lectura",
            style = MaterialTheme.typography.headlineMedium,
            color = texto
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Tamaño de letra

        Text(
            text = "Tamaño de letra",
            style = MaterialTheme.typography.titleMedium,
            color = texto
        )

        Text(
            text = "${estado.tamanoLetra} sp",
            color = texto
        )

        Slider(
            value = estado.tamanoLetra.toFloat(),
            onValueChange = {
                cambiarTamanoLetra(it.toInt())
            },
            valueRange = 14f..32f,
            steps = 17
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Interlineado

        Text(
            text = "Interlineado",
            style = MaterialTheme.typography.titleMedium,
            color = texto
        )

        listOf("Compacto", "Normal", "Amplio").forEach { opcion ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                RadioButton(
                    selected = estado.interlineado == opcion,
                    onClick = {
                        cambiarInterlineado(opcion)
                    }
                )

                Text(
                    text = opcion,
                    color = texto
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Modo oscuro

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Modo oscuro",
                style = MaterialTheme.typography.titleMedium,
                color = texto
            )

            Switch(
                checked = estado.modoOscuro,
                onCheckedChange = {
                    cambiarModoOscuro(it)
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tipo de fuente

        Text(
            text = "Tipo de fuente",
            style = MaterialTheme.typography.titleMedium,
            color = texto
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            FilterChip(
                selected = estado.tipoFuente == "Sans",
                onClick = {
                    cambiarTipoFuente("Sans")
                },
                label = {
                    Text("Sans")
                }
            )

            FilterChip(
                selected = estado.tipoFuente == "Serif",
                onClick = {
                    cambiarTipoFuente("Serif")
                },
                label = {
                    Text("Serif")
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(20.dp))

        // Vista previa

        Text(
            text = "Vista previa",
            style = MaterialTheme.typography.titleLarge,
            color = texto
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "El conocimiento es la clave para aprender cosas nuevas. " +
                    "Ajusta el tamaño, la fuente y el interlineado " +
                    "para mejorar tu experiencia de lectura.",
            fontSize = estado.tamanoLetra.sp,
            lineHeight = (estado.tamanoLetra * factorInterlineado).sp,
            fontFamily = fuente,
            color = texto
        )

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = {
                restablecerAjustes()
            }
        ) {
            Text("Restablecer ajustes")
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LecturaPreview() {

    CorrutinasMVVMretrofitTheme {

        LecturaContent(
            estado = AjustesLectura(),
            cambiarTamanoLetra = {},
            cambiarInterlineado = {},
            cambiarModoOscuro = {},
            cambiarTipoFuente = {},
            restablecerAjustes = {}
        )
    }
}
