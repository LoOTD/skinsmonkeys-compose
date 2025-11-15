package com.example.skinsmonkeys_compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun QuizScreen(onBackToMain: () -> Unit) {
    val viewModel: QuizViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val quizState by viewModel.quizState.collectAsState()

    if (quizState.showResults) {
        ResultsScreen(
            correctAnswers = quizState.correctAnswers,
            incorrectAnswers = quizState.incorrectAnswers,
            onBackToMain = onBackToMain,
            onRestartQuiz = { viewModel.restartQuiz() }
        )
    } else {
        QuestionScreen(quizState = quizState, viewModel = viewModel)
    }
}

@Composable
fun QuestionScreen(quizState: QuizState, viewModel: QuizViewModel) {
    val currentQuestion = quizState.currentQuestion ?: return

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1a1a1a), Color(0xFF2d2d2d))
                )
            )
            .padding(16.dp)
    ) {
        item {
            // Заголовок с номером вопроса
            Text(
                text = "Вопрос ${quizState.currentQuestionIndex + 1} из ${quizState.totalQuestions}",
                color = Color(0xFFf5c71b),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                textAlign = TextAlign.Center
            )

            Text(
                text = currentQuestion.question,
                color = Color.White,
                fontSize = 18.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                textAlign = TextAlign.Center
            )
        }

        when (currentQuestion.type) {
            QuestionType.MULTIPLE_CHOICE -> {
                item(key = "question_${quizState.currentQuestionIndex}") {


                    MultipleChoiceQuestion(
                        question = currentQuestion,
                        onSubmitAnswer = { selectedIndices ->

                            viewModel.submitMultipleChoiceAnswer(selectedIndices)
                        }
                    )


                }
            }
            QuestionType.FREE_TEXT -> {
                item(key = "question_${quizState.currentQuestionIndex}") {
                    FreeTextQuestion(
                        onSubmitAnswer = { answer ->
                            viewModel.submitAnswer(answer)
                        }
                    )
                }
            }
            QuestionType.IMAGE_QUESTION -> {
                item(key = "question_${quizState.currentQuestionIndex}") {
                    ImageQuestion(
                        question = currentQuestion,
                        onSubmitAnswer = { answer ->
                            viewModel.submitAnswer(answer)
                        }
                    )
                }
            }
        }

        item {
            Button(
                onClick = { viewModel.nextQuestion() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFf5c71b)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
            ) {
                Text(
                    text = if (quizState.currentQuestionIndex == quizState.totalQuestions - 1) {
                        "Завершить квиз"
                    } else {
                        "Следующий вопрос"
                    },
                    color = Color(0xFF3b2600),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun MultipleChoiceQuestion(
    question: QuizQuestion,
    onSubmitAnswer: (List<Int>) -> Unit
) {
    var selectedOptions by remember { mutableStateOf<List<Int>>(emptyList()) }

    Column {
        question.options?.forEachIndexed { index, option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = selectedOptions.contains(index),
                    onCheckedChange = { checked ->

                        selectedOptions = if (checked) {
                            selectedOptions + index

                        } else {
                            selectedOptions - index

                        }

                        onSubmitAnswer(selectedOptions)
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFFf5c71b)
                    )
                )
                Text(
                    text = option,
                    color = Color.White,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
fun FreeTextQuestion(onSubmitAnswer: (String) -> Unit) {
    var answer by remember { mutableStateOf("") }

    OutlinedTextField(
        value = answer,
        onValueChange = {
            answer = it
            onSubmitAnswer(it)
        },


        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        placeholder = {
            Text(
                text = "Введите ваш ответ...",
                color = Color(0xFF8a877f)
            )
        },
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color(0xFFaea89b),
            unfocusedTextColor = Color(0xFFaea89b),
            focusedContainerColor = Color(0xFF3f3c38),
            unfocusedContainerColor = Color(0xFF3f3c38),
            focusedIndicatorColor = Color(0xFFf5c71b),
            unfocusedIndicatorColor = Color(0xFF5a574f),
            cursorColor = Color(0xFFf5c71b)
        )
    )
}

@Composable
fun ImageQuestion(
    question: QuizQuestion,
    onSubmitAnswer: (String) -> Unit
) {
    var answer by remember { mutableStateOf("") }

    Column {
        // Изображение вопроса
        question.imageRes?.let { imageRes ->
            androidx.compose.foundation.Image(
                painter = painterResource(id = imageRes),
                contentDescription = "Изображение для вопроса",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(bottom = 16.dp),
                contentScale = ContentScale.Fit
            )
        }

        // Поле для ответа
        OutlinedTextField(
            value = answer,
            onValueChange = {
                answer = it
                onSubmitAnswer(it)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
            placeholder = {
                Text(
                    text = "Введите ваш ответ...",
                    color = Color(0xFF8a877f)
                )
            },
            colors = TextFieldDefaults.colors(
                focusedTextColor = Color(0xFFaea89b),
                unfocusedTextColor = Color(0xFFaea89b),
                focusedContainerColor = Color(0xFF3f3c38),
                unfocusedContainerColor = Color(0xFF3f3c38),
                focusedIndicatorColor = Color(0xFFf5c71b),
                unfocusedIndicatorColor = Color(0xFF5a574f),
                cursorColor = Color(0xFFf5c71b)
            )
        )
    }
}

@Composable
fun ResultsScreen(
    correctAnswers: Int,
    incorrectAnswers: Int,
    onBackToMain: () -> Unit,
    onRestartQuiz: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1a1a1a), Color(0xFF2d2d2d))
                )
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text(
                text = "Результаты квиза",
                color = Color(0xFFf5c71b),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            Text(
                text = "Правильных ответов: $correctAnswers",
                color = Color.Green,
                fontSize = 24.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = "Неправильных ответов: $incorrectAnswers",
                color = Color.Red,
                fontSize = 24.sp,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            Button(
                onClick = onBackToMain,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFf5c71b)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = "На главную",
                    color = Color(0xFF3b2600),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = onRestartQuiz,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3f3c38)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = "Пройти еще раз",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}