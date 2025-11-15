package com.roostironbbqpit.arroobbq.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.roostironbbqpit.arroobbq.R

class MainMenuActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu)
        
        findViewById<android.view.View>(R.id.cardCalculator).setOnClickListener {
            startActivity(Intent(this, BbqCalculatorActivity::class.java))
        }
        
        findViewById<android.view.View>(R.id.cardCookbook).setOnClickListener {
            startActivity(Intent(this, CookbookActivity::class.java))
        }
        
        findViewById<android.view.View>(R.id.cardQuiz).setOnClickListener {
            startActivity(Intent(this, QuizMenuActivity::class.java))
        }
        
        findViewById<android.view.View>(R.id.cardStats).setOnClickListener {
            startActivity(Intent(this, StatsActivity::class.java))
        }
        
        findViewById<android.view.View>(R.id.cardGame).setOnClickListener {
            startActivity(Intent(this, BbqTycoonMenuActivity::class.java))
        }
    }
}

