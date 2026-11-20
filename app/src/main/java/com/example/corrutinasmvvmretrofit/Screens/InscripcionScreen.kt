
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
import com.example.corrutinasmvvmretrofit.Model.InscripcionState
import com.example.corrutinasmvvmretrofit.ViewModel.InscripcionViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

@Composable
fun InscripcionScreen(viewModel: InscripcionViewModel) {

    val estado by viewModel.uiState.collectAsState()

    InscripcionContent(
        estado = estado,
        cambiarNombre = viewModel::cambiarNombre,
        cambiarCorreo = viewModel::cambiarCorreo,
        cambiarEdad = viewModel::cambiarEdad,
        cambiarTaller = viewModel::cambiarTaller,
        cambiarAviso = viewModel::cambiarAviso,
        validarInscripcion = viewModel::validarInscripcion,
        nuevaInscripcion = viewModel::nuevaInscripcion,
        nombreValido = viewModel.nombreValido(estado),
        correoValido = viewModel.correoValido(estado),
        edadValida = viewModel.edadValida(estado)
    )
}

@Composable
fun InscripcionContent(
    estado: InscripcionState,
    cambiarNombre: (String) -> Unit,
    cambiarCorreo: (String) -> Unit,
    cambiarEdad: (String) -> Unit,
    cambiarTaller: (String) -> Unit,
    cambiarAviso: (Boolean) -> Unit,
    validarInscripcion: () -> Unit,
    nuevaInscripcion: () -> Unit,
    nombreValido: Boolean,
    correoValido: Boolean,
    edadValida: Boolean
) {

    if (estado.inscrito) {

        PantallaConfirmacion(
            estado = estado,
            nuevaInscripcion = nuevaInscripcion
        )

    } else {

        FormularioInscripcion(
            estado = estado,
            cambiarNombre = cambiarNombre,
            cambiarCorreo = cambiarCorreo,
            cambiarEdad = cambiarEdad,
            cambiarTaller = cambiarTaller,
            cambiarAviso = cambiarAviso,
            validarInscripcion = validarInscripcion,
            nombreValido = nombreValido,
            correoValido = correoValido,
            edadValida = edadValida
        )
    }
}

@Composable
fun FormularioInscripcion(
    estado: InscripcionState,
    cambiarNombre: (String) -> Unit,
    cambiarCorreo: (String) -> Unit,
    cambiarEdad: (String) -> Unit,
    cambiarTaller: (String) -> Unit,
    cambiarAviso: (Boolean) -> Unit,
    validarInscripcion: () -> Unit,
    nombreValido: Boolean,
    correoValido: Boolean,
    edadValida: Boolean
) {

    val talleres = listOf(
        "Pintura",
        "Fotografía",
        "Guitarra"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Casa del Lago",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Formulario de inscripción",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = estado.nombre,
            onValueChange = cambiarNombre,
            label = { Text("Nombre completo") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = estado.mostrarErrores && !nombreValido
        )

        if (estado.mostrarErrores && !nombreValido) {
            Text(
                text = "Escribe un nombre de al menos 3 caracteres",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = estado.correo,
            onValueChange = cambiarCorreo,
            label = { Text("Correo electrónico") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = estado.mostrarErrores && !correoValido
        )

        if (estado.mostrarErrores && !correoValido) {
            Text(
                text = "Ingresa un correo válido",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = estado.edad,
            onValueChange = cambiarEdad,
            label = { Text("Edad") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = estado.mostrarErrores && !edadValida
        )

        if (estado.mostrarErrores && !edadValida) {
            Text(
                text = "La edad debe estar entre 12 y 99 años",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Selecciona un taller",
            style = MaterialTheme.typography.titleMedium
        )

        talleres.forEach { taller ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                RadioButton(
                    selected = estado.taller == taller,
                    onClick = {
                        cambiarTaller(taller)
                    }
                )

                Text(text = taller)
            }
        }

        if (estado.mostrarErrores && estado.taller.isBlank()) {
            Text(
                text = "Selecciona un taller",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = estado.avisoPrivacidad,
                onCheckedChange = cambiarAviso
            )

            Text("Acepto el aviso de privacidad")
        }

        if (estado.mostrarErrores && !estado.avisoPrivacidad) {
            Text(
                text = "Debes aceptar el aviso de privacidad",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = validarInscripcion,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Inscribirme")
        }
    }
}

@Composable
fun PantallaConfirmacion(
    estado: InscripcionState,
    nuevaInscripcion: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "¡Inscripción exitosa!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Resumen de inscripción")

        Spacer(modifier = Modifier.height(16.dp))

        Text("Nombre: ${estado.nombre}")
        Text("Correo: ${estado.correo}")
        Text("Edad: ${estado.edad}")
        Text("Taller: ${estado.taller}")

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = nuevaInscripcion) {
            Text("Nueva inscripción")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun InscripcionPreview() {

    CorrutinasMVVMretrofitTheme {

        InscripcionContent(
            estado = InscripcionState(),
            cambiarNombre = {},
            cambiarCorreo = {},
            cambiarEdad = {},
            cambiarTaller = {},
            cambiarAviso = {},
            validarInscripcion = {},
            nuevaInscripcion = {},
            nombreValido = false,
            correoValido = false,
            edadValida = false
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ConfirmacionPreview() {

    CorrutinasMVVMretrofitTheme {

        InscripcionContent(
            estado = InscripcionState(
                nombre = "Ana López",
                correo = "ana@gmail.com",
                edad = "20",
                taller = "Pintura",
                avisoPrivacidad = true,
                inscrito = true
            ),
            cambiarNombre = {},
            cambiarCorreo = {},
            cambiarEdad = {},
            cambiarTaller = {},
            cambiarAviso = {},
            validarInscripcion = {},
            nuevaInscripcion = {},
            nombreValido = true,
            correoValido = true,
            edadValida = true
        )
    }
}
