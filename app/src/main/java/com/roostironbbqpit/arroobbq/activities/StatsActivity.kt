package com.roostironbbqpit.arroobbq.activities

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.data.QuizDataProvider
import com.roostironbbqpit.arroobbq.utils.QuizStatsManager

class StatsActivity : AppCompatActivity() {
    
    private lateinit var statsManager: QuizStatsManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stats)
        
        statsManager = QuizStatsManager(this)
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        loadStats()
    }
    
    private fun loadStats() {
        // Overall stats
        val totalQuizzes = statsManager.getTotalQuizzesCompleted()
        findViewById<TextView>(R.id.textTotalQuizzes).text = totalQuizzes.toString()
        
        val allResults = statsManager.getAllResults()
        val averageScore = if (allResults.isEmpty()) 0.0 else {
            allResults.map { it.score.toDouble() / it.totalQuestions * 100 }.average()
        }
        findViewById<TextView>(R.id.textAverageScore).text = "${averageScore.toInt()}%"
        
        // Achievements
        loadAchievements(totalQuizzes, averageScore)
        
        // Quiz progress
        loadQuizProgress()
    }
    
    private fun loadAchievements(totalQuizzes: Int, averageScore: Double) {
        val layoutAchievements = findViewById<LinearLayout>(R.id.layoutAchievements)
        layoutAchievements.removeAllViews()
        
        val achievements = mutableListOf<Pair<String, Boolean>>()
        
        // Define achievements
        achievements.add("🔥 First Steps" to (totalQuizzes >= 1))
        achievements.add("📚 Knowledge Seeker" to (totalQuizzes >= 5))
        achievements.add("🎓 BBQ Scholar" to (totalQuizzes >= 10))
        achievements.add("⭐ High Achiever" to (averageScore >= 75))
        achievements.add("🏆 BBQ Master" to (averageScore >= 90))
        achievements.add("💯 Perfectionist" to (statsManager.getAllResults().any { 
            it.score == it.totalQuestions 
        }))
        
        val quizzes = QuizDataProvider.getAllQuizzes()
        val allQuizzesCompleted = quizzes.all { quiz ->
            statsManager.getQuizCompletionCount(quiz.id) > 0
        }
        achievements.add("🌟 Complete Collection" to allQuizzesCompleted)
        
        achievements.forEach { (title, unlocked) ->
            val achievementView = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(0, 24, 0, 24)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
            }
            
            val textView = TextView(this).apply {
                text = if (unlocked) title else "🔒 ${title.substring(2)}"
                textSize = 18f
                setTextColor(if (unlocked) getColor(R.color.ember_red) else getColor(R.color.hickory_brown))
                alpha = if (unlocked) 1.0f else 0.5f
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
            }
            
            achievementView.addView(textView)
            layoutAchievements.addView(achievementView)
        }
    }
    
    private fun loadQuizProgress() {
        val layoutQuizProgress = findViewById<LinearLayout>(R.id.layoutQuizProgress)
        layoutQuizProgress.removeAllViews()
        
        val quizzes = QuizDataProvider.getAllQuizzes()
        
        quizzes.forEach { quiz ->
            val quizCard = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = ContextCompat.getDrawable(this@StatsActivity, R.drawable.card_background)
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
                textSize = 20f
                setTextColor(getColor(R.color.ember_red))
                setTypeface(null, android.graphics.Typeface.BOLD)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 24
                }
            }
            quizCard.addView(titleText)
            
            // Stats
            val completionCount = statsManager.getQuizCompletionCount(quiz.id)
            val bestScore = statsManager.getBestScoreForQuiz(quiz.id)
            val averageScore = statsManager.getAverageScoreForQuiz(quiz.id)
            
            val statsLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 16
                }
            }
            
            val statsText1 = TextView(this).apply {
                text = "Attempts: $completionCount"
                textSize = 14f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            }
            statsLayout.addView(statsText1)
            
            val statsText2 = TextView(this).apply {
                text = "Best: $bestScore/${quiz.questions.size}"
                textSize = 14f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            }
            statsLayout.addView(statsText2)
            
            quizCard.addView(statsLayout)
            
            // Progress bar
            val progressBar = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
                max = 100
                progress = if (completionCount > 0) averageScore.toInt() else 0
                progressDrawable = ContextCompat.getDrawable(this@StatsActivity, R.drawable.button_primary)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    32
                ).apply {
                    bottomMargin = 12
                }
            }
            quizCard.addView(progressBar)
            
            // Average score text
            val avgText = TextView(this).apply {
                text = if (completionCount > 0) {
                    "Average Score: ${averageScore.toInt()}%"
                } else {
                    "Not attempted yet"
                }
                textSize = 16f
                setTextColor(getColor(R.color.hickory_brown))
                setTypeface(null, android.graphics.Typeface.BOLD)
            }
            quizCard.addView(avgText)
            
            layoutQuizProgress.addView(quizCard)
        }
    }
}

