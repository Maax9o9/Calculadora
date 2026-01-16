package com.example.androidintellijtest.presentation.viewmodels

import com.example.androidintellijtest.domain.CalculatorOperation

data class CalculatorState(
    val displayText: String = "0",
    val firstNumber: Double = 0.0,
    val operation: CalculatorOperation? = null,
    val isNewNumber: Boolean = true
)
