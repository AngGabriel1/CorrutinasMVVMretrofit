
package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.corrutinasmvvmretrofit.Model.Gasto
import com.example.corrutinasmvvmretrofit.ViewModel.PresupuestoState
import com.example.corrutinasmvvmretrofit.ViewModel.PresupuestoViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

private val categorias = listOf(
    "Comida",
    "Transporte",
    "Renta",
    "Ocio",
    "Otros"
)

@Composable
fun PresupuestoScreen(viewModel: PresupuestoViewModel) {

    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    var concepto by rememberSaveable { mutableStateOf("") }
    var monto by rememberSaveable { mutableStateOf("") }
    var categoria by rememberSaveable { mutableStateOf("Comida") }

    val montoValido = monto.toDoubleOrNull() ?: 0.0

    PresupuestoContent(
        estado = estado,
        concepto = concepto,
        monto = monto,
        categoria = categoria,
        montoValido = montoValido,
        onConceptoChange = { concepto = it },
        onMontoChange = { monto = it },
        onCategoriaChange = { categoria = it },
        onIngresoChange = viewModel::actualizarIngreso,
        onAgregarGasto = {
            viewModel.registrarGasto(
                concepto = concepto.trim(),
                monto = montoValido,
                categoria = categoria
            )

            concepto = ""
            monto = ""
            categoria = "Comida"
        },
        onEliminarGasto = viewModel::eliminarGasto
    )
}

@Composable
fun PresupuestoContent(
    estado: PresupuestoState,
    concepto: String,
    monto: String,
    categoria: String,
    montoValido: Double,
    onConceptoChange: (String) -> Unit,
    onMontoChange: (String) -> Unit,
    onCategoriaChange: (String) -> Unit,
    onIngresoChange: (String) -> Unit,
    onAgregarGasto: () -> Unit,
    onEliminarGasto: (Long) -> Unit
) {

    val colorAlerta = when {
        estado.ingreso > 0 && estado.porcentajeUsado > 1f ->
            Color(0xFFD32F2F)

        estado.ingreso > 0 && estado.porcentajeUsado >= 0.8f ->
            Color(0xFFFFA000)

        else -> Color(0xFF388E3C)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Presupuesto mensual",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = estado.ingresoMensual,
            onValueChange = onIngresoChange,
            label = { Text("Ingreso mensual") },
            prefix = { Text("$") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Resumen del presupuesto")

                Spacer(modifier = Modifier.height(8.dp))

                Text("Ingreso: $${"%.2f".format(estado.ingreso)}")

                Text("Total gastado: $${"%.2f".format(estado.totalGastado)}")

                Text(
                    text = "Saldo disponible: $${"%.2f".format(estado.saldoDisponible)}",
                    color = if (estado.saldoDisponible < 0) {
                        Color.Red
                    } else {
                        Color(0xFF388E3C)
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { estado.porcentajeUsado.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp),
                    color = colorAlerta
                )

                Text(
                    text = "${(estado.porcentajeUsado * 100).toInt()} % utilizado"
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Categoría con mayor gasto: ${estado.categoriaMayorGasto}"
                )

                if (estado.ingreso > 0 && estado.porcentajeUsado > 1f) {
                    Text(
                        text = "¡Presupuesto excedido por $${"%.2f".format(estado.montoExcedido)}!",
                        color = Color.Red
                    )
                } else if (
                    estado.ingreso > 0 &&
                    estado.porcentajeUsado >= 0.8f
                ) {
                    Text(
                        text = "¡Cuidado! Has utilizado el 80 % o más de tu presupuesto.",
                        color = Color(0xFFFFA000)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Registrar gasto",
            style = MaterialTheme.typography.titleLarge
        )

        OutlinedTextField(
            value = concepto,
            onValueChange = onConceptoChange,
            label = { Text("Concepto del gasto") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = monto,
            onValueChange = {
                if (it.isEmpty() || it.toDoubleOrNull() != null) {
                    onMontoChange(it)
                }
            },
            label = { Text("Monto") },
            prefix = { Text("$") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Selecciona una categoría:")

        categorias.forEach { opcion ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = categoria == opcion,
                    onClick = { onCategoriaChange(opcion) }
                )

                Text(opcion)
            }
        }

        Button(
            onClick = onAgregarGasto,
            enabled = concepto.isNotBlank() && montoValido > 0,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar gasto")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Mis gastos",
            style = MaterialTheme.typography.titleLarge
        )

        if (estado.gastos.isEmpty()) {
            Text("Todavía no has registrado gastos.")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(
                    items = estado.gastos,
                    key = { it.id }
                ) { gasto ->

                    GastoItem(
                        gasto = gasto,
                        onEliminar = {
                            onEliminarGasto(gasto.id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun GastoItem(
    gasto: Gasto,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = gasto.concepto,
                    style = MaterialTheme.typography.titleMedium
                )

                Text("Categoría: ${gasto.categoria}")

                Text("$${"%.2f".format(gasto.monto)}")
            }

            TextButton(
                onClick = onEliminar
            ) {
                Text(
                    text = "Eliminar",
                    color = Color.Red
                )
            }
        }
    }
}
