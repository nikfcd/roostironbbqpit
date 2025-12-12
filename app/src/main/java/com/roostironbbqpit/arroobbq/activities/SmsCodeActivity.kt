package com.roostironbbqpit.arroobbq.activities

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.SpannableString
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.utils.CustomTabsUtils
import com.roostironbbqpit.arroobbq.utils.PreferencesUtils

class SmsCodeActivity : AppCompatActivity() {
    
    private lateinit var codeEditText: EditText
    private lateinit var verifyButton: Button
    private lateinit var policyLinkTextView: TextView
    
    private val correctCode = "123456"
    private var policyUrl: String = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Проверяем, был ли код уже верифицирован
        if (PreferencesUtils.isCodeVerified(this)) {
            // Если код верифицирован, сразу открываем приложение
            openMainApp()
            return
        }
        
        setContentView(R.layout.activity_sms_code)
        
        codeEditText = findViewById(R.id.codeEditText)
        verifyButton = findViewById(R.id.verifyButton)
        policyLinkTextView = findViewById(R.id.policyLinkTextView)
        
        policyUrl = intent.getStringExtra("policyUrl") ?: ""
        
        // Если policyUrl передан, сохраняем его
        if (policyUrl.isNotEmpty()) {
            PreferencesUtils.savePolicyUrl(this, policyUrl)
        }
        
        setupCodeInput()
        setupVerifyButton()
        setupPolicyLink()
    }
    
    private fun setupCodeInput() {
        codeEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                verifyButton.isEnabled = s?.length == 6
            }
        })
    }
    
    private fun setupVerifyButton() {
        verifyButton.setOnClickListener {
            val enteredCode = codeEditText.text.toString().trim()
            
            if (enteredCode == correctCode) {
                // Сохраняем статус верификации
                PreferencesUtils.setCodeVerified(this, true)
                // Код правильный, открываем главное меню
                openMainApp()
            } else {
                Toast.makeText(this, "Invalid code. Please try again.", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun openMainApp() {
        val intent = Intent(this, WelcomeActivity::class.java)
        startActivity(intent)
        finish()
    }
    
    private fun setupPolicyLink() {
        val policyLink = "https://sites.google.com/view/roostironbbqpit/home"
        
        val text = "By continuing, you agree to our Privacy Policy"
        val spannableString = SpannableString(text)
        
        val clickableSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                CustomTabsUtils.openUrl(this@SmsCodeActivity, policyLink)
            }
            
            override fun updateDrawState(ds: android.text.TextPaint) {
                super.updateDrawState(ds)
                ds.color = resources.getColor(com.roostironbbqpit.arroobbq.R.color.text_primary, theme)
                ds.isUnderlineText = true
            }
        }
        
        val startIndex = text.indexOf("Privacy Policy")
        val endIndex = startIndex + "Privacy Policy".length
        
        spannableString.setSpan(clickableSpan, startIndex, endIndex, 0)
        
        policyLinkTextView.text = spannableString
        policyLinkTextView.movementMethod = LinkMovementMethod.getInstance()
    }
}

