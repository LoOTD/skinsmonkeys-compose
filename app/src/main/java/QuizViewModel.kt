package com.example.skinsmonkeys_compose

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {
    private val _quizState = MutableStateFlow(QuizState())
    val quizState: StateFlow<QuizState> = _quizState.asStateFlow()

    private val questions = QuizRepository.getQuizQuestions()

    init {
        startQuiz()
    }

    private fun startQuiz() {
        viewModelScope.launch {
            _quizState.value = QuizState(
                currentQuestionIndex = 0,
                totalQuestions = questions.size,
                currentQuestion = questions[0],
                userAnswers = mutableListOf(),
                showResults = false
            )
        }
    }

    fun submitAnswer(answer: String) {
        val currentState = _quizState.value
        val updatedAnswers = currentState.userAnswers.toMutableList()

        if (currentState.currentQuestionIndex < updatedAnswers.size) {

            updatedAnswers[currentState.currentQuestionIndex] = answer
        } else {

            updatedAnswers.add(answer)
        }

        _quizState.value = currentState.copy(userAnswers = updatedAnswers)
    }

    fun submitMultipleChoiceAnswer(selectedIndices: List<Int>) {
        val answer = selectedIndices.joinToString(",")
        submitAnswer(answer)
    }

    fun nextQuestion() {
        val currentState = _quizState.value
        val nextIndex = currentState.currentQuestionIndex + 1

        if (nextIndex < questions.size) {
            _quizState.value = currentState.copy(
                currentQuestionIndex = nextIndex,
                currentQuestion = questions[nextIndex]
            )
        } else {
            showResults()
        }
    }

    private fun showResults() {
        val currentState = _quizState.value
        val userAnswers = currentState.userAnswers
        var correctCount = 0

        questions.forEachIndexed { index, question ->
            if (isAnswerCorrect(question, userAnswers.getOrNull(index) ?: "")) {
                correctCount++
            }
        }

        _quizState.value = currentState.copy(
            showResults = true,
            correctAnswers = correctCount,
            incorrectAnswers = questions.size - correctCount
        )
    }

    private fun isAnswerCorrect(question: QuizQuestion, userAnswer: String): Boolean {
        return when (question.type) {
            QuestionType.MULTIPLE_CHOICE -> {
                val userSelections = userAnswer.split(",")
                    .mapNotNull { it.toIntOrNull() }
                    .sorted()

                val correctSelections = question.correctMultipleAnswers?.sorted() ?: emptyList<Int>()

                userSelections == correctSelections
            }
            QuestionType.FREE_TEXT, QuestionType.IMAGE_QUESTION -> {
                question.correctAnswers.any { correctAnswer ->
                    userAnswer.trim().equals(correctAnswer.trim(), ignoreCase = true)
                }
            }
        }
    }

    fun restartQuiz() {
        startQuiz()
    }
}

data class QuizState(
    val currentQuestionIndex: Int = 0,
    val totalQuestions: Int = 0,
    val currentQuestion: QuizQuestion? = null,
    val userAnswers: List<String> = emptyList(),
    val showResults: Boolean = false,
    val correctAnswers: Int = 0,
    val incorrectAnswers: Int = 0
)