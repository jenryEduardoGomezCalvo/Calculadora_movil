package com.example.myapplication

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.myapplication.ahorcado.presentation.screens.HangmanScreen
import com.example.myapplication.calculator.presentation.screens.CalculatorScreen
import com.example.myapplication.login.data.Calculadora_repository_implement
import com.example.myapplication.login.domain.CalculadoraUseCase
import com.example.myapplication.login.presentation.viewmodels.CalculatorViewModel
import com.example.myapplication.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter", "ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTheme {
                // 🔹 Inyección manual (correcta para la uni)
                val repository = Calculadora_repository_implement()
                val useCase = CalculadoraUseCase(repository)
                val viewModel = CalculatorViewModel(useCase)

                Scaffold(modifier = Modifier.fillMaxSize()) {
                    HangmanScreen()
                }
            }
        }
    }
}
