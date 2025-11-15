package com.roostironbbqpit.arroobbq.utils

import android.content.Context
import android.content.SharedPreferences
import com.roostironbbqpit.arroobbq.models.GameState
import org.json.JSONObject

class GameManager(context: Context) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences("bbq_tycoon_game", Context.MODE_PRIVATE)
    
    fun saveGameState(state: GameState) {
        val json = JSONObject().apply {
            put("money", state.money)
            put("reputation", state.reputation)
            put("smokers", state.smokers)
            put("employees", state.employees)
            put("restaurantLevel", state.restaurantLevel)
            put("customersServed", state.customersServed)
            put("totalEarnings", state.totalEarnings)
            put("upgrades", JSONObject(state.upgrades))
        }
        
        prefs.edit().putString("game_state", json.toString()).apply()
        prefs.edit().putLong("last_save_time", System.currentTimeMillis()).apply()
    }
    
    fun loadGameState(): GameState {
        val jsonString = prefs.getString("game_state", null)
        
        if (jsonString == null) {
            return GameState()
        }
        
        val json = JSONObject(jsonString)
        val state = GameState(
            money = json.getInt("money"),
            reputation = json.getInt("reputation"),
            smokers = json.getInt("smokers"),
            employees = json.getInt("employees"),
            restaurantLevel = json.getInt("restaurantLevel"),
            customersServed = json.getInt("customersServed"),
            totalEarnings = json.getInt("totalEarnings")
        )
        
        // Load upgrades
        val upgradesJson = json.getJSONObject("upgrades")
        val keys = upgradesJson.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            state.upgrades[key] = upgradesJson.getBoolean(key)
        }
        
        return state
    }
    
    fun calculateOfflineEarnings(): Int {
        val lastSaveTime = prefs.getLong("last_save_time", System.currentTimeMillis())
        val currentTime = System.currentTimeMillis()
        val hoursOffline = ((currentTime - lastSaveTime) / (1000 * 60 * 60)).toInt()
        
        if (hoursOffline <= 0) return 0
        
        val state = loadGameState()
        val earningsPerHour = state.employees * 20 + state.smokers * 10
        
        // Cap at 8 hours of offline earnings
        val cappedHours = minOf(hoursOffline, 8)
        return earningsPerHour * cappedHours
    }
    
    fun resetGame() {
        prefs.edit().clear().apply()
    }
}

