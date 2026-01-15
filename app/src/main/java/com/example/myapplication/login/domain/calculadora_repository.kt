package com.example.myapplication.login.domain

import com.example.myapplication.Operaciones


interface CalculadoraRepository {
    fun Calcular(a: Double,b: Double,operacion: Operaciones) : Double
}