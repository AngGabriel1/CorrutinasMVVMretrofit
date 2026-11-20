package com.example.corrutinasmvvmretrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.Screens.PresupuestoScreen
import com.example.corrutinasmvvmretrofit.ViewModel.PresupuestoViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CorrutinasMVVMretrofitTheme {

                val presupuestoViewModel: PresupuestoViewModel = viewModel()

                PresupuestoScreen(
                    viewModel = presupuestoViewModel
                )
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun PresupuestoPreview() {
    CorrutinasMVVMretrofitTheme {
        val presupuestoViewModel = PresupuestoViewModel()

        PresupuestoScreen(
            viewModel = presupuestoViewModel
        )
    }
}