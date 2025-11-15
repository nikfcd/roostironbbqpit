package com.roostironbbqpit.arroobbq.activities

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.roostironbbqpit.arroobbq.R
import kotlin.math.roundToInt

class BbqCalculatorActivity : AppCompatActivity() {
    
    private lateinit var editNumberOfGuests: EditText
    private lateinit var radioGroupMeatType: RadioGroup
    private lateinit var editTemperature: EditText
    private lateinit var layoutResults: View
    private lateinit var textTotalMeat: TextView
    private lateinit var textCookingTime: TextView
    private lateinit var textCharcoal: TextView
    private lateinit var textWoodChips: TextView
    private lateinit var textTips: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bbq_calculator)
        
        initializeViews()
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        findViewById<Button>(R.id.buttonCalculate).setOnClickListener {
            calculateBbqRequirements()
        }
    }
    
    private fun initializeViews() {
        editNumberOfGuests = findViewById(R.id.editNumberOfGuests)
        radioGroupMeatType = findViewById(R.id.radioGroupMeatType)
        editTemperature = findViewById(R.id.editTemperature)
        layoutResults = findViewById(R.id.layoutResults)
        textTotalMeat = findViewById(R.id.textTotalMeat)
        textCookingTime = findViewById(R.id.textCookingTime)
        textCharcoal = findViewById(R.id.textCharcoal)
        textWoodChips = findViewById(R.id.textWoodChips)
        textTips = findViewById(R.id.textTips)
    }
    
    private fun calculateBbqRequirements() {
        val guestsStr = editNumberOfGuests.text.toString()
        val tempStr = editTemperature.text.toString()
        
        if (guestsStr.isEmpty() || tempStr.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }
        
        val numberOfGuests = guestsStr.toIntOrNull() ?: 0
        val temperature = tempStr.toIntOrNull() ?: 0
        
        if (numberOfGuests <= 0 || temperature <= 0) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
            return
        }
        
        // Determine meat type and portion
        val (meatType, portionPerPerson, baseTimePerLb) = when (radioGroupMeatType.checkedRadioButtonId) {
            R.id.radioBeef -> Triple("Beef", 0.5, 60)
            R.id.radioPork -> Triple("Pork", 0.4, 90)
            R.id.radioChicken -> Triple("Chicken", 0.35, 45)
            R.id.radioRibs -> Triple("Ribs", 0.6, 75)
            else -> Triple("Beef", 0.5, 60)
        }
        
        // Calculate total meat needed
        val totalMeat = numberOfGuests * portionPerPerson
        
        // Calculate cooking time based on temperature
        val tempFactor = when {
            temperature < 225 -> 1.3
            temperature in 225..275 -> 1.0
            temperature in 276..325 -> 0.8
            else -> 0.6
        }
        
        val cookingTimeMinutes = (totalMeat * baseTimePerLb * tempFactor).roundToInt()
        val cookingHours = cookingTimeMinutes / 60
        val cookingMinutes = cookingTimeMinutes % 60
        
        // Calculate charcoal needed (approx 1 lb per hour)
        val charcoalNeeded = ((cookingTimeMinutes / 60.0) * 1.5).roundToInt()
        
        // Calculate wood chips (approx 2 cups per hour)
        val woodChipsNeeded = ((cookingTimeMinutes / 60.0) * 2).roundToInt()
        
        // Display results
        textTotalMeat.text = "🍖 Total $meatType needed: ${String.format("%.1f", totalMeat)} lbs"
        textCookingTime.text = "⏱️ Estimated cooking time: ${cookingHours}h ${cookingMinutes}m"
        textCharcoal.text = "🔥 Charcoal needed: ~$charcoalNeeded lbs"
        textWoodChips.text = "🌳 Wood chips needed: ~$woodChipsNeeded cups"
        
        // Add tips based on temperature
        val tips = when {
            temperature < 225 -> "💡 Low & slow! Perfect for tender, smoky flavor. Keep water pan full."
            temperature in 225..275 -> "💡 Ideal temperature range! Maintain steady heat for best results."
            temperature in 276..325 -> "💡 Medium-high heat. Watch carefully to avoid drying out."
            else -> "💡 High heat! Great for searing. Reduce time to prevent burning."
        }
        textTips.text = tips
        
        layoutResults.visibility = View.VISIBLE
    }
}

