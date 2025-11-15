package com.roostironbbqpit.arroobbq.data

import com.roostironbbqpit.arroobbq.models.Recipe
import com.roostironbbqpit.arroobbq.models.RecipeChapter

object RecipeDataProvider {
    
    fun getAllChapters(): List<RecipeChapter> {
        return listOf(
            getClassicBbqChapter(),
            getSmokingTechniquesChapter(),
            getRubsAndMarinades(),
            getSidesAndSauces(),
            getAdvancedTechniques()
        )
    }
    
    private fun getClassicBbqChapter(): RecipeChapter {
        return RecipeChapter(
            id = "classic_bbq",
            title = "Classic BBQ Favorites",
            emoji = "🍖",
            description = "Traditional BBQ recipes that every pitmaster should know",
            recipes = listOf(
                Recipe(
                    id = "texas_brisket",
                    title = "Texas-Style Brisket",
                    emoji = "🥩",
                    description = "The king of BBQ - perfectly smoked beef brisket with a beautiful bark",
                    difficulty = "Advanced",
                    cookingTime = "12-14 hours",
                    servings = "10-12 people",
                    ingredients = listOf(
                        "1 whole packer brisket (12-15 lbs)",
                        "1/4 cup coarse black pepper",
                        "1/4 cup kosher salt",
                        "2 tbsp garlic powder",
                        "2 tbsp paprika",
                        "Oak or hickory wood chunks"
                    ),
                    instructions = listOf(
                        "Trim excess fat from brisket, leaving 1/4 inch fat cap",
                        "Mix all dry ingredients to create rub",
                        "Apply rub generously to all sides of brisket",
                        "Let brisket rest at room temperature for 1 hour",
                        "Preheat smoker to 225°F with wood chunks",
                        "Place brisket fat-side up in smoker",
                        "Smoke for 6 hours, spritzing with apple juice every hour after hour 3",
                        "When internal temp reaches 165°F, wrap in butcher paper",
                        "Continue smoking until internal temp reaches 203°F",
                        "Rest wrapped brisket for 2 hours before slicing",
                        "Slice against the grain and serve"
                    )
                ),
                Recipe(
                    id = "pulled_pork",
                    title = "Carolina Pulled Pork",
                    emoji = "🐷",
                    description = "Tender, smoky pulled pork with vinegar-based sauce",
                    difficulty = "Intermediate",
                    cookingTime = "10-12 hours",
                    servings = "12-15 people",
                    ingredients = listOf(
                        "1 pork shoulder (8-10 lbs)",
                        "1/4 cup brown sugar",
                        "2 tbsp paprika",
                        "2 tbsp black pepper",
                        "2 tbsp salt",
                        "1 tbsp cayenne pepper",
                        "Apple cider vinegar for spritzing"
                    ),
                    instructions = listOf(
                        "Score the fat cap in a crosshatch pattern",
                        "Combine all dry ingredients for rub",
                        "Massage rub into all surfaces of pork shoulder",
                        "Refrigerate overnight for best flavor",
                        "Preheat smoker to 225°F",
                        "Smoke pork shoulder for 8-10 hours",
                        "Spritz with apple cider vinegar every 2 hours",
                        "When internal temp reaches 195°F, remove from smoker",
                        "Let rest for 30 minutes wrapped in foil",
                        "Pull pork apart using forks or hands",
                        "Mix with your favorite BBQ sauce and serve"
                    )
                ),
                Recipe(
                    id = "baby_back_ribs",
                    title = "Competition-Style Baby Back Ribs",
                    emoji = "🍖",
                    description = "Fall-off-the-bone tender ribs with a caramelized glaze",
                    difficulty = "Intermediate",
                    cookingTime = "5-6 hours",
                    servings = "4-6 people",
                    ingredients = listOf(
                        "2 racks baby back ribs",
                        "1/4 cup brown sugar",
                        "2 tbsp paprika",
                        "1 tbsp garlic powder",
                        "1 tbsp onion powder",
                        "1 tsp cayenne",
                        "BBQ sauce for glazing",
                        "Honey and butter for finishing"
                    ),
                    instructions = listOf(
                        "Remove membrane from back of ribs",
                        "Mix dry rub ingredients",
                        "Apply rub generously to both sides",
                        "Let ribs rest for 30 minutes",
                        "Preheat smoker to 225°F",
                        "Smoke ribs meat-side up for 3 hours",
                        "Wrap ribs in foil with butter and honey",
                        "Continue cooking for 2 hours",
                        "Unwrap and brush with BBQ sauce",
                        "Smoke for final 30 minutes to set glaze",
                        "Let rest 10 minutes before cutting"
                    )
                )
            )
        )
    }
    
