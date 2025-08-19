package com.example.calculadoraohm.calculations

class Calculator {
    fun calculateVoltage(resistance: Double, current: Double): Double {
        if (resistance < 0.0 || current < 0.0) throw IllegalArgumentException("Valores não podem ser negativos")
        return resistance * current
    }
}