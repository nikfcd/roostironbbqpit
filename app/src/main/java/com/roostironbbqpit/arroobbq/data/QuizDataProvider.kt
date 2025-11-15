package com.roostironbbqpit.arroobbq.data

import com.roostironbbqpit.arroobbq.models.Quiz
import com.roostironbbqpit.arroobbq.models.QuizQuestion

object QuizDataProvider {
    
    fun getAllQuizzes(): List<Quiz> {
        return listOf(
            getBbqBasicsQuiz(),
            getSmokingTechniquesQuiz(),
            getMeatTemperaturesQuiz(),
            getWoodAndFuelQuiz(),
            getBbqHistoryQuiz(),
            getAdvancedTechniquesQuiz()
        )
    }
    
    private fun getBbqBasicsQuiz(): Quiz {
        return Quiz(
            id = "bbq_basics",
            title = "BBQ Basics",
            emoji = "🔥",
            description = "Test your fundamental BBQ knowledge",
            questions = listOf(
                QuizQuestion(
                    question = "What is the ideal temperature range for low and slow BBQ?",
                    options = listOf("150-175°F", "200-250°F", "275-325°F", "350-400°F"),
                    correctAnswerIndex = 1,
                    explanation = "Low and slow BBQ is typically done between 200-250°F, allowing connective tissues to break down slowly."
                ),
                QuizQuestion(
                    question = "What does 'the stall' refer to in BBQ?",
                    options = listOf(
                        "When the smoker runs out of fuel",
                        "When meat temperature plateaus during cooking",
                        "When you run out of wood chips",
                        "When the meat is overcooked"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The stall is when evaporative cooling causes the meat's internal temperature to plateau, usually around 150-170°F."
                ),
                QuizQuestion(
                    question = "What is a 'bark' in BBQ terminology?",
                    options = listOf(
                        "The sound of wood crackling",
                        "The dark, flavorful crust on smoked meat",
                        "A type of wood chip",
                        "The outer layer of a tree"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Bark is the dark, caramelized crust that forms on the outside of smoked meat, created by the Maillard reaction."
                ),
                QuizQuestion(
                    question = "Why do you rest meat after cooking?",
                    options = listOf(
                        "To let it cool down",
                        "To allow juices to redistribute",
                        "To save time",
                        "To make it easier to cut"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Resting allows the juices to redistribute throughout the meat, resulting in a more tender and juicy final product."
                ),
                QuizQuestion(
                    question = "What is the 3-2-1 method used for?",
                    options = listOf("Brisket", "Ribs", "Pulled pork", "Chicken"),
                    correctAnswerIndex = 1,
                    explanation = "The 3-2-1 method is for ribs: 3 hours unwrapped, 2 hours wrapped, 1 hour unwrapped with sauce."
                ),
                QuizQuestion(
                    question = "What does 'mopping' mean in BBQ?",
                    options = listOf(
                        "Cleaning the grill",
                        "Applying liquid to meat during cooking",
                        "Removing excess fat",
                        "Stirring the coals"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Mopping is applying a thin liquid (usually vinegar-based) to meat during smoking to add moisture and flavor."
                ),
                QuizQuestion(
                    question = "What is the purpose of a water pan in a smoker?",
                    options = listOf(
                        "To put out fires",
                        "To regulate temperature and add moisture",
                        "To collect drippings",
                        "To cool the meat"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "A water pan helps stabilize temperature and adds moisture to the cooking environment, preventing meat from drying out."
                ),
                QuizQuestion(
                    question = "What cut of meat is used for pulled pork?",
                    options = listOf("Pork loin", "Pork chops", "Pork shoulder", "Pork tenderloin"),
                    correctAnswerIndex = 2,
                    explanation = "Pork shoulder (also called pork butt or Boston butt) is ideal for pulled pork due to its fat content and connective tissue."
                ),
                QuizQuestion(
                    question = "What does 'rendering' mean?",
                    options = listOf(
                        "Cutting meat",
                        "Melting fat slowly",
                        "Adding sauce",
                        "Smoking meat"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Rendering is the process of slowly melting fat, which bastes the meat from within and adds flavor."
                ),
                QuizQuestion(
                    question = "What is the 'Texas crutch'?",
                    options = listOf(
                        "A BBQ tool",
                        "Wrapping meat in foil during cooking",
                        "A type of rub",
                        "A smoking technique"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The Texas crutch is wrapping meat in foil to push through the stall and speed up cooking time."
                )
            )
        )
    }
    
    private fun getSmokingTechniquesQuiz(): Quiz {
        return Quiz(
            id = "smoking_techniques",
            title = "Smoking Techniques",
            emoji = "💨",
            description = "Master the art of smoking",
            questions = listOf(
                QuizQuestion(
                    question = "What color smoke is ideal for BBQ?",
                    options = listOf("White", "Thin blue", "Black", "Gray"),
                    correctAnswerIndex = 1,
                    explanation = "Thin blue smoke is ideal - it indicates clean burning wood and imparts the best flavor without bitterness."
                ),
                QuizQuestion(
                    question = "Which wood is NOT recommended for smoking?",
                    options = listOf("Hickory", "Pine", "Oak", "Cherry"),
                    correctAnswerIndex = 1,
                    explanation = "Pine and other softwoods contain too much resin and create bitter, sooty smoke. Always use hardwoods."
                ),
                QuizQuestion(
                    question = "What is 'cold smoking'?",
                    options = listOf(
                        "Smoking in winter",
                        "Smoking at temperatures below 90°F",
                        "Refrigerating smoked meat",
                        "Using ice in the smoker"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Cold smoking is done at temperatures below 90°F, adding smoke flavor without cooking the meat."
                ),
                QuizQuestion(
                    question = "How often should you add wood to maintain smoke?",
                    options = listOf(
                        "Every 15 minutes",
                        "Every 30-45 minutes",
                        "Every 2 hours",
                        "Only at the start"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Adding wood every 30-45 minutes maintains consistent smoke without over-smoking the meat."
                ),
                QuizQuestion(
                    question = "What is the benefit of using a chimney starter?",
                    options = listOf(
                        "Adds smoke flavor",
                        "Lights charcoal without lighter fluid",
                        "Controls temperature",
                        "Cleans the grill"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "A chimney starter lights charcoal evenly without lighter fluid, which can leave chemical flavors."
                ),
                QuizQuestion(
                    question = "What is 'reverse searing'?",
                    options = listOf(
                        "Searing before smoking",
                        "Smoking low then searing hot",
                        "Searing on both sides",
                        "Using reverse heat"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Reverse searing involves smoking at low temperature first, then finishing with a high-heat sear."
                ),
                QuizQuestion(
                    question = "Why soak wood chips before using?",
                    options = listOf(
                        "To make them burn faster",
                        "To create more smoke and slower burn",
                        "To clean them",
                        "To add moisture to meat"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Soaking wood chips (for 30 minutes) makes them smolder and smoke longer rather than burning quickly."
                ),
                QuizQuestion(
                    question = "What is a 'smoke ring'?",
                    options = listOf(
                        "A ring of smoke around the smoker",
                        "A pink ring just under the meat's surface",
                        "A circular grill grate",
                        "A type of wood arrangement"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "A smoke ring is the pink layer under the bark, caused by a chemical reaction between smoke and myoglobin."
                ),
                QuizQuestion(
                    question = "What does 'hot and fast' BBQ mean?",
                    options = listOf(
                        "Cooking at 150-200°F",
                        "Cooking at 275-350°F",
                        "Using a gas grill",
                        "Microwaving"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Hot and fast BBQ cooks at higher temperatures (275-350°F) for shorter times, still producing great results."
                ),
                QuizQuestion(
                    question = "What is the 'minion method'?",
                    options = listOf(
                        "A cutting technique",
                        "A charcoal arrangement for long burns",
                        "A type of marinade",
                        "A serving style"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The minion method involves placing lit coals on top of unlit ones, creating a slow, controlled burn for hours."
                ),
                QuizQuestion(
                    question = "Why is airflow important in smoking?",
                    options = listOf(
                        "It doesn't matter",
                        "Controls temperature and smoke quality",
                        "Only for cooling",
                        "To dry out the meat"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Proper airflow controls combustion rate (temperature) and ensures clean smoke production."
                ),
                QuizQuestion(
                    question = "What is 'bark development'?",
                    options = listOf(
                        "Growing trees for wood",
                        "The process of crust formation on meat",
                        "Removing tree bark",
                        "A type of rub"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Bark development is the gradual formation of the flavorful crust through smoke, rub, and the Maillard reaction."
                )
            )
        )
    }
    
    private fun getMeatTemperaturesQuiz(): Quiz {
        return Quiz(
            id = "meat_temperatures",
            title = "Meat Temperatures",
            emoji = "🌡️",
            description = "Know your target temperatures",
            questions = listOf(
                QuizQuestion(
                    question = "What is the target internal temperature for brisket?",
                    options = listOf("165°F", "185°F", "203°F", "225°F"),
                    correctAnswerIndex = 2,
                    explanation = "Brisket is done around 203°F when the collagen has fully broken down and it's probe-tender."
                ),
                QuizQuestion(
                    question = "What is the safe minimum temperature for chicken?",
                    options = listOf("145°F", "155°F", "165°F", "175°F"),
                    correctAnswerIndex = 2,
                    explanation = "Chicken must reach 165°F internal temperature to be safe from harmful bacteria."
                ),
                QuizQuestion(
                    question = "At what temperature does collagen start breaking down?",
                    options = listOf("140°F", "160°F", "180°F", "200°F"),
                    correctAnswerIndex = 1,
                    explanation = "Collagen begins breaking down into gelatin around 160°F, which is why low and slow cooking works so well."
                ),
                QuizQuestion(
                    question = "What is the ideal temperature for pulled pork?",
                    options = listOf("165°F", "185°F", "203°F", "225°F"),
                    correctAnswerIndex = 2,
                    explanation = "Pulled pork is best at 203°F when it's tender enough to pull apart easily."
                ),
                QuizQuestion(
                    question = "What temperature is medium-rare for beef?",
                    options = listOf("120°F", "135°F", "145°F", "160°F"),
                    correctAnswerIndex = 1,
                    explanation = "Medium-rare beef is 130-135°F, with a warm red center."
                ),
                QuizQuestion(
                    question = "What is the danger zone for food safety?",
                    options = listOf(
                        "32-40°F",
                        "40-140°F",
                        "140-165°F",
                        "165-212°F"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The danger zone is 40-140°F where bacteria multiply rapidly. Keep food out of this range."
                ),
                QuizQuestion(
                    question = "What temperature are ribs done?",
                    options = listOf("165°F", "185°F", "203°F", "225°F"),
                    correctAnswerIndex = 1,
                    explanation = "Ribs are done around 185-203°F when the meat pulls back from the bones and is tender."
                ),
                QuizQuestion(
                    question = "What is the carryover cooking temperature?",
                    options = listOf(
                        "The starting temperature",
                        "Temperature rise after removing from heat",
                        "The smoker temperature",
                        "The resting temperature"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Meat continues cooking after removal from heat, typically rising 5-10°F. Account for this when timing."
                ),
                QuizQuestion(
                    question = "At what temperature does fat render in pork?",
                    options = listOf("130°F", "160°F", "190°F", "220°F"),
                    correctAnswerIndex = 1,
                    explanation = "Pork fat begins rendering around 160°F, which is why low and slow cooking produces juicy results."
                ),
                QuizQuestion(
                    question = "What is the ideal temperature for beef ribs?",
                    options = listOf("165°F", "185°F", "203°F", "225°F"),
                    correctAnswerIndex = 2,
                    explanation = "Beef ribs are best at 203°F when probe-tender and the collagen has fully converted to gelatin."
                )
            )
        )
    }
    
    private fun getWoodAndFuelQuiz(): Quiz {
        return Quiz(
            id = "wood_and_fuel",
            title = "Wood & Fuel",
            emoji = "🪵",
            description = "Choose the right fuel for flavor",
            questions = listOf(
                QuizQuestion(
                    question = "Which wood provides the strongest smoke flavor?",
                    options = listOf("Apple", "Cherry", "Hickory", "Pecan"),
                    correctAnswerIndex = 2,
                    explanation = "Hickory provides the strongest, most traditional BBQ smoke flavor - use sparingly to avoid bitterness."
                ),
                QuizQuestion(
                    question = "Which wood is best for poultry?",
                    options = listOf("Mesquite", "Apple", "Hickory", "Oak"),
                    correctAnswerIndex = 1,
                    explanation = "Apple wood provides a mild, slightly sweet smoke that complements poultry perfectly."
                ),
                QuizQuestion(
                    question = "What is the benefit of using lump charcoal vs briquettes?",
                    options = listOf(
                        "Cheaper",
                        "Burns hotter and cleaner",
                        "Lasts longer",
                        "Easier to light"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Lump charcoal is pure wood, burns hotter and cleaner than briquettes which contain binders and fillers."
                ),
                QuizQuestion(
                    question = "Which wood is traditional for Texas brisket?",
                    options = listOf("Hickory", "Oak", "Mesquite", "Cherry"),
                    correctAnswerIndex = 1,
                    explanation = "Oak is traditional for Texas brisket - it provides steady heat and mild smoke that doesn't overpower the beef."
                ),
                QuizQuestion(
                    question = "What is mesquite wood best known for?",
                    options = listOf(
                        "Mild flavor",
                        "Sweet smoke",
                        "Intense, earthy flavor",
                        "Fruity aroma"
                    ),
                    correctAnswerIndex = 2,
                    explanation = "Mesquite has an intense, earthy flavor - great for beef but can overpower if used too much."
                ),
                QuizQuestion(
                    question = "Which wood provides a sweet, fruity smoke?",
                    options = listOf("Oak", "Cherry", "Hickory", "Mesquite"),
                    correctAnswerIndex = 1,
                    explanation = "Cherry wood provides a sweet, fruity smoke and gives meat a beautiful mahogany color."
                ),
                QuizQuestion(
                    question = "Why avoid green (unseasoned) wood?",
                    options = listOf(
                        "Burns too hot",
                        "Creates bitter, harsh smoke",
                        "Won't light",
                        "Too expensive"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Green wood contains too much moisture and sap, creating bitter, acrid smoke. Use seasoned wood only."
                ),
                QuizQuestion(
                    question = "What is pecan wood similar to?",
                    options = listOf("Apple", "Hickory", "Mesquite", "Pine"),
                    correctAnswerIndex = 1,
                    explanation = "Pecan is similar to hickory but milder and slightly sweeter - great for all meats."
                ),
                QuizQuestion(
                    question = "Which fuel provides the most consistent temperature?",
                    options = listOf("Wood logs", "Charcoal briquettes", "Lump charcoal", "Wood pellets"),
                    correctAnswerIndex = 1,
                    explanation = "Charcoal briquettes burn consistently and evenly due to their uniform size and composition."
                ),
                QuizQuestion(
                    question = "What is the purpose of mixing wood types?",
                    options = listOf(
                        "Save money",
                        "Create complex flavor profiles",
                        "Burn longer",
                        "Easier to light"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Mixing woods (like oak for heat with cherry for flavor) creates more complex, layered smoke flavors."
                ),
                QuizQuestion(
                    question = "Which wood is best for pork?",
                    options = listOf("Pine", "Hickory", "Cedar", "Fir"),
                    correctAnswerIndex = 1,
                    explanation = "Hickory is classic for pork, providing strong smoke flavor that complements the meat's richness."
                )
            )
        )
    }
    
    private fun getBbqHistoryQuiz(): Quiz {
        return Quiz(
            id = "bbq_history",
            title = "BBQ History & Culture",
            emoji = "📚",
            description = "Learn BBQ traditions and origins",
            questions = listOf(
                QuizQuestion(
                    question = "Which state is famous for vinegar-based BBQ sauce?",
                    options = listOf("Texas", "Kansas City", "North Carolina", "Memphis"),
                    correctAnswerIndex = 2,
                    explanation = "North Carolina is famous for vinegar-based sauces, particularly in the eastern part of the state."
                ),
                QuizQuestion(
                    question = "What does 'BBQ' originally stand for?",
                    options = listOf("Barbecue", "Barbacoa", "Bar-B-Que", "Barbeque"),
                    correctAnswerIndex = 1,
                    explanation = "BBQ comes from 'barbacoa,' a Caribbean word for a wooden structure used to smoke meat."
                ),
                QuizQuestion(
                    question = "Which city is known as the 'BBQ Capital of the World'?",
                    options = listOf("Austin", "Kansas City", "Memphis", "Charlotte"),
                    correctAnswerIndex = 1,
                    explanation = "Kansas City claims the title with over 100 BBQ restaurants and its own distinctive style."
                ),
                QuizQuestion(
                    question = "What is Memphis famous for in BBQ?",
                    options = listOf("Brisket", "Pulled pork", "Dry-rubbed ribs", "Burnt ends"),
                    correctAnswerIndex = 2,
                    explanation = "Memphis is famous for dry-rubbed ribs, though they also serve them 'wet' with sauce."
                ),
                QuizQuestion(
                    question = "What is Texas BBQ traditionally known for?",
                    options = listOf("Ribs", "Beef brisket", "Pulled pork", "Chicken"),
                    correctAnswerIndex = 1,
                    explanation = "Texas BBQ is synonymous with beef brisket, reflecting the state's cattle ranching heritage."
                ),
                QuizQuestion(
                    question = "What are 'burnt ends'?",
                    options = listOf(
                        "Overcooked meat",
                        "Cubed, caramelized brisket point",
                        "Charred wood",
                        "Crispy bacon"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Burnt ends are cubed brisket point that's smoked until caramelized - a Kansas City specialty."
                ),
                QuizQuestion(
                    question = "What is Carolina 'whole hog' BBQ?",
                    options = listOf(
                        "Smoking an entire pig",
                        "Using all parts of the pig",
                        "A type of sauce",
                        "A cooking method"
                    ),
                    correctAnswerIndex = 0,
                    explanation = "Whole hog BBQ involves smoking an entire pig, a traditional method in Eastern Carolina."
                ),
                QuizQuestion(
                    question = "What is unique about Alabama white sauce?",
                    options = listOf(
                        "It's spicy",
                        "It's mayonnaise-based",
                        "It's sweet",
                        "It's vinegar-based"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Alabama white sauce is unique - it's mayonnaise-based with vinegar and pepper, traditionally used on chicken."
                ),
                QuizQuestion(
                    question = "What is 'Santa Maria' style BBQ?",
                    options = listOf(
                        "Texas brisket",
                        "California tri-tip",
                        "Carolina pulled pork",
                        "Memphis ribs"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Santa Maria style from California features tri-tip seasoned simply with salt, pepper, and garlic."
                ),
                QuizQuestion(
                    question = "When did competitive BBQ become popular in the US?",
                    options = listOf("1950s", "1970s", "1990s", "2000s"),
                    correctAnswerIndex = 1,
                    explanation = "Competitive BBQ gained popularity in the 1970s, with the first Memphis in May contest in 1978."
                ),
                QuizQuestion(
                    question = "What is Korean BBQ traditionally cooked on?",
                    options = listOf(
                        "Offset smoker",
                        "Tabletop grill",
                        "Pit",
                        "Rotisserie"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Korean BBQ is traditionally cooked on tabletop grills where diners cook their own meat."
                )
            )
        )
    }
    
    private fun getAdvancedTechniquesQuiz(): Quiz {
        return Quiz(
            id = "advanced_techniques",
            title = "Advanced Techniques",
            emoji = "🏆",
            description = "Challenge yourself with expert knowledge",
            questions = listOf(
                QuizQuestion(
                    question = "What is the 'bend test' for ribs?",
                    options = listOf(
                        "Testing rib flexibility",
                        "Checking if ribs bend and crack when lifted",
                        "Bending ribs before cooking",
                        "A competition rule"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The bend test checks doneness - properly cooked ribs should bend and crack slightly when lifted from one end."
                ),
                QuizQuestion(
                    question = "What is 'probe tenderness'?",
                    options = listOf(
                        "Using a meat probe",
                        "When a probe slides in with no resistance",
                        "Checking temperature",
                        "Poking holes in meat"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Probe tenderness is when a thermometer probe slides into meat like butter - the ultimate test for brisket doneness."
                ),
                QuizQuestion(
                    question = "What is the purpose of 'dry brining'?",
                    options = listOf(
                        "Adding flavor only",
                        "Enhancing moisture retention and flavor",
                        "Tenderizing meat",
                        "Creating bark"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Dry brining (salting meat in advance) helps retain moisture and seasons deeply throughout the meat."
                ),
                QuizQuestion(
                    question = "What is 'two-zone cooking'?",
                    options = listOf(
                        "Using two smokers",
                        "Creating hot and cool zones in the grill",
                        "Cooking two meats",
                        "Using two types of wood"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Two-zone cooking creates direct and indirect heat zones, allowing for searing and gentle cooking in one setup."
                ),
                QuizQuestion(
                    question = "What is the 'Maillard reaction'?",
                    options = listOf(
                        "Smoke absorption",
                        "Chemical reaction creating browning and flavor",
                        "Fat rendering",
                        "Collagen breakdown"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The Maillard reaction is a chemical reaction between amino acids and sugars that creates browning and complex flavors."
                ),
                QuizQuestion(
                    question = "What is 'injection' used for in BBQ?",
                    options = listOf(
                        "Adding medicine",
                        "Introducing moisture and flavor deep into meat",
                        "Tenderizing",
                        "Speeding up cooking"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Injection introduces liquid seasoning deep into large cuts, adding moisture and flavor from within."
                ),
                QuizQuestion(
                    question = "What is the 'snake method'?",
                    options = listOf(
                        "A cutting technique",
                        "Arranging charcoal in a C-shape for long burns",
                        "A type of rub application",
                        "A serving style"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The snake method arranges unlit charcoal in a C-shape with lit coals at one end, burning slowly for hours."
                ),
                QuizQuestion(
                    question = "What does 'faux cambro' mean?",
                    options = listOf(
                        "Fake meat",
                        "Using a cooler to hold meat at temperature",
                        "A type of smoker",
                        "A cooking method"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "A faux cambro uses an insulated cooler to hold finished meat at safe temperatures for hours, continuing the tenderizing process."
                ),
                QuizQuestion(
                    question = "What is 'pellicle formation'?",
                    options = listOf(
                        "Creating bark",
                        "Forming a tacky surface for smoke adhesion",
                        "Fat rendering",
                        "Sauce application"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Pellicle is the tacky surface that forms when meat dries, helping smoke adhere better - important for fish and sausages."
                ),
                QuizQuestion(
                    question = "What is 'butcher paper' used for?",
                    options = listOf(
                        "Wrapping meat to push through the stall",
                        "Cleaning surfaces",
                        "Starting fires",
                        "Serving meat"
                    ),
                    correctAnswerIndex = 0,
                    explanation = "Butcher paper (pink/peach) wraps meat to push through the stall while still allowing some moisture to escape, unlike foil."
                ),
                QuizQuestion(
                    question = "What is 'equilibrium curing'?",
                    options = listOf(
                        "Quick curing",
                        "Precise salt calculation for even curing",
                        "Smoking at equilibrium",
                        "Temperature balancing"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Equilibrium curing uses precise salt percentages (usually 2-3% by weight) for even, controlled curing without over-salting."
                ),
                QuizQuestion(
                    question = "What is the purpose of a 'smoke tube'?",
                    options = listOf(
                        "Directing smoke",
                        "Adding smoke to gas grills",
                        "Measuring smoke",
                        "Cleaning smoke"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "A smoke tube holds wood pellets and generates smoke for several hours, perfect for adding smoke to gas or pellet grills."
                )
            )
        )
    }
}

