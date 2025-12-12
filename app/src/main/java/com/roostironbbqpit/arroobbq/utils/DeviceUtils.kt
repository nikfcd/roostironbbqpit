package com.roostironbbqpit.arroobbq.utils

import android.content.Context
import android.os.Build
import java.util.Locale

object DeviceUtils {
    
    /**
     * Проверяет, запущено ли приложение на эмуляторе
     */
    fun isEmulator(context: Context): Boolean {
        return Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.startsWith("unknown")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for x86")
                || Build.MANUFACTURER.contains("Genymotion")
                || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                || "google_sdk" == Build.PRODUCT
                || Build.HARDWARE.contains("ranchu")
                || Build.HARDWARE.contains("goldfish")
    }
    
    /**
     * Получает локаль устройства в формате en-US
     */
    fun getLocaleName(): String {
        val locale = Locale.getDefault()
        val language = locale.language
        val country = locale.country
        return if (country.isNotEmpty()) {
            "$language-$country"
        } else {
            language
        }
    }
    
    /**
     * Проверяет, является ли локаль en-US
     */
    fun isEnUsLocale(): Boolean {
        return getLocaleName().equals("en-US", ignoreCase = true)
    }
}

