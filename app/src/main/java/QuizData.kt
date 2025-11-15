package com.example.skinsmonkeys_compose
import com.example.skinsmokeys_cmpose.R

data class QuizQuestion(
    val id: Int,
    val type: QuestionType,
    val question: String,
    val imageRes: Int? = null,
    val options: List<String>? = null,
    val correctAnswers: List<String>,
    val correctMultipleAnswers: List<Int>? = null
)

enum class QuestionType {
    MULTIPLE_CHOICE,
    FREE_TEXT,
    IMAGE_QUESTION
}

object QuizRepository {
    fun getQuizQuestions(): List<QuizQuestion> {
        return listOf(
            QuizQuestion(
                id = 1,
                type = QuestionType.MULTIPLE_CHOICE,
                question = "Какие из перечисленных скинов являются ножами в CS:2?",
                options = listOf("Karambit", "AK-47", "Butterfly Knife", "AWP", "M9 Bayonet"),
                correctAnswers = listOf(),
                correctMultipleAnswers = listOf(0, 2, 4)
            ),
            QuizQuestion(
                id = 2,
                type = QuestionType.MULTIPLE_CHOICE,
                question = "Какие характеристики влияют на цену скина?",
                options = listOf("Редкость", "Статус завода", "Паттерн", "Наличие наклеек", "Имя игрока"),
                correctAnswers = listOf(),
                correctMultipleAnswers = listOf(0, 1, 2, 3)
            ),

            QuizQuestion(
                id = 3,
                type = QuestionType.FREE_TEXT,
                question = "Как называется самый редкий скин в CS:2?",
                correctAnswers = listOf("Howl", "M4A4 Howl")
            ),
            QuizQuestion(
                id = 4,
                type = QuestionType.FREE_TEXT,
                question = "Какой максимальный уровень float значения у скина?",
                correctAnswers = listOf("1", "1.0", "1.00")
            ),

            QuizQuestion(
                id = 5,
                type = QuestionType.IMAGE_QUESTION,
                question = "Как называется этот нож?",
                imageRes = R.drawable.knife1,
                correctAnswers = listOf("Butterfly Knife", "Бабочка")
            ),
            QuizQuestion(
                id = 6,
                type = QuestionType.IMAGE_QUESTION,
                question = "Как называется этот вид оружия?",
                imageRes = R.drawable.awp_green,
                correctAnswers = listOf("AWP", "АВП")
            )
        )
    }
}