    private fun getSmokingTechniquesChapter(): RecipeChapter {
        return RecipeChapter(
            id = "smoking_techniques",
            title = "Smoking Techniques",
            emoji = "💨",
            description = "Master the art of smoking different meats",
            recipes = listOf(
                Recipe(
                    id = "smoked_chicken",
                    title = "Whole Smoked Chicken",
                    emoji = "🍗",
                    description = "Juicy smoked chicken with crispy skin",
                    difficulty = "Beginner",
                    cookingTime = "3-4 hours",
                    servings = "4-6 people",
                    ingredients = listOf(
                        "1 whole chicken (4-5 lbs)",
                        "2 tbsp olive oil",
                        "2 tbsp poultry seasoning",
                        "1 tbsp garlic powder",
                        "1 tbsp paprika",
                        "Salt and pepper to taste",
                        "Apple or cherry wood chips"
                    ),
                    instructions = listOf(
                        "Pat chicken dry with paper towels",
                        "Rub olive oil all over chicken",
                        "Mix all dry seasonings",
                        "Season chicken inside and out",
                        "Preheat smoker to 275°F",
                        "Place chicken breast-side up",
                        "Smoke for 3-4 hours until internal temp reaches 165°F",
                        "Let rest 15 minutes before carving"
                    )
                ),
                Recipe(
                    id = "smoked_turkey",
                    title = "Holiday Smoked Turkey",
                    emoji = "🦃",
                    description = "Perfect for Thanksgiving with amazing smoky flavor",
                    difficulty = "Intermediate",
                    cookingTime = "6-8 hours",
                    servings = "10-12 people",
                    ingredients = listOf(
                        "1 whole turkey (12-14 lbs)",
                        "1/2 cup butter, melted",
                        "1/4 cup herbs (thyme, rosemary, sage)",
                        "2 tbsp garlic powder",
                        "2 tbsp onion powder",
                        "Salt and pepper",
                        "Hickory wood chunks"
                    ),
                    instructions = listOf(
                        "Thaw turkey completely if frozen",
                        "Remove giblets and pat dry",
                        "Mix butter with herbs and seasonings",
                        "Rub mixture under and over skin",
                        "Preheat smoker to 225°F",
                        "Smoke turkey breast-side up",
                        "Baste every 2 hours with butter mixture",
                        "Cook until internal temp reaches 165°F in breast",
                        "Let rest 30 minutes before carving"
                    )
                )
            )
        )
    }
    
    private fun getRubsAndMarinades(): RecipeChapter {
        return RecipeChapter(
            id = "rubs_marinades",
            title = "Rubs & Marinades",
            emoji = "🧂",
            description = "Essential flavor foundations for great BBQ",
            recipes = listOf(
                Recipe(
                    id = "all_purpose_rub",
                    title = "All-Purpose BBQ Rub",
                    emoji = "✨",
                    description = "Versatile rub that works on any meat",
                    difficulty = "Beginner",
                    cookingTime = "5 minutes",
                    servings = "Makes 2 cups",
                    ingredients = listOf(
                        "1/2 cup brown sugar",
                        "1/4 cup paprika",
                        "1/4 cup black pepper",
                        "1/4 cup salt",
                        "2 tbsp garlic powder",
                        "2 tbsp onion powder",
                        "1 tbsp cayenne pepper",
                        "1 tbsp cumin"
                    ),
                    instructions = listOf(
                        "Mix all ingredients in a bowl",
                        "Store in airtight container",
                        "Use within 6 months for best flavor",
                        "Apply generously to meat before smoking"
                    )
                ),
                Recipe(
                    id = "texas_beef_rub",
                    title = "Texas Beef Rub",
                    emoji = "🌶️",
                    description = "Simple but perfect for brisket and beef ribs",
                    difficulty = "Beginner",
                    cookingTime = "5 minutes",
                    servings = "Makes 1 cup",
                    ingredients = listOf(
                        "1/2 cup coarse black pepper",
                        "1/2 cup kosher salt",
                        "2 tbsp garlic powder",
                        "1 tbsp paprika"
                    ),
                    instructions = listOf(
                        "Combine all ingredients",
                        "Mix thoroughly",
                        "Apply liberally to beef",
                        "Let meat rest 30 minutes before smoking"
                    )
                ),
                Recipe(
                    id = "citrus_marinade",
                    title = "Citrus Herb Marinade",
                    emoji = "🍋",
                    description = "Perfect for chicken and pork",
                    difficulty = "Beginner",
                    cookingTime = "10 minutes",
                    servings = "Enough for 4 lbs meat",
                    ingredients = listOf(
                        "1/2 cup olive oil",
                        "1/4 cup lemon juice",
                        "1/4 cup orange juice",
                        "4 cloves garlic, minced",
                        "2 tbsp fresh herbs (rosemary, thyme)",
                        "1 tbsp honey",
                        "Salt and pepper"
                    ),
                    instructions = listOf(
                        "Whisk all ingredients together",
                        "Place meat in zip-lock bag",
                        "Pour marinade over meat",
                        "Refrigerate 4-24 hours",
                        "Remove meat and pat dry before smoking"
                    )
                )
            )
        )
    }
    
