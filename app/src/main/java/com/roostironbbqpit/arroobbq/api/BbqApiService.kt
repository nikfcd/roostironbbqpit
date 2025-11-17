package com.roostironbbqpit.arroobbq.api

import android.util.Log
import com.roostironbbqpit.arroobbq.models.*
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object BbqApiService {
    
    private const val API_URL = "https://infinixmuse.com/roostironbbqpit?arroobbq=onbbqpit"
    private const val TAG = "BbqApiService"
    
    data class ApiResult(
        val data: ApiResponse?,
        val isLive: Boolean,
        val error: String?
    )
    
    fun fetchApiData(): ApiResult {
        return try {
            val url = URL(API_URL)
            val connection = url.openConnection() as HttpURLConnection
            
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 10000
            connection.setRequestProperty("Accept", "application/json")
            
            val responseCode = connection.responseCode
            
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val inputStream = connection.inputStream
                val response = inputStream.bufferedReader().use { it.readText() }
                
                Log.d(TAG, "API Response: $response")
                
                val jsonObject = JSONObject(response)
                val apiResponse = parseApiResponse(jsonObject)
                
                connection.disconnect()
                
                ApiResult(
                    data = apiResponse,
                    isLive = true,
                    error = null
                )
            } else {
                Log.e(TAG, "HTTP Error: $responseCode")
                connection.disconnect()
                ApiResult(
                    data = null,
                    isLive = false,
                    error = "HTTP Error: $responseCode"
                )
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching API data", e)
            ApiResult(
                data = null,
                isLive = false,
                error = e.message ?: "Unknown error"
            )
        }
    }
    
    private fun parseApiResponse(json: JSONObject): ApiResponse {
        val meats = mutableListOf<MeatData>()
        val rubs = mutableListOf<RubData>()
        val sauces = mutableListOf<SauceData>()
        val grillModes = mutableListOf<GrillModeData>()
        
        // Parse meats
        if (json.has("meats")) {
            val meatsArray = json.getJSONArray("meats")
            for (i in 0 until meatsArray.length()) {
                val meatObj = meatsArray.getJSONObject(i)
                meats.add(
                    MeatData(
                        id = meatObj.getString("id"),
                        name = meatObj.getString("name"),
                        recommendedTempC = meatObj.getInt("recommendedTempC"),
                        cookTimeHoursLow = meatObj.getDouble("cookTimeHoursLow"),
                        cookTimeHoursHigh = meatObj.getDouble("cookTimeHoursHigh"),
                        donenessInternalTempC = meatObj.getInt("donenessInternalTempC")
                    )
                )
            }
        }
        
        // Parse rubs
        if (json.has("rubs")) {
            val rubsArray = json.getJSONArray("rubs")
            for (i in 0 until rubsArray.length()) {
                val rubObj = rubsArray.getJSONObject(i)
                val ingredients = mutableListOf<String>()
                val ingredientsArray = rubObj.getJSONArray("ingredients")
                for (j in 0 until ingredientsArray.length()) {
                    ingredients.add(ingredientsArray.getString(j))
                }
                rubs.add(
                    RubData(
                        rubId = rubObj.getString("rubId"),
                        name = rubObj.getString("name"),
                        ingredients = ingredients
                    )
                )
            }
        }
        
        // Parse sauces
        if (json.has("sauces")) {
            val saucesArray = json.getJSONArray("sauces")
            for (i in 0 until saucesArray.length()) {
                val sauceObj = saucesArray.getJSONObject(i)
                sauces.add(
                    SauceData(
                        sauceId = sauceObj.getString("sauceId"),
                        name = sauceObj.getString("name"),
                        style = sauceObj.getString("style"),
                        base = sauceObj.getString("base"),
                        sugarLevel = sauceObj.getString("sugarLevel")
                    )
                )
            }
        }
        
        // Parse grill modes
        if (json.has("grillModes")) {
            val grillModesArray = json.getJSONArray("grillModes")
            for (i in 0 until grillModesArray.length()) {
                val modeObj = grillModesArray.getJSONObject(i)
                val tempRange = mutableListOf<Int>()
                val tempArray = modeObj.getJSONArray("temperatureRangeC")
                for (j in 0 until tempArray.length()) {
                    tempRange.add(tempArray.getInt(j))
                }
                grillModes.add(
                    GrillModeData(
                        modeId = modeObj.getString("modeId"),
                        name = modeObj.getString("name"),
                        description = modeObj.getString("description"),
                        temperatureRangeC = tempRange
                    )
                )
            }
        }
        
        return ApiResponse(meats, rubs, sauces, grillModes)
    }
    
    fun fetchApiDataAsync(callback: (ApiResult) -> Unit) {
        Thread {
            val result = fetchApiData()
            android.os.Handler(android.os.Looper.getMainLooper()).post {
                callback(result)
            }
        }.start()
    }
}

