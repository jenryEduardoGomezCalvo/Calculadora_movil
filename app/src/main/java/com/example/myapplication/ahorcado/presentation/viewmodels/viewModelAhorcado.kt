package com.example.myapplication.ahorcado.presentation.viewmodels
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class HangmanUiState(
    val hiddenWord: String = "",
    val attemptsLeft: Int = 6,
    val guessedLetters: Set<Char> = emptySet(),
    val gameOver: Boolean = false,
    val gameWon: Boolean = false
)

class HangmanViewModel : ViewModel() {

    // Palabra a adivinar
    private val secretWord = "KOTLIN"

    private val _uiState = MutableStateFlow(
        HangmanUiState(
            hiddenWord = maskWord(secretWord, emptySet()),
            attemptsLeft = 6
        )
    )
    val uiState: StateFlow<HangmanUiState> = _uiState

    private fun maskWord(word: String, guessed: Set<Char>): String {
        return word.map { c ->
            if (guessed.contains(c.uppercaseChar())) c.uppercaseChar() else '_'
        }.joinToString(" ")
    }

    fun guess(letter: Char) {
        if (_uiState.value.gameOver) return

        val upper = letter.uppercaseChar()
        // Si ya fue usada, no hacemos nada
        if (_uiState.value.guessedLetters.contains(upper)) return

        val newGuessed = _uiState.value.guessedLetters + upper
        val isCorrect = secretWord.contains(upper)

        val newAttemptsLeft = if (isCorrect) {
            _uiState.value.attemptsLeft
        } else {
            _uiState.value.attemptsLeft - 1
        }

        val newHiddenWord = maskWord(secretWord, newGuessed)
        val wordCompleted = !newHiddenWord.contains('_')

        val gameWon = wordCompleted
        val gameOver = gameWon || newAttemptsLeft <= 0

        _uiState.value = _uiState.value.copy(
            hiddenWord = newHiddenWord,
            attemptsLeft = newAttemptsLeft,
            guessedLetters = newGuessed,
            gameOver = gameOver,
            gameWon = gameWon
        )
    }

    fun resetGame() {
        _uiState.value = HangmanUiState(
            hiddenWord = maskWord(secretWord, emptySet()),
            attemptsLeft = 6
        )
    }
}
