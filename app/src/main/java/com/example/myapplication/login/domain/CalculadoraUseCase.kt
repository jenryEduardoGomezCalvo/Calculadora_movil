package com.example.myapplication.login.domain

import com.example.myapplication.Operaciones

class CalculadoraUseCase(
    private val calculadoraRepository: CalculadoraRepository
){
    operator fun invoke(a: Double,b: Double,operaciones: Operaciones): Double {
        return calculadoraRepository.Calcular(a,b,operaciones);
    }
}