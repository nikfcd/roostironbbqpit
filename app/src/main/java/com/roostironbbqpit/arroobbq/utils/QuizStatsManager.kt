package com.roostironbbqpit.arroobbq.utils

import android.content.Context
import android.content.SharedPreferences
import com.roostironbbqpit.arroobbq.models.QuizResult
import org.json.JSONArray
import org.json.JSONObject

class QuizStatsManager(context: Context) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences("quiz_stats", Context.MODE_PRIVATE)
    
    fun saveQuizResult(result: QuizResult) {
        val results = getAllResults().toMutableList()
        results.add(result)
        
        val jsonArray = JSONArray()
        results.forEach { r ->
            val jsonObject = JSONObject().apply {
                put("quizId", r.quizId)
                put("score", r.score)
                put("totalQuestions", r.totalQuestions)
                put("timestamp", r.timestamp)
            }
            jsonArray.put(jsonObject)
        }
        
        prefs.edit().putString("results", jsonArray.toString()).apply()
    }
    
    fun getAllResults(): List<QuizResult> {
        val resultsJson = prefs.getString("results", "[]") ?: "[]"
        val jsonArray = JSONArray(resultsJson)
        val results = mutableListOf<QuizResult>()
        
        for (i in 0 until jsonArray.length()) {
            val jsonObject = jsonArray.getJSONObject(i)
            results.add(
                QuizResult(
                    quizId = jsonObject.getString("quizId"),
                    score = jsonObject.getInt("score"),
                    totalQuestions = jsonObject.getInt("totalQuestions"),
                    timestamp = jsonObject.getLong("timestamp")
                )
            )
        }
        
        return results
    }
    
    fun getResultsForQuiz(quizId: String): List<QuizResult> {
        return getAllResults().filter { it.quizId == quizId }
    }
    
    fun getBestScoreForQuiz(quizId: String): Int {
        return getResultsForQuiz(quizId).maxOfOrNull { it.score } ?: 0
    }
    
    fun getAverageScoreForQuiz(quizId: String): Double {
        val results = getResultsForQuiz(quizId)
        if (results.isEmpty()) return 0.0
        return results.map { it.score.toDouble() / it.totalQuestions * 100 }.average()
    }
    
    fun getTotalQuizzesCompleted(): Int {
        return getAllResults().size
    }
    
    fun getQuizCompletionCount(quizId: String): Int {
        return getResultsForQuiz(quizId).size
    }
}

