package com.example.corrutinasmvvmretrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.Screens.CuentaTaskScreen
import com.example.corrutinasmvvmretrofit.ViewModel.CuentaTaskViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            CorrutinasMVVMretrofitTheme {

                val tareaViewModel: CuentaTaskViewModel = viewModel()

                CuentaTaskScreen(
                    viewModel = tareaViewModel
                )
            }
        }
    }
}




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AforoPreview() {
    CorrutinasMVVMretrofitTheme {
        val aforoViewModel: CuentaTaskViewModel = viewModel()

        CuentaTaskScreen(
            viewModel = aforoViewModel
        )
    }
}

