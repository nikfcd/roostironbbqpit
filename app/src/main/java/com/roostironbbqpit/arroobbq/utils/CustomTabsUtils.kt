package com.roostironbbqpit.arroobbq.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object CustomTabsUtils {
    
    /**
     * Открывает URL в CustomTabs
     */
    fun openUrl(context: Context, url: String) {
        if (url.isNotEmpty()) {
            try {
                val uri = Uri.parse(url)
                
                // Проверяем, что URI валидный
                if (uri.scheme == null || uri.scheme!!.isEmpty()) {
                    // Пробуем открыть через обычный браузер
                    openUrlInBrowser(context, url)
                    return
                }
                
                // Открываем на главном потоке
                CoroutineScope(Dispatchers.Main).launch {
                    try {
                        val builder = CustomTabsIntent.Builder()
                        builder.setShowTitle(true)
                        val customTabsIntent = builder.build()
                        customTabsIntent.launchUrl(context, uri)
                    } catch (e: Exception) {
                        // Fallback на обычный браузер
                        openUrlInBrowser(context, url)
                    }
                }
            } catch (e: Exception) {
                // Пробуем открыть через обычный браузер
                openUrlInBrowser(context, url)
            }
        }
    }
    
    /**
     * Открывает URL в обычном браузере как fallback
     */
    private fun openUrlInBrowser(context: Context, url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } catch (e: Exception) {
            // Игнорируем ошибки
        }
    }
}

