package com.example.androidintellijtest.presentation.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.androidintellijtest.domain.CalculatorOperation

class CalculatorViewModel : ViewModel() {

    private val _state = mutableStateOf(CalculatorState())
    val state: State<CalculatorState> = _state

    fun onAction(action: CalculatorAction) {
        when (action) {
            is CalculatorAction.Number -> enterNumber(action.number)
            is CalculatorAction.Operation -> enterOperation(action.operation)
            is CalculatorAction.Calculate -> performCalculation()
            is CalculatorAction.Clear -> _state.value = CalculatorState()
        }
    }

    private fun enterNumber(number: String) {
        if (_state.value.isNewNumber) {
            _state.value = _state.value.copy(
                displayText = number,
                isNewNumber = false
            )
        } else {
            _state.value = _state.value.copy(
                displayText = _state.value.displayText + number
            )
        }
    }

    private fun enterOperation(operation: CalculatorOperation) {
        _state.value = _state.value.copy(
            firstNumber = _state.value.displayText.toDoubleOrNull() ?: 0.0,
            operation = operation,
            isNewNumber = true
        )
    }

    private fun performCalculation() {
        val secondNumber = _state.value.displayText.toDoubleOrNull() ?: 0.0
        val firstNumber = _state.value.firstNumber
        
        val result = when (_state.value.operation) {
            is CalculatorOperation.Add -> firstNumber + secondNumber
            is CalculatorOperation.Subtract -> firstNumber - secondNumber
            is CalculatorOperation.Multiply -> firstNumber * secondNumber
            is CalculatorOperation.Divide -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
            null -> secondNumber
        }

        _state.value = _state.value.copy(
            displayText = if (result % 1 == 0.0) result.toInt().toString() else result.toString(),
            firstNumber = 0.0,
            operation = null,
            isNewNumber = true
        )
    }
}

sealed class CalculatorAction {
    data class Number(val number: String) : CalculatorAction()
    data class Operation(val operation: CalculatorOperation) : CalculatorAction()
    object Calculate : CalculatorAction()
    object Clear : CalculatorAction()
}
