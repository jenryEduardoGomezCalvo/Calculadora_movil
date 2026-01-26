package com.example.myapplication.ahorcado.presentation.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ahorcado.presentation.viewmodels.HangmanViewModel

@Composable
fun HangmanScreen(
    viewModel: HangmanViewModel = viewModel()
) {
    val state = viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Parte superior: palabra y estado
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1f)
        ) {
            Text(text = "Palabra:")
            Text(text = state.value.hiddenWord)

            Text(text = "Intentos restantes: ${state.value.attemptsLeft}")

            if (state.value.gameOver) {
                val mensaje = if (state.value.gameWon) {
                    "¡Ganaste!"
                } else {
                    "Perdiste. La palabra era ${viewModelSecretWordPlaceholder()}"
                }
                Text(text = mensaje)
            }
        }

        // Teclado simple de letras (A–Z)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1f)
        ) {
            val alphabet = ('A'..'Z').toList()
            val chunked = alphabet.chunked(7)

            chunked.forEach { rowLetters ->
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(2.dp)
                ) {
                    rowLetters.forEach { letter ->
                        val alreadyGuessed = state.value.guessedLetters.contains(letter)
                        OutlinedButton(
                            onClick = { viewModel.guess(letter) },
                            enabled = !alreadyGuessed && !state.value.gameOver,
                            modifier = Modifier.padding(2.dp)
                        ) {
                            Text(text = letter.toString())
                        }
                    }
                }
            }
        }

        // Botón de reiniciar
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(onClick = { viewModel.resetGame() }) {
                Text(text = "Reiniciar juego")
            }
        }
    }
}


@Composable
private fun viewModelSecretWordPlaceholder(): String {
    return "KOTLIN"
}

@Preview(showBackground = true)
@Composable
fun HangmanScreenPreview() {
    HangmanScreen()
}
