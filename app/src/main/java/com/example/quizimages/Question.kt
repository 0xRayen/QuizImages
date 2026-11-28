package com.example.quizimages

data class Question(
    val text: String,
    val imageResId: Int,
    val choices: List<String>,
    val correctAnswerIndex: Int,
    val imageDescription: String
)