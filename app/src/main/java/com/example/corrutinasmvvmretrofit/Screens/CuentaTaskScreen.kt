
package com.example.corrutinasmvvmretrofit.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.ViewModel.CuentaTaskViewModel
import com.example.corrutinasmvvmretrofit.ViewModel.Tarea
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

@Composable
fun CuentaTaskScreen(viewModel: CuentaTaskViewModel) {

    val estado by viewModel.uiState.collectAsState()

    val tareasFiltradas = when (estado.filtro) {
        "Pendientes" -> estado.tareas.filter { !it.completada }
        "Completadas" -> estado.tareas.filter { it.completada }
        else -> estado.tareas
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Gestor de tareas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = estado.titulo,
            onValueChange = {
                viewModel.cambiarTitulo(it)
            },
            label = { Text("Título de la tarea") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = estado.descripcion,
            onValueChange = {
                viewModel.cambiarDescripcion(it)
            },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                viewModel.agregarTarea()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar tarea")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Mis tareas",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            listOf("Todas", "Pendientes", "Completadas").forEach { filtro ->

                FilterChip(
                    selected = estado.filtro == filtro,
                    onClick = {
                        viewModel.cambiarFiltro(filtro)
                    },
                    label = {
                        Text(filtro)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (tareasFiltradas.isEmpty()) {

            Text(
                text = "No hay tareas para mostrar.",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                style = MaterialTheme.typography.bodyLarge
            )

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                items(
                    items = tareasFiltradas,
                    key = { it.id }
                ) { tarea ->

                    TareaItem(
                        tarea = tarea,
                        onCambiarEstado = {
                            viewModel.cambiarEstadoTarea(tarea.id)
                        },
                        onEliminar = {
                            viewModel.eliminarTarea(tarea.id)
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Total: ${estado.tareas.size} | " +
                    "Completadas: ${estado.tareas.count { it.completada }}",
            style = MaterialTheme.typography.bodyMedium
        )

        OutlinedButton(
            onClick = {
                viewModel.mostrarMensaje(
                    "¿Deseas eliminar todas las tareas?"
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = estado.tareas.isNotEmpty()
        ) {
            Text("Eliminar todas las tareas")
        }
    }

    // MENSAJE EMERGENTE

    if (estado.mostrarDialogo) {

        val esConfirmacion =
            estado.mensaje == "¿Deseas eliminar todas las tareas?"

        AlertDialog(
            onDismissRequest = {
                viewModel.cerrarDialogo()
            },
            title = {
                Text(
                    if (esConfirmacion) "Confirmar eliminación"
                    else "Aviso"
                )
            },
            text = {
                Text(estado.mensaje)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (esConfirmacion) {
                            viewModel.limpiarTareas()
                        } else {
                            viewModel.cerrarDialogo()
                        }
                    }
                ) {
                    Text(
                        if (esConfirmacion) "Eliminar"
                        else "Aceptar"
                    )
                }
            },
            dismissButton = {
                if (esConfirmacion) {
                    TextButton(
                        onClick = {
                            viewModel.cerrarDialogo()
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            }
        )
    }
}

@Composable
fun TareaItem(
    tarea: Tarea,
    onCambiarEstado: () -> Unit,
    onEliminar: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Checkbox(
                    checked = tarea.completada,
                    onCheckedChange = {
                        onCambiarEstado()
                    }
                )

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = tarea.titulo,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = tarea.descripcion,
                        style = MaterialTheme.typography.bodySmall
                    )

                    Text(
                        text = if (tarea.completada)
                            "Completada"
                        else
                            "Pendiente",
                        color = if (tarea.completada)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.error
                    )
                }

                TextButton(
                    onClick = onEliminar
                ) {
                    Text("Eliminar")
                }
            }
        }
    }
}