    private fun getSidesAndSauces(): RecipeChapter {
        return RecipeChapter(
            id = "sides_sauces",
            title = "Sides & Sauces",
            emoji = "🥗",
            description = "Complete your BBQ feast",
            recipes = listOf(
                Recipe(
                    id = "kansas_city_sauce",
                    title = "Kansas City BBQ Sauce",
                    emoji = "🍯",
                    description = "Sweet and tangy tomato-based sauce",
                    difficulty = "Beginner",
                    cookingTime = "30 minutes",
                    servings = "Makes 3 cups",
                    ingredients = listOf(
                        "2 cups ketchup",
                        "1/2 cup brown sugar",
                        "1/4 cup apple cider vinegar",
                        "1/4 cup molasses",
                        "2 tbsp Worcestershire sauce",
                        "1 tbsp smoked paprika",
                        "1 tsp garlic powder",
                        "1 tsp onion powder",
                        "Salt and pepper"
                    ),
                    instructions = listOf(
                        "Combine all ingredients in saucepan",
                        "Bring to simmer over medium heat",
                        "Reduce heat and simmer 20 minutes",
                        "Stir occasionally",
                        "Cool and store in refrigerator",
                        "Keeps for 2 weeks"
                    )
                ),
                Recipe(
                    id = "coleslaw",
                    title = "Classic BBQ Coleslaw",
                    emoji = "🥬",
                    description = "Creamy and tangy side dish",
                    difficulty = "Beginner",
                    cookingTime = "15 minutes",
                    servings = "8-10 people",
                    ingredients = listOf(
                        "1 head cabbage, shredded",
                        "2 carrots, grated",
                        "1 cup mayonnaise",
                        "2 tbsp apple cider vinegar",
                        "1 tbsp sugar",
                        "1 tsp celery seed",
                        "Salt and pepper"
                    ),
                    instructions = listOf(
                        "Shred cabbage and grate carrots",
                        "Mix mayo, vinegar, sugar, and celery seed",
                        "Toss vegetables with dressing",
                        "Season with salt and pepper",
                        "Refrigerate 1 hour before serving"
                    )
                ),
                Recipe(
                    id = "baked_beans",
                    title = "Smoky Baked Beans",
                    emoji = "🫘",
                    description = "Sweet and savory BBQ beans",
                    difficulty = "Beginner",
                    cookingTime = "2 hours",
                    servings = "10-12 people",
                    ingredients = listOf(
                        "4 cans pork and beans",
                        "1/2 lb bacon, chopped",
                        "1 onion, diced",
                        "1/2 cup BBQ sauce",
                        "1/4 cup brown sugar",
                        "2 tbsp mustard",
                        "1 tbsp Worcestershire sauce"
                    ),
                    instructions = listOf(
                        "Cook bacon until crispy",
                        "Sauté onion in bacon fat",
                        "Mix all ingredients in baking dish",
                        "Bake at 350°F for 1.5 hours",
                        "Stir occasionally",
                        "Serve hot"
                    )
                )
            )
        )
    }
    
    private fun getAdvancedTechniques(): RecipeChapter {
        return RecipeChapter(
            id = "advanced_techniques",
            title = "Advanced Techniques",
            emoji = "🏆",
            description = "Take your BBQ to competition level",
            recipes = listOf(
                Recipe(
                    id = "beef_ribs",
                    title = "Beef Short Ribs",
                    emoji = "🦴",
                    description = "Massive, meaty ribs with incredible flavor",
                    difficulty = "Advanced",
                    cookingTime = "8-10 hours",
                    servings = "6-8 people",
                    ingredients = listOf(
                        "1 rack beef short ribs (4-5 lbs)",
                        "1/4 cup coarse black pepper",
                        "1/4 cup kosher salt",
                        "2 tbsp garlic powder",
                        "Oak wood chunks"
                    ),
                    instructions = listOf(
                        "Trim excess fat and silver skin",
                        "Apply rub generously",
                        "Let rest 1 hour at room temp",
                        "Preheat smoker to 275°F",
                        "Smoke for 6 hours",
                        "Wrap in butcher paper",
                        "Continue until internal temp 203°F",
                        "Rest 30 minutes before serving"
                    )
                ),
                Recipe(
                    id = "burnt_ends",
                    title = "Brisket Burnt Ends",
                    emoji = "🔥",
                    description = "Candy of BBQ - cubed and caramelized brisket point",
                    difficulty = "Advanced",
                    cookingTime = "14-16 hours",
                    servings = "8-10 people",
                    ingredients = listOf(
                        "1 brisket point (5-6 lbs)",
                        "BBQ rub",
                        "1/2 cup BBQ sauce",
                        "1/4 cup butter",
                        "1/4 cup brown sugar",
                        "Hickory wood"
                    ),
                    instructions = listOf(
                        "Smoke brisket point to 195°F",
                        "Cut into 1-inch cubes",
                        "Toss with butter, sauce, and brown sugar",
                        "Return to smoker in aluminum pan",
                        "Smoke 2 more hours at 275°F",
                        "Stir every 30 minutes",
                        "Serve when caramelized and tender"
                    )
                )
            )
        )
    }
}

