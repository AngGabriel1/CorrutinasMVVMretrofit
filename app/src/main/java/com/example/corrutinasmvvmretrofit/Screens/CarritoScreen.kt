
package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.corrutinasmvvmretrofit.Model.CarritoState
import com.example.corrutinasmvvmretrofit.Model.Producto
import com.example.corrutinasmvvmretrofit.Model.productos
import com.example.corrutinasmvvmretrofit.ViewModel.CarritoViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

@Composable
fun CarritoScreen(viewModel: CarritoViewModel) {

    val estado by viewModel.uiState.collectAsState()

    if (estado.pedidoConfirmado) {

        ConfirmacionPedido(
            estado = estado,
            nuevoPedido = viewModel::nuevoPedido
        )

    } else {

        CarritoContent(
            estado = estado,
            aumentarCantidad = viewModel::aumentarCantidad,
            disminuirCantidad = viewModel::disminuirCantidad,
            vaciarCarrito = viewModel::vaciarCarrito,
            confirmarPedido = viewModel::confirmarPedido,
            totalArticulos = viewModel.calcularArticulos(),
            subtotal = viewModel.calcularSubtotal(),
            descuento = viewModel.calcularDescuento(),
            envio = viewModel.calcularEnvio(),
            total = viewModel.calcularTotal()
        )
    }
}

@Composable
fun CarritoContent(
    estado: CarritoState,
    aumentarCantidad: (Int) -> Unit,
    disminuirCantidad: (Int) -> Unit,
    vaciarCarrito: () -> Unit,
    confirmarPedido: () -> Unit,
    totalArticulos: Int,
    subtotal: Double,
    descuento: Double,
    envio: Double,
    total: Double
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Tienda Don Pepe",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Carrito de pedidos",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        productos.forEachIndexed { posicion, producto ->

            ProductoFila(
                producto = producto,
                cantidad = estado.cantidades[posicion],
                aumentar = {
                    aumentarCantidad(posicion)
                },
                disminuir = {
                    disminuirCantidad(posicion)
                }
            )

            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Resumen del pedido",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Artículos: $totalArticulos")

        Text("Subtotal: $${"%.2f".format(subtotal)}")

        Text("Descuento: -$${"%.2f".format(descuento)}")

        Text("Envío: $${"%.2f".format(envio)}")

        Spacer(modifier = Modifier.height(8.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Total: $${"%.2f".format(total)}",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = vaciarCarrito,
            modifier = Modifier.fillMaxWidth(),
            enabled = totalArticulos > 0
        ) {
            Text("Vaciar carrito")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = confirmarPedido,
            modifier = Modifier.fillMaxWidth(),
            enabled = totalArticulos > 0
        ) {
            Text("Confirmar pedido")
        }
    }
}

@Composable
fun ProductoFila(
    producto: Producto,
    cantidad: Int,
    aumentar: () -> Unit,
    disminuir: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {

        Text(
            text = producto.nombre,
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Precio: $${"%.2f".format(producto.precio)}"
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Button(
                onClick = disminuir,
                enabled = cantidad > 0
            ) {
                Text("-")
            }

            Text(
                text = "  $cantidad  ",
                style = MaterialTheme.typography.titleMedium
            )

            Button(
                onClick = aumentar,
                enabled = cantidad < 10
            ) {
                Text("+")
            }
        }
    }
}

@Composable
fun ConfirmacionPedido(
    estado: CarritoState,
    nuevoPedido: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "¡Pedido confirmado!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Gracias por comprar en Don Pepe."
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Resumen de productos:")

        productos.forEachIndexed { posicion, producto ->

            val cantidad = estado.cantidades[posicion]

            if (cantidad > 0) {
                Text(
                    text = "${producto.nombre}: $cantidad"
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = nuevoPedido
        ) {
            Text("Nuevo pedido")
        }
    }
}


