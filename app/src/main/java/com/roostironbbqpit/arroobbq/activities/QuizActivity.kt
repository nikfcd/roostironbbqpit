package com.roostironbbqpit.arroobbq.activities

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.data.QuizDataProvider
import com.roostironbbqpit.arroobbq.models.Quiz
import com.roostironbbqpit.arroobbq.models.QuizResult
import com.roostironbbqpit.arroobbq.utils.QuizStatsManager

class QuizActivity : AppCompatActivity() {
    
    private lateinit var quiz: Quiz
    private lateinit var statsManager: QuizStatsManager
    private var currentQuestionIndex = 0
    private var score = 0
    private var selectedAnswerIndex = -1
    
    private lateinit var textQuizTitle: TextView
    private lateinit var textProgress: TextView
    private lateinit var textQuestion: TextView
    private lateinit var radioGroupAnswers: RadioGroup
    private lateinit var buttonSubmitAnswer: Button
    private lateinit var textExplanation: TextView
    private lateinit var buttonNextQuestion: Button
    private lateinit var layoutQuestionContent: LinearLayout
    private lateinit var layoutResults: LinearLayout
    private lateinit var textFinalScore: TextView
    private lateinit var textScoreMessage: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)
        
        statsManager = QuizStatsManager(this)
        
        val quizId = intent.getStringExtra("QUIZ_ID") ?: return
        quiz = QuizDataProvider.getAllQuizzes().find { it.id == quizId } ?: return
        
        initializeViews()
        setupListeners()
        loadQuestion()
    }
    
    private fun initializeViews() {
        textQuizTitle = findViewById(R.id.textQuizTitle)
        textProgress = findViewById(R.id.textProgress)
        textQuestion = findViewById(R.id.textQuestion)
        radioGroupAnswers = findViewById(R.id.radioGroupAnswers)
        buttonSubmitAnswer = findViewById(R.id.buttonSubmitAnswer)
        textExplanation = findViewById(R.id.textExplanation)
        buttonNextQuestion = findViewById(R.id.buttonNextQuestion)
        layoutQuestionContent = findViewById(R.id.layoutQuestionContent)
        layoutResults = findViewById(R.id.layoutResults)
        textFinalScore = findViewById(R.id.textFinalScore)
        textScoreMessage = findViewById(R.id.textScoreMessage)
        
        textQuizTitle.text = "${quiz.emoji} ${quiz.title}"
    }
    
    private fun setupListeners() {
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        radioGroupAnswers.setOnCheckedChangeListener { _, checkedId ->
            selectedAnswerIndex = radioGroupAnswers.indexOfChild(findViewById(checkedId))
            buttonSubmitAnswer.isEnabled = true
        }
        
        buttonSubmitAnswer.setOnClickListener {
            checkAnswer()
        }
        
        buttonNextQuestion.setOnClickListener {
            nextQuestion()
        }
        
        findViewById<Button>(R.id.buttonReturnToMenu).setOnClickListener {
            finish()
        }
    }
    
    private fun loadQuestion() {
        if (currentQuestionIndex >= quiz.questions.size) {
            showResults()
            return
        }
        
        val question = quiz.questions[currentQuestionIndex]
        
        textProgress.text = "Question ${currentQuestionIndex + 1} of ${quiz.questions.size}"
        textQuestion.text = question.question
        
        // Clear and populate radio buttons
        radioGroupAnswers.removeAllViews()
        question.options.forEachIndexed { index, option ->
            val radioButton = RadioButton(this).apply {
                text = option
                textSize = 16f
                setTextColor(getColor(R.color.hickory_brown))
                setPadding(24, 24, 24, 24)
                id = View.generateViewId()
            }
            radioGroupAnswers.addView(radioButton)
        }
        
        // Reset UI state
        selectedAnswerIndex = -1
        buttonSubmitAnswer.isEnabled = false
        textExplanation.visibility = View.GONE
        buttonNextQuestion.visibility = View.GONE
        radioGroupAnswers.clearCheck()
    }
    
    private fun checkAnswer() {
        val question = quiz.questions[currentQuestionIndex]
        val isCorrect = selectedAnswerIndex == question.correctAnswerIndex
        
        if (isCorrect) {
            score++
            textExplanation.text = "✅ Correct!\n\n${question.explanation}"
            textExplanation.setBackgroundColor(Color.parseColor("#C8E6C9"))
        } else {
            textExplanation.text = "❌ Incorrect. The correct answer was: ${question.options[question.correctAnswerIndex]}\n\n${question.explanation}"
            textExplanation.setBackgroundColor(Color.parseColor("#FFCDD2"))
        }
        
        // Disable radio buttons
        for (i in 0 until radioGroupAnswers.childCount) {
            radioGroupAnswers.getChildAt(i).isEnabled = false
        }
        
        textExplanation.visibility = View.VISIBLE
        buttonNextQuestion.visibility = View.VISIBLE
        buttonSubmitAnswer.visibility = View.GONE
    }
    
    private fun nextQuestion() {
        currentQuestionIndex++
        buttonSubmitAnswer.visibility = View.VISIBLE
        loadQuestion()
    }
    
    private fun showResults() {
        layoutQuestionContent.visibility = View.GONE
        layoutResults.visibility = View.VISIBLE
        
        val percentage = (score.toDouble() / quiz.questions.size * 100).toInt()
        textFinalScore.text = "$score / ${quiz.questions.size}"
        
        val message = when {
            percentage >= 90 -> "🏆 Outstanding! You're a BBQ Master!"
            percentage >= 75 -> "🔥 Excellent! You really know your BBQ!"
            percentage >= 60 -> "👍 Good job! Keep learning!"
            percentage >= 50 -> "📚 Not bad! Review the material and try again."
            else -> "💪 Keep practicing! You'll get better!"
        }
        textScoreMessage.text = "$message\n\nYou scored $percentage%"
        
        // Save result
        val result = QuizResult(
            quizId = quiz.id,
            score = score,
            totalQuestions = quiz.questions.size,
            timestamp = System.currentTimeMillis()
        )
        statsManager.saveQuizResult(result)
    }
}

