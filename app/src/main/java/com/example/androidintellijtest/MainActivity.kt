package com.example.androidintellijtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidintellijtest.ui.theme.AndroidIntelliJTestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidIntelliJTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculatorScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {
    var displayText by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableDoubleStateOf(0.0) }
    var operator by remember { mutableStateOf("") }
    var isNewNumber by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Pantalla de la calculadora
        Text(
            text = displayText,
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

        // Botones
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
                            when {
                                symbol in "0123456789" -> {
                                    if (isNewNumber) {
                                        displayText = symbol
                                        isNewNumber = false
                                    } else {
                                        displayText += symbol
                                    }
                                }
                                symbol == "C" -> {
                                    displayText = "0"
                                    firstNumber = 0.0
                                    operator = ""
                                    isNewNumber = true
                                }
                                symbol == "=" -> {
                                    val secondNumber = displayText.toDoubleOrNull() ?: 0.0
                                    val result = when (operator) {
                                        "+" -> firstNumber + secondNumber
                                        "-" -> firstNumber - secondNumber
                                        "*" -> firstNumber * secondNumber
                                        "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                                        else -> secondNumber
                                    }
                                    displayText = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
                                    isNewNumber = true
                                }
                                else -> { // Operadores
                                    firstNumber = displayText.toDoubleOrNull() ?: 0.0
                                    operator = symbol
                                    isNewNumber = true
                                }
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

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    AndroidIntelliJTestTheme {
        CalculatorScreen()
    }
}
