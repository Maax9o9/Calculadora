package com.example.androidintellijtest.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidintellijtest.domain.CalculatorOperation
import com.example.androidintellijtest.presentation.viewmodels.CalculatorAction
import com.example.androidintellijtest.presentation.viewmodels.CalculatorState

@Composable
fun CalculatorScreen(
    state: CalculatorState,
    onAction: (CalculatorAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = state.displayText,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(24.dp)
                .wrapContentHeight(Alignment.CenterVertically),
            style = MaterialTheme.typography.displayLarge.copy(
                fontSize = 60.sp,
                textAlign = TextAlign.End,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )

        val buttons = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("C", "0", "=", "+")
        )

        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { symbol ->
                    CalculatorButton(
                        symbol = symbol,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            when (symbol) {
                                in "0123456789" -> onAction(CalculatorAction.Number(symbol))
                                "C" -> onAction(CalculatorAction.Clear)
                                "=" -> onAction(CalculatorAction.Calculate)
                                "+" -> onAction(CalculatorAction.Operation(CalculatorOperation.Add))
                                "-" -> onAction(CalculatorAction.Operation(CalculatorOperation.Subtract))
                                "*" -> onAction(CalculatorAction.Operation(CalculatorOperation.Multiply))
                                "/" -> onAction(CalculatorAction.Operation(CalculatorOperation.Divide))
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    symbol: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isOperator = symbol in "/ *- + ="
    val containerColor = if (isOperator) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer
    val contentColor = if (isOperator) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer

    Button(
        onClick = onClick,
        modifier = modifier.aspectRatio(1f),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Text(
            text = symbol,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
    }
}
