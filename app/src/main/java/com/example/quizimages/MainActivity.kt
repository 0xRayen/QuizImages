
package com.example.quizimages

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.graphics.Color
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var score = 0
    private var currentQuestionIndex = 0
    private var answeredQuestions = 0
    private var hasAnswered = false

    private lateinit var txtScore: TextView
    private lateinit var txtQuestionNumber: TextView
    private lateinit var txtQuestion: TextView
    private lateinit var txtFeedback: TextView
    private lateinit var txtResult: TextView

    private lateinit var imgQuestion: ImageView
    private lateinit var progressBar: ProgressBar

    private lateinit var btnChoice1: Button
    private lateinit var btnChoice2: Button
    private lateinit var btnChoice3: Button
    private lateinit var btnNext: Button
    private lateinit var btnReplay: Button

    private val questions = arrayOf(

        Question(
            text = "What shape has three sides?",
            imageResId = R.drawable.triangle,
            choices = listOf("Triangle", "Square", "Circle"),
            correctAnswerIndex = 0,
            imageDescription = "A triangle with three sides."
        ),

        Question(
            text = "What shape has four equal sides?",
            imageResId = R.drawable.square,
            choices = listOf("Circle", "Square", "Triangle"),
            correctAnswerIndex = 1,
            imageDescription = "A square with four equal sides."
        ),

        Question(
            text = "What shape is round?",
            imageResId = R.drawable.circle,
            choices = listOf("Triangle", "Rectangle", "Circle"),
            correctAnswerIndex = 2,
            imageDescription = "A circle."
        ),

        Question(
            text = "What shape has five points?",
            imageResId = R.drawable.star,
            choices = listOf("Star", "Square", "Circle"),
            correctAnswerIndex = 0,
            imageDescription = "A star with five points."
        ),

        Question(
            text = "What shape has four sides, with opposite sides equal?",
            imageResId = R.drawable.rectangle,
            choices = listOf("Triangle", "Rectangle", "Star"),
            correctAnswerIndex = 1,
            imageDescription = "A rectangle."
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtScore = findViewById(R.id.txt_score)
        txtQuestionNumber = findViewById(R.id.txt_question_number)
        txtQuestion = findViewById(R.id.txt_question)
        txtFeedback = findViewById(R.id.txt_feedback)
        txtResult = findViewById(R.id.txt_result)

        imgQuestion = findViewById(R.id.img_question)
        progressBar = findViewById(R.id.progress_bar)

        btnChoice1 = findViewById(R.id.btn_choice_1)
        btnChoice2 = findViewById(R.id.btn_choice_2)
        btnChoice3 = findViewById(R.id.btn_choice_3)
        btnNext = findViewById(R.id.btn_next)
        btnReplay = findViewById(R.id.btn_replay)

        displayQuestion()

        btnChoice1.setOnClickListener {
            checkAnswer(0)
        }

        btnChoice2.setOnClickListener {
            checkAnswer(1)
        }

        btnChoice3.setOnClickListener {
            checkAnswer(2)
        }

        btnNext.setOnClickListener {
            if (currentQuestionIndex == questions.lastIndex) {
                showResult()
            } else {
                nextQuestion()
            }
        }

        btnReplay.setOnClickListener {
            replayQuiz()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }

    private fun displayQuestion() {

        val question = questions[currentQuestionIndex]

        imgQuestion.setImageResource(question.imageResId)
        imgQuestion.contentDescription = question.imageDescription

        txtQuestion.text = question.text

        btnChoice1.text = question.choices[0]
        btnChoice2.text = question.choices[1]
        btnChoice3.text = question.choices[2]

        txtQuestionNumber.text =
            "Question ${currentQuestionIndex + 1} / ${questions.size}"

        txtScore.text = "Score: $score / ${questions.size}"

        progressBar.progress = answeredQuestions
    }

    private fun checkAnswer(selectedAnswerIndex: Int) {

        if (hasAnswered) {
            return
        }

        hasAnswered = true

        val question = questions[currentQuestionIndex]

        if (selectedAnswerIndex == question.correctAnswerIndex) {

            score++

            txtFeedback.text = "Correct answer!"
            txtFeedback.setTextColor(Color.GREEN)

        } else {

            txtFeedback.text = "Wrong answer!"
            txtFeedback.setTextColor(Color.RED)
        }

        answeredQuestions++

        txtScore.text = "Score: $score / ${questions.size}"
        progressBar.progress = answeredQuestions

        btnChoice1.isEnabled = false
        btnChoice2.isEnabled = false
        btnChoice3.isEnabled = false

        btnNext.isEnabled = true

        if (currentQuestionIndex == questions.lastIndex) {
            btnNext.text = "Voir le résultat"
        }
    }

    private fun nextQuestion() {

        currentQuestionIndex++

        hasAnswered = false

        txtFeedback.text = ""

        btnChoice1.isEnabled = true
        btnChoice2.isEnabled = true
        btnChoice3.isEnabled = true

        btnNext.isEnabled = false
        btnNext.text = "Question suivante"

        displayQuestion()
    }

    private fun showResult() {

        txtResult.text = "Your final score: $score / ${questions.size}"
        txtResult.visibility = View.VISIBLE

        txtQuestionNumber.visibility = View.GONE
        imgQuestion.visibility = View.GONE
        txtQuestion.visibility = View.GONE

        btnChoice1.visibility = View.GONE
        btnChoice2.visibility = View.GONE
        btnChoice3.visibility = View.GONE

        txtFeedback.visibility = View.GONE
        btnNext.visibility = View.GONE

        btnReplay.visibility = View.VISIBLE
    }

    private fun replayQuiz() {

        score = 0
        currentQuestionIndex = 0
        answeredQuestions = 0
        hasAnswered = false

        txtQuestionNumber.visibility = View.VISIBLE
        imgQuestion.visibility = View.VISIBLE
        txtQuestion.visibility = View.VISIBLE

        btnChoice1.visibility = View.VISIBLE
        btnChoice2.visibility = View.VISIBLE
        btnChoice3.visibility = View.VISIBLE

        txtFeedback.visibility = View.VISIBLE
        btnNext.visibility = View.VISIBLE

        txtResult.visibility = View.GONE
        btnReplay.visibility = View.GONE

        btnChoice1.isEnabled = true
        btnChoice2.isEnabled = true
        btnChoice3.isEnabled = true

        btnNext.isEnabled = false
        btnNext.text = "Question suivante"

        txtFeedback.text = ""

        progressBar.progress = 0

        displayQuestion()
    }
}
