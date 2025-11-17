package com.roostironbbqpit.arroobbq.activities

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.api.BbqApiService
import com.roostironbbqpit.arroobbq.data.RecipeDataProvider

class CookbookActivity : AppCompatActivity() {
    
    private lateinit var layoutChapters: LinearLayout
    private var apiDataLoaded = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cookbook)
        
        layoutChapters = findViewById(R.id.layoutChapters)
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        loadChapters()
        loadApiData()
    }
    
    private fun loadChapters() {
        val chapters = RecipeDataProvider.getAllChapters()
        
        chapters.forEach { chapter ->
            // Chapter card
            val chapterCard = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = ContextCompat.getDrawable(this@CookbookActivity, R.drawable.card_background)
                setPadding(48, 48, 48, 48)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 32
                }
            }
            
            // Chapter title
            val titleText = TextView(this).apply {
                text = "${chapter.emoji} ${chapter.title}"
                textSize = 24f
                setTextColor(getColor(R.color.ember_red))
                setTypeface(null, android.graphics.Typeface.BOLD)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 16
                }
            }
            chapterCard.addView(titleText)
            
            // Chapter description
            val descText = TextView(this).apply {
                text = chapter.description
                textSize = 16f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 32
                }
            }
            chapterCard.addView(descText)
            
            // Recipes in chapter
            chapter.recipes.forEach { recipe ->
                val recipeButton = Button(this).apply {
                    text = "${recipe.emoji} ${recipe.title}"
                    textSize = 16f
                    setTextColor(getColor(R.color.text_primary))
                    background = ContextCompat.getDrawable(this@CookbookActivity, R.drawable.button_primary)
                    gravity = Gravity.START or Gravity.CENTER_VERTICAL
                    setPadding(32, 32, 32, 32)
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        bottomMargin = 16
                    }
                    setOnClickListener {
                        val intent = Intent(this@CookbookActivity, RecipeDetailActivity::class.java)
                        intent.putExtra("RECIPE_ID", recipe.id)
                        startActivity(intent)
                    }
                }
                chapterCard.addView(recipeButton)
            }
            
            layoutChapters.addView(chapterCard)
        }
    }
    
    private fun loadApiData() {
        // Create API section card
        val apiCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = ContextCompat.getDrawable(this@CookbookActivity, R.drawable.card_background)
            setPadding(48, 48, 48, 48)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 32
            }
        }
        
        // API Title with status indicator
        val titleLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 16
            }
        }
        
        val titleText = TextView(this).apply {
            text = "Live API Data"
            textSize = 24f
            setTextColor(getColor(R.color.ember_red))
            setTypeface(null, android.graphics.Typeface.BOLD)
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        }
        titleLayout.addView(titleText)
        
        // Status indicator
        val statusIndicator = TextView(this).apply {
            text = "Loading..."
            textSize = 14f
            setTextColor(getColor(R.color.hickory_brown))
            setTypeface(null, android.graphics.Typeface.BOLD)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }
        titleLayout.addView(statusIndicator)
        apiCard.addView(titleLayout)
        
        // Loading progress
        val progressBar = ProgressBar(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 16
            }
        }
        apiCard.addView(progressBar)
        
        // API Content container
        val apiContentLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            visibility = View.GONE
        }
        apiCard.addView(apiContentLayout)
        
        layoutChapters.addView(apiCard)
        
        // Fetch API data
        BbqApiService.fetchApiDataAsync { result ->
            progressBar.visibility = View.GONE
            
            if (result.isLive && result.data != null) {
                statusIndicator.text = "LIVE"
                statusIndicator.setTextColor(getColor(R.color.ember_red))
                apiContentLayout.visibility = View.VISIBLE
                displayApiData(result.data, apiContentLayout)
                apiDataLoaded = true
            } else {
                statusIndicator.text = "MOCK / OFFLINE"
                statusIndicator.setTextColor(getColor(R.color.hickory_brown))
                val errorText = TextView(this).apply {
                    text = "Unable to load live data. ${result.error ?: "No internet connection"}"
                    textSize = 14f
                    setTextColor(getColor(R.color.hickory_brown))
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        topMargin = 16
                    }
                }
                apiContentLayout.addView(errorText)
                apiContentLayout.visibility = View.VISIBLE
            }
        }
    }
    
    private fun displayApiData(data: com.roostironbbqpit.arroobbq.models.ApiResponse, container: LinearLayout) {
        // Display Meats
        data.meats?.let { meats ->
            if (meats.isNotEmpty()) {
                val sectionTitle = TextView(this).apply {
                    text = "Meats"
                    textSize = 20f
                    setTextColor(getColor(R.color.ember_red))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        topMargin = 16
                        bottomMargin = 12
                    }
                }
                container.addView(sectionTitle)
                
                meats.forEach { meat ->
                    val meatCard = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        background = ContextCompat.getDrawable(this@CookbookActivity, R.drawable.card_background)
                        setPadding(24, 24, 24, 24)
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        ).apply {
                            bottomMargin = 12
                        }
                    }
                    
                    val nameText = TextView(this).apply {
                        text = meat.name
                        textSize = 18f
                        setTextColor(getColor(R.color.ember_red))
                        setTypeface(null, android.graphics.Typeface.BOLD)
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        ).apply {
                            bottomMargin = 8
                        }
                    }
                    meatCard.addView(nameText)
                    
                    val detailsText = TextView(this).apply {
                        text = "Recommended Temp: ${meat.recommendedTempC}°C\n" +
                                "Cook Time: ${meat.cookTimeHoursLow}-${meat.cookTimeHoursHigh} hours\n" +
                                "Internal Temp: ${meat.donenessInternalTempC}°C"
                        textSize = 14f
                        setTextColor(getColor(R.color.hickory_brown))
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        )
                    }
                    meatCard.addView(detailsText)
                    container.addView(meatCard)
                }
            }
        }
        
        // Display Rubs
        data.rubs?.let { rubs ->
            if (rubs.isNotEmpty()) {
                val sectionTitle = TextView(this).apply {
                    text = "Rubs"
                    textSize = 20f
                    setTextColor(getColor(R.color.ember_red))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        topMargin = 16
                        bottomMargin = 12
                    }
                }
                container.addView(sectionTitle)
                
                rubs.forEach { rub ->
                    val rubCard = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        background = ContextCompat.getDrawable(this@CookbookActivity, R.drawable.card_background)
                        setPadding(24, 24, 24, 24)
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        ).apply {
                            bottomMargin = 12
                        }
                    }
                    
                    val nameText = TextView(this).apply {
                        text = rub.name
                        textSize = 18f
                        setTextColor(getColor(R.color.ember_red))
                        setTypeface(null, android.graphics.Typeface.BOLD)
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        ).apply {
                            bottomMargin = 8
                        }
                    }
                    rubCard.addView(nameText)
                    
                    val ingredientsText = TextView(this).apply {
                        text = "Ingredients: ${rub.ingredients.joinToString(", ")}"
                        textSize = 14f
                        setTextColor(getColor(R.color.hickory_brown))
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        )
                    }
                    rubCard.addView(ingredientsText)
                    container.addView(rubCard)
                }
            }
        }
        
        // Display Sauces
        data.sauces?.let { sauces ->
            if (sauces.isNotEmpty()) {
                val sectionTitle = TextView(this).apply {
                    text = "Sauces"
                    textSize = 20f
                    setTextColor(getColor(R.color.ember_red))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        topMargin = 16
                        bottomMargin = 12
                    }
                }
                container.addView(sectionTitle)
                
                sauces.forEach { sauce ->
                    val sauceCard = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        background = ContextCompat.getDrawable(this@CookbookActivity, R.drawable.card_background)
                        setPadding(24, 24, 24, 24)
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        ).apply {
                            bottomMargin = 12
                        }
                    }
                    
                    val nameText = TextView(this).apply {
                        text = sauce.name
                        textSize = 18f
                        setTextColor(getColor(R.color.ember_red))
                        setTypeface(null, android.graphics.Typeface.BOLD)
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        ).apply {
                            bottomMargin = 8
                        }
                    }
                    sauceCard.addView(nameText)
                    
                    val detailsText = TextView(this).apply {
                        text = "Style: ${sauce.style}\nBase: ${sauce.base}\nSugar Level: ${sauce.sugarLevel}"
                        textSize = 14f
                        setTextColor(getColor(R.color.hickory_brown))
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        )
                    }
                    sauceCard.addView(detailsText)
                    container.addView(sauceCard)
                }
            }
        }
        
        // Display Grill Modes
        data.grillModes?.let { modes ->
            if (modes.isNotEmpty()) {
                val sectionTitle = TextView(this).apply {
                    text = "Grill Modes"
                    textSize = 20f
                    setTextColor(getColor(R.color.ember_red))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        topMargin = 16
                        bottomMargin = 12
                    }
                }
                container.addView(sectionTitle)
                
                modes.forEach { mode ->
                    val modeCard = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        background = ContextCompat.getDrawable(this@CookbookActivity, R.drawable.card_background)
                        setPadding(24, 24, 24, 24)
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        ).apply {
                            bottomMargin = 12
                        }
                    }
                    
                    val nameText = TextView(this).apply {
                        text = mode.name
                        textSize = 18f
                        setTextColor(getColor(R.color.ember_red))
                        setTypeface(null, android.graphics.Typeface.BOLD)
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        ).apply {
                            bottomMargin = 8
                        }
                    }
                    modeCard.addView(nameText)
                    
                    val detailsText = TextView(this).apply {
                        val tempRange = if (mode.temperatureRangeC.size >= 2) {
                            "${mode.temperatureRangeC[0]}-${mode.temperatureRangeC[1]}°C"
                        } else if (mode.temperatureRangeC.isNotEmpty()) {
                            "${mode.temperatureRangeC[0]}°C"
                        } else {
                            "N/A"
                        }
                        text = "${mode.description}\nTemperature Range: $tempRange"
                        textSize = 14f
                        setTextColor(getColor(R.color.hickory_brown))
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        )
                    }
                    modeCard.addView(detailsText)
                    container.addView(modeCard)
                }
            }
        }
    }
}

