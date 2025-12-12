package com.roostironbbqpit.arroobbq.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object NetworkUtils {
    
    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()
    
    private const val API_URL = "https://hergera.top/roostironbbqpit"
    
    data class RegistrationResponse(
        val success: Boolean,
        val policyUrl: String
    )
    
    /**
     * Отправляет POST запрос для регистрации номера телефона
     */
    suspend fun registerPhone(countryCode: String, phoneNumber: String): RegistrationResponse = withContext(Dispatchers.IO) {
        val json = JSONObject().apply {
            put("countryCode", countryCode)
            put("phoneNumber", phoneNumber)
        }
        
        val requestBody = json.toString().toRequestBody("application/json".toMediaType())
        
        val request = Request.Builder()
            .url(API_URL)
            .post(requestBody)
            .build()
        
        return@withContext try {
            val response = client.newCall(request).execute()
            val responseBody = response.body?.string() ?: "{}"
            val jsonResponse = JSONObject(responseBody)
            
            val policyUrl = jsonResponse.optString("policyUrl", "").trim()
            
            RegistrationResponse(
                success = jsonResponse.optBoolean("success", false),
                policyUrl = policyUrl
            )
        } catch (e: Exception) {
            // В случае ошибки возвращаем пустой ответ
            RegistrationResponse(success = false, policyUrl = "")
        }
    }
}

