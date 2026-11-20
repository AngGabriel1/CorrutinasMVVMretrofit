package com.example.corrutinasmvvmretrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinasmvvmretrofit.Screens.LoginScreen
import com.example.corrutinasmvvmretrofit.ViewModel.LoginViewModel
import com.example.corrutinasmvvmretrofit.ui.theme.CorrutinasMVVMretrofitTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            CorrutinasMVVMretrofitTheme {

                val loginViewModel: LoginViewModel = viewModel()

                LoginScreen(
                    viewModel = loginViewModel
                )
            }
        }
    }
}




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AforoPreview() {
    CorrutinasMVVMretrofitTheme {
        val aforoViewModel: LoginViewModel = viewModel()

        LoginScreen(
            viewModel = aforoViewModel
        )
    }
}

