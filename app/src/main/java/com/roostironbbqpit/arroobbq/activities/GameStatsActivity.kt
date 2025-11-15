package com.roostironbbqpit.arroobbq.activities

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.models.GameState
import com.roostironbbqpit.arroobbq.utils.GameManager

class GameStatsActivity : AppCompatActivity() {
    
    private lateinit var gameManager: GameManager
    private lateinit var gameState: GameState
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game_stats)
        
        gameManager = GameManager(this)
        gameState = gameManager.loadGameState()
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        findViewById<Button>(R.id.buttonResetGame).setOnClickListener {
            showResetConfirmation()
        }
        
        loadStats()
    }
    
    private fun loadStats() {
        findViewById<TextView>(R.id.textTotalEarnings).text = 
            "💰 Total Earnings: $${gameState.totalEarnings}"
        
        findViewById<TextView>(R.id.textTotalCustomers).text = 
            "👥 Customers Served: ${gameState.customersServed}"
        
        findViewById<TextView>(R.id.textRestaurantLevel).text = 
            "🏪 Restaurant Level: ${gameState.restaurantLevel}"
        
        val earningsPerTap = calculateEarningsPerTap()
        findViewById<TextView>(R.id.textIncomePerTap).text = 
            "🍖 Income per Tap: $$earningsPerTap"
        
        val passiveIncome = gameState.employees * 20 + gameState.smokers * 10
        findViewById<TextView>(R.id.textPassiveIncome).text = 
            "⏰ Passive Income: $$passiveIncome/hour"
    }
    
    private fun calculateEarningsPerTap(): Int {
        var earnings = 10
        earnings += gameState.smokers * 5
        earnings += gameState.restaurantLevel * 3
        
        if (gameState.upgrades["premium_meats"] == true) earnings += 5
        if (gameState.upgrades["secret_sauce"] == true) earnings += 8
        if (gameState.upgrades["faster_service"] == true) earnings += 10
        
        return earnings
    }
    
    private fun showResetConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Reset Game?")
            .setMessage("Are you sure you want to reset all progress? This cannot be undone!")
            .setPositiveButton("Reset") { _, _ ->
                gameManager.resetGame()
                finish()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}

