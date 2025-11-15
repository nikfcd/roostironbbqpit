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
import com.roostironbbqpit.arroobbq.data.RecipeDataProvider

class CookbookActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cookbook)
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        loadChapters()
    }
    
    private fun loadChapters() {
        val layoutChapters = findViewById<LinearLayout>(R.id.layoutChapters)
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
}

