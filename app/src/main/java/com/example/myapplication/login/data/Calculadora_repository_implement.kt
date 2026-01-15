package com.example.myapplication.login.data

import com.example.myapplication.Operaciones
import com.example.myapplication.login.domain.CalculadoraRepository

class Calculadora_repository_implement : CalculadoraRepository {
    override fun Calcular(a: Double, b: Double,operaciones: Operaciones): Double {
        return when (operaciones) {
            Operaciones.SUMA -> a + b
            Operaciones.RESTA -> a - b
            Operaciones.MULTIPLICACION -> a * b
            Operaciones.DIVISION -> {
                if (b == 0.0) throw ArithmeticException("División por cero")
                a / b
            }
        }
    }
}