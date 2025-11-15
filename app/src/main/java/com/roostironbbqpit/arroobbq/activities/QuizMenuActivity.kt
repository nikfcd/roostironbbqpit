package com.roostironbbqpit.arroobbq.activities

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.data.QuizDataProvider
import com.roostironbbqpit.arroobbq.utils.QuizStatsManager

class QuizMenuActivity : AppCompatActivity() {
    
    private lateinit var statsManager: QuizStatsManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz_menu)
        
        statsManager = QuizStatsManager(this)
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        loadQuizzes()
    }
    
    override fun onResume() {
        super.onResume()
        // Reload to update stats
        loadQuizzes()
    }
    
    private fun loadQuizzes() {
        val layoutQuizzes = findViewById<LinearLayout>(R.id.layoutQuizzes)
        layoutQuizzes.removeAllViews()
        
        val quizzes = QuizDataProvider.getAllQuizzes()
        
        quizzes.forEach { quiz ->
            val quizCard = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = ContextCompat.getDrawable(this@QuizMenuActivity, R.drawable.card_background)
                setPadding(48, 48, 48, 48)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 32
                }
            }
            
            // Quiz title
            val titleText = TextView(this).apply {
                text = "${quiz.emoji} ${quiz.title}"
                textSize = 24f
                setTextColor(getColor(R.color.ember_red))
                setTypeface(null, android.graphics.Typeface.BOLD)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 12
                }
            }
            quizCard.addView(titleText)
            
            // Description
            val descText = TextView(this).apply {
                text = quiz.description
                textSize = 16f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 12
                }
            }
            quizCard.addView(descText)
            
            // Stats
            val completionCount = statsManager.getQuizCompletionCount(quiz.id)
            val bestScore = statsManager.getBestScoreForQuiz(quiz.id)
            val statsText = TextView(this).apply {
                text = "📊 ${quiz.questions.size} questions  •  Completed: $completionCount times  •  Best: $bestScore/${quiz.questions.size}"
                textSize = 14f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 24
                }
            }
            quizCard.addView(statsText)
            
            // Start button
            val startButton = Button(this).apply {
                text = "🚀 START QUIZ"
                textSize = 16f
                setTextColor(getColor(R.color.text_primary))
                background = ContextCompat.getDrawable(this@QuizMenuActivity, R.drawable.button_primary)
                gravity = Gravity.CENTER
                setPadding(32, 32, 32, 32)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                setOnClickListener {
                    val intent = Intent(this@QuizMenuActivity, QuizActivity::class.java)
                    intent.putExtra("QUIZ_ID", quiz.id)
                    startActivity(intent)
                }
            }
            quizCard.addView(startButton)
            
            layoutQuizzes.addView(quizCard)
        }
    }
}

