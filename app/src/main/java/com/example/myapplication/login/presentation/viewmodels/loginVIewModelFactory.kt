package com.example.myapplication.login.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.login.domain.CalculadoraUseCase

class loginVIewModelFactory(
    private val calculadoraUseCase: CalculadoraUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CalculatorViewModel(calculadoraUseCase) as T
    }
}