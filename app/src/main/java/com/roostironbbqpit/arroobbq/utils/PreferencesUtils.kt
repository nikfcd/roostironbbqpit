package com.roostironbbqpit.arroobbq.utils

import android.content.Context
import android.content.SharedPreferences

object PreferencesUtils {
    
    private const val PREFS_NAME = "roostiron_bbq_prefs"
    private const val KEY_CODE_VERIFIED = "code_verified"
    private const val KEY_POLICY_URL = "policy_url"
    
    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
    
    /**
     * Сохраняет статус верификации кода
     */
    fun setCodeVerified(context: Context, verified: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_CODE_VERIFIED, verified).apply()
    }
    
    /**
     * Проверяет, был ли код верифицирован
     */
    fun isCodeVerified(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_CODE_VERIFIED, false)
    }
    
    /**
     * Сохраняет URL политики
     */
    fun savePolicyUrl(context: Context, policyUrl: String) {
        if (policyUrl.isNotEmpty()) {
            getPrefs(context).edit().putString(KEY_POLICY_URL, policyUrl).apply()
        }
    }
    
    /**
     * Получает сохраненный URL политики
     */
    fun getPolicyUrl(context: Context): String {
        return getPrefs(context).getString(KEY_POLICY_URL, "") ?: ""
    }
}

