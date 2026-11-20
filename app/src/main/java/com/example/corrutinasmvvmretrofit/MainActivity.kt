
package com.example.corrutinasmvvmretrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.Screens.AforoScreen
import com.example.corrutinasmvvmretrofit.ViewModel.AforoViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CorrutinasMVVMretrofitTheme {
                val aforoViewModel: AforoViewModel = viewModel()

                AforoScreen(
                    viewModel = aforoViewModel
                )
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AforoPreview() {
    CorrutinasMVVMretrofitTheme {
        val aforoViewModel: AforoViewModel = viewModel()

        AforoScreen(
            viewModel = aforoViewModel
        )
    }
}

