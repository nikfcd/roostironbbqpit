package com.roostironbbqpit.arroobbq.activities

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.models.GameState
import com.roostironbbqpit.arroobbq.utils.GameManager

class ServeCustomersActivity : AppCompatActivity() {
    
    private lateinit var gameManager: GameManager
    private lateinit var gameState: GameState
    
    private lateinit var textMoneyDisplay: TextView
    private lateinit var textCustomerOrder: TextView
    private lateinit var textEarnings: TextView
    private lateinit var textCustomersServed: TextView
    private lateinit var textEarningsPerTap: TextView
    private lateinit var buttonServe: Button
    
    private var sessionCustomersServed = 0
    private val customerOrders = listOf(
        "🧑 Customer wants Brisket!",
        "👨 Customer wants Ribs!",
        "👩 Customer wants Pulled Pork!",
        "🧔 Customer wants Chicken!",
        "👴 Customer wants Burnt Ends!",
        "👵 Customer wants BBQ Platter!"
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_serve_customers)
        
        gameManager = GameManager(this)
        gameState = gameManager.loadGameState()
        
        initializeViews()
        updateUI()
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        buttonServe.setOnClickListener {
            serveCustomer()
        }
    }
    
    private fun initializeViews() {
        textMoneyDisplay = findViewById(R.id.textMoneyDisplay)
        textCustomerOrder = findViewById(R.id.textCustomerOrder)
        textEarnings = findViewById(R.id.textEarnings)
        textCustomersServed = findViewById(R.id.textCustomersServed)
        textEarningsPerTap = findViewById(R.id.textEarningsPerTap)
        buttonServe = findViewById(R.id.buttonServe)
    }
    
    private fun serveCustomer() {
        val earningsPerTap = calculateEarningsPerTap()
        
        gameState.money += earningsPerTap
        gameState.customersServed++
        gameState.totalEarnings += earningsPerTap
        gameState.reputation += 1
        sessionCustomersServed++
        
        gameManager.saveGameState(gameState)
        
        // Show earnings animation
        textEarnings.text = "+$$earningsPerTap"
        textEarnings.visibility = View.VISIBLE
        textEarnings.alpha = 1f
        
        ObjectAnimator.ofFloat(textEarnings, "alpha", 1f, 0f).apply {
            duration = 1000
            start()
        }
        
        // Animate button
        buttonServe.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction {
            buttonServe.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
        }.start()
        
        // Update customer order
        textCustomerOrder.text = customerOrders.random()
        
        updateUI()
    }
    
    private fun calculateEarningsPerTap(): Int {
        var earnings = 10 // Base earnings
        earnings += gameState.smokers * 5
        earnings += gameState.restaurantLevel * 3
        
        // Bonus from upgrades
        if (gameState.upgrades["premium_meats"] == true) earnings += 5
        if (gameState.upgrades["secret_sauce"] == true) earnings += 8
        if (gameState.upgrades["faster_service"] == true) earnings += 10
        
        return earnings
    }
    
    private fun updateUI() {
        textMoneyDisplay.text = "$$${gameState.money}"
        textCustomersServed.text = "$sessionCustomersServed"
        textEarningsPerTap.text = "$$${calculateEarningsPerTap()}"
    }
}

