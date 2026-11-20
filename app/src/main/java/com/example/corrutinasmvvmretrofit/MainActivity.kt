
package com.example.corrutinasmvvmretrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.Screens.InscripcionScreen
import com.example.corrutinasmvvmretrofit.ViewModel.InscripcionViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            CorrutinasMVVMretrofitTheme {

                val inscripcionViewModel: InscripcionViewModel = viewModel()

                InscripcionScreen(
                    viewModel = inscripcionViewModel
                )
            }
        }
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AforoPreview() {
    CorrutinasMVVMretrofitTheme {
        val aforoViewModel: InscripcionViewModel = viewModel()

        InscripcionScreen(
            viewModel = aforoViewModel
        )
    }
}

