package com.example.myapplication.login.presentation.viewmodels

import androidx.compose.material3.Switch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.Operaciones
import com.example.myapplication.login.domain.CalculadoraUseCase

class CalculatorViewModel(
    private val calculateUseCase: CalculadoraUseCase
) : ViewModel() {

    var firstNumber by mutableStateOf("")
        private set
    var secondNumber by mutableStateOf("")
        private set
    var result by mutableStateOf("0")
        private set

    fun onFirstNumberChange(value: String) {
        firstNumber = value
    }

    fun onSecondNumberChange(value: String) {
        secondNumber = value
    }

    fun calculate(operation: Operaciones) {
        try {
            val n1 = firstNumber.toDouble()
            val n2 = secondNumber.toDouble()
                    val res = calculateUseCase(n1,n2,operation)
                    result = if (res % 1.0 == 0.0) res.toInt().toString() else res.toString()


        } catch (e: Exception) {
            result = "Error"
        }
    }

    fun clear() {
        firstNumber = ""
        secondNumber = ""
        result = "0"
    }
}
