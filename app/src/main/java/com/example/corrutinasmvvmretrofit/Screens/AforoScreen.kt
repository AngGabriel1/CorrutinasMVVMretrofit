package com.example.corrutinasmvvmretrofit.Screens



import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.corrutinasmvvmretrofit.ViewModel.AforoViewModel

@Composable
fun AforoScreen(viewModel: AforoViewModel) {

    val estado by viewModel.uiState.collectAsState()

    val aforoMaximo = 50

    val porcentaje = estado.personasActuales.toFloat() / aforoMaximo

    val porcentajeTexto = (porcentaje * 100).toInt()

    val colorIndicador = when {
        porcentajeTexto >= 100 -> Color.Red
        porcentajeTexto >= 70 -> Color(0xFFFFC107)
        else -> Color(0xFF4CAF50)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Control de aforo",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Personas actuales",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "${estado.personasActuales} / $aforoMaximo",
            style = MaterialTheme.typography.headlineLarge,
            color = colorIndicador
        )

        Spacer(modifier = Modifier.height(16.dp))

        LinearProgressIndicator(
            progress = { porcentaje },
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp),
            color = colorIndicador,
            trackColor = Color.LightGray
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "$porcentajeTexto % de ocupación"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Button(
                onClick = {
                    viewModel.registrarEntrada()
                },
                enabled = estado.personasActuales < aforoMaximo
            ) {
                Text("Entra")
            }

            Button(
                onClick = {
                    viewModel.registrarSalida()
                },
                enabled = estado.personasActuales > 0
            ) {
                Text("Sale")
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Visitas del día: ${estado.visitasDelDia}",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = {
                viewModel.cerrarDia()
            }
        ) {
            Text("Cerrar día")
        }
    }
}
