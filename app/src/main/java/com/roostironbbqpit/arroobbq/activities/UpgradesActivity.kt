package com.roostironbbqpit.arroobbq.activities

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.models.GameState
import com.roostironbbqpit.arroobbq.models.Upgrade
import com.roostironbbqpit.arroobbq.utils.GameManager

class UpgradesActivity : AppCompatActivity() {
    
    private lateinit var gameManager: GameManager
    private lateinit var gameState: GameState
    private lateinit var textMoneyDisplay: TextView
    
    private val upgrades = listOf(
        Upgrade("extra_smoker", "Extra Smoker", "Add another smoker to cook more BBQ", 200, "🔥", incomeBonus = 5),
        Upgrade("premium_meats", "Premium Meats", "Use high-quality meats for better reputation", 300, "🥩", reputationBonus = 10, incomeBonus = 5),
        Upgrade("secret_sauce", "Secret Sauce", "Special sauce that customers love", 400, "🍯", reputationBonus = 15, incomeBonus = 8),
        Upgrade("outdoor_seating", "Outdoor Seating", "Expand seating capacity", 500, "🪑", reputationBonus = 20),
        Upgrade("faster_service", "Faster Service", "Improve kitchen efficiency", 600, "⚡", incomeBonus = 10),
        Upgrade("live_music", "Live Music", "Attract more customers with entertainment", 800, "🎵", reputationBonus = 30),
        Upgrade("catering_service", "Catering Service", "Offer catering for events", 1000, "🚚", incomeBonus = 20),
        Upgrade("bbq_competition", "BBQ Competition Wins", "Win competitions for prestige", 1500, "🏆", reputationBonus = 50),
        Upgrade("franchise", "Open Franchise", "Expand to multiple locations", 3000, "🏪", incomeBonus = 50, reputationBonus = 100)
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_upgrades)
        
        gameManager = GameManager(this)
        gameState = gameManager.loadGameState()
        
        textMoneyDisplay = findViewById(R.id.textMoneyDisplay)
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        loadUpgrades()
    }
    
    private fun loadUpgrades() {
        val layoutUpgrades = findViewById<LinearLayout>(R.id.layoutUpgrades)
        layoutUpgrades.removeAllViews()
        
        textMoneyDisplay.text = "$$${gameState.money}"
        
        upgrades.forEach { upgrade ->
            val isPurchased = gameState.upgrades[upgrade.id] == true
            
            val upgradeCard = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = ContextCompat.getDrawable(this@UpgradesActivity, R.drawable.card_background)
                setPadding(48, 48, 48, 48)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 32
                }
                alpha = if (isPurchased) 0.5f else 1.0f
            }
            
            // Title
            val titleText = TextView(this).apply {
                text = "${upgrade.emoji} ${upgrade.name}"
                textSize = 20f
                setTextColor(getColor(R.color.ember_red))
                setTypeface(null, android.graphics.Typeface.BOLD)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 12
                }
            }
            upgradeCard.addView(titleText)
            
            // Description
            val descText = TextView(this).apply {
                text = upgrade.description
                textSize = 16f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 16
                }
            }
            upgradeCard.addView(descText)
            
            // Benefits
            val benefitsText = TextView(this).apply {
                val benefits = mutableListOf<String>()
                if (upgrade.incomeBonus > 0) benefits.add("💰 +$${upgrade.incomeBonus} per tap")
                if (upgrade.reputationBonus > 0) benefits.add("⭐ +${upgrade.reputationBonus} reputation")
                text = benefits.joinToString("\n")
                textSize = 14f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 24
                }
            }
            upgradeCard.addView(benefitsText)
            
            // Purchase button
            val purchaseButton = Button(this).apply {
                text = if (isPurchased) "✅ PURCHASED" else "💵 BUY - $${upgrade.cost}"
                textSize = 16f
                setTextColor(getColor(R.color.text_primary))
                background = ContextCompat.getDrawable(
                    this@UpgradesActivity,
                    if (isPurchased) R.drawable.button_secondary else R.drawable.button_primary
                )
                gravity = Gravity.CENTER
                setPadding(32, 32, 32, 32)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                isEnabled = !isPurchased && gameState.money >= upgrade.cost
                
                setOnClickListener {
                    purchaseUpgrade(upgrade)
                }
            }
            upgradeCard.addView(purchaseButton)
            
            // Special handling for extra smoker
            if (upgrade.id == "extra_smoker" && !isPurchased) {
                purchaseButton.setOnClickListener {
                    if (gameState.money >= upgrade.cost) {
                        gameState.money -= upgrade.cost
                        gameState.smokers++
                        gameState.reputation += upgrade.reputationBonus
                        gameManager.saveGameState(gameState)
                        Toast.makeText(this, "🔥 Smoker purchased!", Toast.LENGTH_SHORT).show()
                        loadUpgrades()
                    }
                }
            }
            
            layoutUpgrades.addView(upgradeCard)
        }
    }
    
    private fun purchaseUpgrade(upgrade: Upgrade) {
        if (gameState.money >= upgrade.cost) {
            gameState.money -= upgrade.cost
            gameState.upgrades[upgrade.id] = true
            gameState.reputation += upgrade.reputationBonus
            gameManager.saveGameState(gameState)
            
            Toast.makeText(this, "${upgrade.emoji} ${upgrade.name} purchased!", Toast.LENGTH_SHORT).show()
            loadUpgrades()
        } else {
            Toast.makeText(this, "Not enough money!", Toast.LENGTH_SHORT).show()
        }
    }
}

