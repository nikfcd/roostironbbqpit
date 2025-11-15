package com.roostironbbqpit.arroobbq.models

data class Quiz(
    val id: String,
    val title: String,
    val emoji: String,
    val description: String,
    val questions: List<QuizQuestion>
)

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

data class QuizResult(
    val quizId: String,
    val score: Int,
    val totalQuestions: Int,
    val timestamp: Long
)

