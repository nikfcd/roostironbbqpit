package com.roostironbbqpit.arroobbq.activities

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.data.RecipeDataProvider

class RecipeDetailActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe_detail)
        
        val recipeId = intent.getStringExtra("RECIPE_ID") ?: return
        
        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
        
        loadRecipeDetails(recipeId)
    }
    
    private fun loadRecipeDetails(recipeId: String) {
        val recipe = RecipeDataProvider.getAllChapters()
            .flatMap { it.recipes }
            .find { it.id == recipeId } ?: return
        
        findViewById<TextView>(R.id.textRecipeTitle).text = "${recipe.emoji} ${recipe.title}"
        findViewById<TextView>(R.id.textRecipeDescription).text = recipe.description
        findViewById<TextView>(R.id.textRecipeInfo).text = 
            "⏱️ ${recipe.cookingTime}  •  👥 ${recipe.servings}  •  📊 ${recipe.difficulty}"
        
        // Add ingredients
        val ingredientsLayout = findViewById<LinearLayout>(R.id.layoutIngredients)
        recipe.ingredients.forEach { ingredient ->
            val textView = TextView(this).apply {
                text = "• $ingredient"
                textSize = 16f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 12
                }
            }
            ingredientsLayout.addView(textView)
        }
        
        // Add instructions
        val instructionsLayout = findViewById<LinearLayout>(R.id.layoutInstructions)
        recipe.instructions.forEachIndexed { index, instruction ->
            val textView = TextView(this).apply {
                text = "${index + 1}. $instruction"
                textSize = 16f
                setTextColor(getColor(R.color.hickory_brown))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 16
                }
            }
            instructionsLayout.addView(textView)
        }
    }
}

