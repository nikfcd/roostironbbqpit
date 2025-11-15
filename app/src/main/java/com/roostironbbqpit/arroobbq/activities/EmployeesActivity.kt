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
import com.roostironbbqpit.arroobbq.models.Employee
import com.roostironbbqpit.arroobbq.models.GameState
import com.roostironbbqpit.arroobbq.utils.GameManager

class EmployeesActivity : AppCompatActivity() {
    
    private lateinit var gameManager: GameManager
    private lateinit var gameState: GameState
    private lateinit var textMoneyDisplay: TextView
    
    private val employees = listOf(
        Employee("Junior Pitmaster", 150, 15, "👨‍🍳"),
        Employee("Senior Pitmaster", 300, 35, "👨‍🍳"),
        Employee("BBQ Chef", 500, 60, "👩‍🍳"),
        Employee("Restaurant Manager", 800, 100, "👔"),
        Employee("Master Pitmaster", 1500, 200, "🏆")
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_employees)
        
        gameManager = GameManager(this)
        gameState = gameManager.loadGameState()
        
        textMoneyDisplay = findViewById(R.id.textMoneyDisplay)
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        loadEmployees()
    }
    
    private fun loadEmployees() {
        val layoutEmployees = findViewById<LinearLayout>(R.id.layoutEmployees)
        layoutEmployees.removeAllViews()
        
        textMoneyDisplay.text = "$$${gameState.money}"
        
        // Info card
        val infoCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = ContextCompat.getDrawable(this@EmployeesActivity, R.drawable.card_background)
            setPadding(48, 48, 48, 48)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 32
            }
        }
        
        val infoText = TextView(this).apply {
            text = "💡 Employees generate passive income even when you're away!\n\nCurrent employees: ${gameState.employees}\nPassive income: $${gameState.employees * 20}/hour"
            textSize = 16f
            setTextColor(getColor(R.color.hickory_brown))
        }
        infoCard.addView(infoText)
        layoutEmployees.addView(infoCard)
        
        // Employee cards
        employees.forEach { employee ->
            val employeeCard = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = ContextCompat.getDrawable(this@EmployeesActivity, R.drawable.card_background)
                setPadding(48, 48, 48, 48)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 32
                }
            }
            
            // Title
            val titleText = TextView(this).apply {
                text = "${employee.emoji} ${employee.name}"
                textSize = 20f
                setTextColor(getColor(R.color.ember_red))
                setTypeface(null, android.graphics.Typeface.BOLD)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 16
                }
            }
            employeeCard.addView(titleText)
            
            // Income info
            val incomeText = TextView(this).apply {
                text = "💰 Generates $${employee.incomePerHour}/hour"
                textSize = 16f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 24
                }
            }
            employeeCard.addView(incomeText)
            
            // Hire button
            val hireButton = Button(this).apply {
                text = "💵 HIRE - $${employee.cost}"
                textSize = 16f
                setTextColor(getColor(R.color.text_primary))
                background = ContextCompat.getDrawable(this@EmployeesActivity, R.drawable.button_primary)
                gravity = Gravity.CENTER
                setPadding(32, 32, 32, 32)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                isEnabled = gameState.money >= employee.cost
                
                setOnClickListener {
                    hireEmployee(employee)
                }
            }
            employeeCard.addView(hireButton)
            
            layoutEmployees.addView(employeeCard)
        }
    }
    
    private fun hireEmployee(employee: Employee) {
        if (gameState.money >= employee.cost) {
            gameState.money -= employee.cost
            gameState.employees++
            gameState.reputation += 5
            gameManager.saveGameState(gameState)
            
            Toast.makeText(this, "${employee.emoji} ${employee.name} hired!", Toast.LENGTH_SHORT).show()
            loadEmployees()
        } else {
            Toast.makeText(this, "Not enough money!", Toast.LENGTH_SHORT).show()
        }
    }
}

