package com.roostironbbqpit.arroobbq.models

data class RecipeChapter(
    val id: String,
    val title: String,
    val emoji: String,
    val description: String,
    val recipes: List<Recipe>
)

data class Recipe(
    val id: String,
    val title: String,
    val emoji: String,
    val description: String,
    val difficulty: String,
    val cookingTime: String,
    val servings: String,
    val ingredients: List<String>,
    val instructions: List<String>
)

