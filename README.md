# 🐓 Roostiron BBQpit

A comprehensive Android application for BBQ enthusiasts featuring recipes, quizzes, utilities, and an engaging tycoon game.

## 🎨 Design Theme

**Professional Color Scheme:**
- **Primary:** Ember Red (#D84315)
- **Secondary:** Hickory Brown (#5D4037)
- **Accent:** Farm Cream (#FFF3E0)
- **Text Primary:** #FFFFFF
- **Text Secondary:** #F7DEC0

## 📱 Features

### 1. Welcome Screen
- Professional branded welcome screen
- Smooth navigation to main menu
- App introduction with key features

### 2. Main Menu
- Grid-based navigation with emoji icons
- Access to all app sections
- Real-time stats display

### 3. BBQ Calculator 🧮
Advanced utility for BBQ planning:
- Calculate meat portions based on guest count
- Meat type selection (Beef, Pork, Chicken, Ribs)
- Cooking time estimation based on temperature
- Charcoal and wood chip requirements
- Smart tips based on cooking temperature

### 4. Cookbook 📖
Comprehensive BBQ recipe collection with 5 chapters:
- **Classic BBQ Favorites:** Texas Brisket, Pulled Pork, Baby Back Ribs
- **Smoking Techniques:** Whole Smoked Chicken, Holiday Turkey
- **Rubs & Marinades:** All-Purpose Rub, Texas Beef Rub, Citrus Marinade
- **Sides & Sauces:** Kansas City Sauce, Coleslaw, Baked Beans
- **Advanced Techniques:** Beef Short Ribs, Burnt Ends

Each recipe includes:
- Detailed ingredients list
- Step-by-step instructions
- Cooking time and difficulty level
- Serving size information

### 5. Quiz Section ❓
6 themed quizzes to test BBQ knowledge:
- **BBQ Basics:** 10 questions on fundamental concepts
- **Smoking Techniques:** 12 questions on smoking methods
- **Meat Temperatures:** 10 questions on safe cooking temps
- **Wood & Fuel:** 11 questions on wood selection
- **BBQ History & Culture:** 11 questions on traditions
- **Advanced Techniques:** 12 questions for experts

Features:
- Instant feedback with explanations
- Score tracking and history
- Progress saved automatically

### 6. Stats Screen 📊
Visual progress tracking:
- Total quizzes completed
- Average score percentage
- Achievement system with 7+ achievements
- Individual quiz performance with progress bars
- Best scores and attempt counts

### 7. BBQ Tycoon Game 🎮
Full-featured tycoon game with 4 screens:

#### Main Menu
- View restaurant stats (money, reputation, smokers, employees)
- Navigate to game sections

#### Serve Customers
- Tap-based gameplay
- Dynamic earnings based on upgrades
- Session statistics tracking
- Animated feedback

#### Upgrades
9 available upgrades:
- Extra Smoker
- Premium Meats
- Secret Sauce
- Outdoor Seating
- Faster Service
- Live Music
- Catering Service
- BBQ Competition Wins
- Franchise Expansion

#### Hire Employees
5 employee types with passive income:
- Junior Pitmaster ($150, $15/hour)
- Senior Pitmaster ($300, $35/hour)
- BBQ Chef ($500, $60/hour)
- Restaurant Manager ($800, $100/hour)
- Master Pitmaster ($1500, $200/hour)

#### Game Stats
- Total earnings tracking
- Customers served counter
- Income breakdown
- Game reset option

**Game Features:**
- Persistent save system
- Offline earnings (up to 8 hours)
- Strategic upgrade paths
- Balanced economy

## 🏗️ Technical Details

### Architecture
- **Language:** Kotlin
- **Min SDK:** API 24 (Android 7.0)
- **Target SDK:** Latest
- **Architecture Pattern:** Activity-based with data providers
- **Data Persistence:** SharedPreferences for game state and quiz stats

### Key Components
- **Data Models:** Recipe, Quiz, GameState with proper encapsulation
- **Managers:** QuizStatsManager, GameManager for data handling
- **Data Providers:** RecipeDataProvider, QuizDataProvider for content
- **Activities:** 14 unique activities for different screens

### Screen Support
- Fully responsive layouts with ScrollView support
- Optimized for 1800×2400 and 720×1080 resolutions
- `fitsSystemWindows="true"` on all screens for proper padding
- Gradient backgrounds and card-based UI

### Code Quality
- Unique naming conventions for all classes
- Modular and reusable components
- No linter errors
- Professional emoji integration throughout UI

## 📂 Project Structure

```
app/src/main/
├── java/com/roostironbbqpit/arroobbq/
│   ├── activities/
│   │   ├── WelcomeActivity.kt
│   │   ├── MainMenuActivity.kt
│   │   ├── BbqCalculatorActivity.kt
│   │   ├── CookbookActivity.kt
│   │   ├── RecipeDetailActivity.kt
│   │   ├── QuizMenuActivity.kt
│   │   ├── QuizActivity.kt
│   │   ├── StatsActivity.kt
│   │   ├── BbqTycoonMenuActivity.kt
│   │   ├── ServeCustomersActivity.kt
│   │   ├── UpgradesActivity.kt
│   │   ├── EmployeesActivity.kt
│   │   └── GameStatsActivity.kt
│   ├── models/
│   │   ├── RecipeModels.kt
│   │   ├── QuizModels.kt
│   │   └── GameModels.kt
│   ├── data/
│   │   ├── RecipeDataProvider.kt
│   │   └── QuizDataProvider.kt
│   ├── utils/
│   │   ├── QuizStatsManager.kt
│   │   └── GameManager.kt
│   └── MainActivity.kt
├── res/
│   ├── layout/ (14 XML layouts)
│   ├── drawable/ (5 custom drawables)
│   ├── values/
│   │   ├── colors.xml
│   │   ├── strings.xml
│   │   └── themes.xml
│   └── mipmap-*/ (app icons)
├── assets/
│   └── app_icon.png
└── AndroidManifest.xml
```

## 🚀 Getting Started

1. Open project in Android Studio
2. Sync Gradle files
3. Run on emulator or physical device
4. Enjoy exploring BBQ knowledge and building your empire!

## 🎯 Features Highlights

✅ Fully functional - no "coming soon" placeholders
✅ Professional minimalist design
✅ Smooth scaling across all screen sizes
✅ Comprehensive BBQ content (recipes, quizzes, tips)
✅ Engaging tycoon game with progression
✅ Data persistence for progress tracking
✅ Emoji-enhanced UI for better UX
✅ Color-coordinated theme throughout

## 📝 Notes

- All quiz results are saved locally
- Game progress persists between sessions
- Offline earnings calculated on app launch
- No internet connection required

---

**Developed with passion for BBQ and mobile development! 🔥🍖**

