package com.roostironbbqpit.arroobbq.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.models.GameState
import com.roostironbbqpit.arroobbq.utils.GameManager

class BbqTycoonMenuActivity : AppCompatActivity() {
    
    private lateinit var gameManager: GameManager
    private lateinit var gameState: GameState
    
    private lateinit var textMoney: TextView
    private lateinit var textReputation: TextView
    private lateinit var textSmokers: TextView
    private lateinit var textEmployees: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bbq_tycoon_menu)
        
        gameManager = GameManager(this)
        gameState = gameManager.loadGameState()
        
        // Check for offline earnings
        val offlineEarnings = gameManager.calculateOfflineEarnings()
        if (offlineEarnings > 0) {
            gameState.money += offlineEarnings
            gameManager.saveGameState(gameState)
            Toast.makeText(this, "💰 You earned $$offlineEarnings while away!", Toast.LENGTH_LONG).show()
        }
        
        initializeViews()
        updateUI()
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        findViewById<Button>(R.id.buttonServeCustomers).setOnClickListener {
            startActivity(Intent(this, ServeCustomersActivity::class.java))
        }
        
        findViewById<Button>(R.id.buttonUpgrades).setOnClickListener {
            startActivity(Intent(this, UpgradesActivity::class.java))
        }
        
        findViewById<Button>(R.id.buttonEmployees).setOnClickListener {
            startActivity(Intent(this, EmployeesActivity::class.java))
        }
        
        findViewById<Button>(R.id.buttonStats).setOnClickListener {
            startActivity(Intent(this, GameStatsActivity::class.java))
        }
    }
    
    override fun onResume() {
        super.onResume()
        gameState = gameManager.loadGameState()
        updateUI()
    }
    
    private fun initializeViews() {
        textMoney = findViewById(R.id.textMoney)
        textReputation = findViewById(R.id.textReputation)
        textSmokers = findViewById(R.id.textSmokers)
        textEmployees = findViewById(R.id.textEmployees)
    }
    
    private fun updateUI() {
        textMoney.text = "$$${gameState.money}"
        textReputation.text = "${gameState.reputation}"
        textSmokers.text = "${gameState.smokers}"
        textEmployees.text = "${gameState.employees}"
    }
}

