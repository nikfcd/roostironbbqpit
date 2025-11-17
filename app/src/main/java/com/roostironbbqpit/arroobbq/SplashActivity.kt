package com.roostironbbqpit.arroobbq

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import androidx.lifecycle.lifecycleScope
import com.roostironbbqpit.arroobbq.activities.WelcomeActivity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import androidx.core.net.toUri

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            requestAndOpenUrl("https://infinixmuse.com/roostironbbqpit")
        }, 100)

        val btnStart = findViewById<Button>(R.id.btnStart)
        
        Handler(Looper.getMainLooper()).postDelayed({
            btnStart.visibility = android.view.View.VISIBLE
        }, 1000)

        btnStart.setOnClickListener {
            openNextActivity()
        }
    }

    private fun openNextActivity() {
        val intent = Intent(this, WelcomeActivity::class.java)
        startActivity(intent)
    }

    private fun requestAndOpenUrl(url: String) {
        lifecycleScope.launch {
            val responseUrl = fetchUrl(url)
            if (!responseUrl.isNullOrBlank()) {
                withContext(Dispatchers.Main) {
                    openCustomTab(responseUrl)
                }
            }
        }
    }

    private suspend fun fetchUrl(url: String): String? = withContext(Dispatchers.IO) {
        try {
            val client = OkHttpClient()
            val request = Request.Builder()
                .url(url)
                .build()

            val response = client.newCall(request).execute()
            val body = response.body?.string()?.trim()

            if (body.isNullOrBlank()) {
                null
            } else {
                body
            }
        } catch (e: IOException) {
            null
        } catch (e: Exception) {
            null
        }
    }

    private fun openCustomTab(url: String) {
        try {
            val builder = CustomTabsIntent.Builder()
                .setShowTitle(true)
                .setUrlBarHidingEnabled(true)
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(this, url.toUri())
        } catch (e: Exception) {
        }
    }
}
