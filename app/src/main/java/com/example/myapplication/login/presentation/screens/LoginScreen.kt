package com.example.myapplication.calculator.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.Operaciones
import com.example.myapplication.login.presentation.viewmodels.CalculatorViewModel


@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel) {

    var operaciones : Operaciones;
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // 🔹 DISPLAY
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.BottomEnd
            ) {
                Text(
                    text = viewModel.result,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Light,
                    textAlign = TextAlign.End
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 INPUTS (ocultos como Samsung, pero necesarios)
            Column {
                OutlinedTextField(
                    value = viewModel.firstNumber,
                    onValueChange = viewModel::onFirstNumberChange,
                    label = { Text("Número 1") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = viewModel.secondNumber,
                    onValueChange = viewModel::onSecondNumberChange,
                    label = { Text("Número 2") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 BOTONES
            CalculatorButtons(
                onNumber = { number ->
                    viewModel.onFirstNumberChange(
                        viewModel.firstNumber + number
                    )
                },
                onOperation = { op ->
                    viewModel.calculate(op)
                },
                onClear = {
                    viewModel.clear()
                }
            )
        }
    }
}


@Composable
fun CalculatorButtons(
    onNumber: (String) -> Unit,
    onOperation: (Operaciones) -> Unit,
    onClear: () -> Unit
) {
    val buttons = listOf(
        listOf("7", "8", "9", "÷"),
        listOf("4", "5", "6", "×"),
        listOf("1", "2", "3", "-"),
        listOf("C", "0", "=", "+")
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row.forEach { symbol ->
                    CalculatorButton(
                        text = symbol,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            when (symbol) {
                                "C" -> onClear()
                                "+" -> onOperation(Operaciones.SUMA)
                                "-" -> onOperation(Operaciones.RESTA)
                                "×" -> onOperation(Operaciones.MULTIPLICACION)
                                "÷" -> onOperation(Operaciones.DIVISION)
                                "=" -> onOperation(Operaciones.SUMA) // puedes cambiar lógica
                                else -> onNumber(symbol)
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
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(64.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = when (text) {
                "+", "-", "×", "÷" -> MaterialTheme.colorScheme.primary
                "C" -> MaterialTheme.colorScheme.error
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Text(
            text = text,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
