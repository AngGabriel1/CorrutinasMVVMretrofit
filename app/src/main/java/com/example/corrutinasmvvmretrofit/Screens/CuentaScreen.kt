
package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.ViewModel.CuentaViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme
import kotlin.math.ceil

@Composable
fun CuentaScreen(viewModel: CuentaViewModel) {

    val estado by viewModel.uiState.collectAsState()

    // Obtener el monto sin provocar errores
    val monto = estado.montoTexto.toDoubleOrNull() ?: 0.0

    // Cálculos derivados
    val propina = monto * estado.propinaPct / 100.0

    val total = monto + propina

    val pagoNormal = total / estado.personas

    val porPersona = if (estado.redondear) {
        ceil(pagoNormal)
    } else {
        pagoNormal
    }

    val sobrante = if (estado.redondear) {
        (porPersona * estado.personas) - total
    } else {
        0.0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Cuenta dividida",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        // MONTO DE LA CUENTA

        OutlinedTextField(
            value = estado.montoTexto,
            onValueChange = {
                viewModel.cambiarMonto(it)
            },
            label = {
                Text("Monto de la cuenta")
            },
            placeholder = {
                Text("Ej. 500.00")
            },
            leadingIcon = {
                Text("$")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (estado.montoTexto.isBlank() ||
            estado.montoTexto.toDoubleOrNull() == null
        ) {
            Text(
                text = "Ingresa un monto válido para calcular.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // SELECCIÓN DE PROPINA

        Text(
            text = "Selecciona la propina",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            listOf(10, 15, 20).forEach { porcentaje ->

                FilterChip(
                    selected = !estado.usaOtro &&
                            estado.propinaPct == porcentaje,
                    onClick = {
                        viewModel.cambiarPropina(porcentaje)
                    },
                    label = {
                        Text("$porcentaje%")
                    }
                )
            }

            FilterChip(
                selected = estado.usaOtro,
                onClick = {
                    viewModel.seleccionarOtro()
                },
                label = {
                    Text("Otro")
                }
            )
        }

        // SLIDER PARA PROPINA PERSONALIZADA

        if (estado.usaOtro) {

            Text(
                text = "Propina: ${estado.propinaPct}%",
                style = MaterialTheme.typography.titleMedium
            )

            Slider(
                value = estado.propinaPct.toFloat(),
                onValueChange = {
                    viewModel.cambiarPropinaPersonalizada(
                        it.toInt()
                    )
                },
                valueRange = 0f..30f,
                steps = 29
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // NÚMERO DE PERSONAS

        Text(
            text = "Número de personas",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {
                    viewModel.cambiarPersonas(
                        estado.personas - 1
                    )
                },
                enabled = estado.personas > 1
            ) {
                Text("-")
            }

            Text(
                text = "  ${estado.personas}  ",
                style = MaterialTheme.typography.headlineMedium
            )

            Button(
                onClick = {
                    viewModel.cambiarPersonas(
                        estado.personas + 1
                    )
                },
                enabled = estado.personas < 20
            ) {
                Text("+")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // REDONDEO

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = "Redondear hacia arriba por persona"
            )

            Switch(
                checked = estado.redondear,
                onCheckedChange = {
                    viewModel.cambiarRedondeo(it)
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // RESULTADOS

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor =
                    MaterialTheme.colorScheme.surfaceVariant
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Resumen de la cuenta",
                    style = MaterialTheme.typography.titleLarge
                )

                ResultadoFila(
                    titulo = "Monto original",
                    cantidad = monto
                )

                ResultadoFila(
                    titulo = "Propina (${estado.propinaPct}%)",
                    cantidad = propina
                )

                HorizontalDivider()

                ResultadoFila(
                    titulo = "Total con propina",
                    cantidad = total
                )

                ResultadoFila(
                    titulo = "Personas",
                    cantidadTexto = estado.personas.toString()
                )

                HorizontalDivider()

                Text(
                    text = "Cada persona paga",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "$${"%.2f".format(porPersona)}",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                if (estado.redondear) {

                    ResultadoFila(
                        titulo = "Sobrante por redondeo",
                        cantidad = sobrante
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = {
                viewModel.limpiarCuenta()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Limpiar cuenta")
        }
    }
}

@Composable
fun ResultadoFila(
    titulo: String,
    cantidad: Double? = null,
    cantidadTexto: String? = null
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(text = titulo)

        Text(
            text = cantidadTexto
                ?: "$${"%.2f".format(cantidad ?: 0.0)}"
        )
    }
}