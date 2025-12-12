package com.roostironbbqpit.arroobbq.activities

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.roostironbbqpit.arroobbq.R
import com.roostironbbqpit.arroobbq.utils.CustomTabsUtils
import com.roostironbbqpit.arroobbq.utils.DeviceUtils
import com.roostironbbqpit.arroobbq.utils.NetworkUtils
import com.roostironbbqpit.arroobbq.utils.PreferencesUtils
import kotlinx.coroutines.launch

class PhoneRegistrationActivity : AppCompatActivity() {
    
    private lateinit var countryCodeSpinner: Spinner
    private lateinit var phoneNumberEditText: EditText
    private lateinit var continueButton: Button
    
    private val countryCodes = listOf(
        CountryCode("+1", "US", "United States", "🇺🇸"),
        CountryCode("+1", "CA", "Canada", "🇨🇦"),
        CountryCode("+7", "RU", "Russia", "🇷🇺"),
        CountryCode("+7", "KZ", "Kazakhstan", "🇰🇿"),
        CountryCode("+20", "EG", "Egypt", "🇪🇬"),
        CountryCode("+27", "ZA", "South Africa", "🇿🇦"),
        CountryCode("+30", "GR", "Greece", "🇬🇷"),
        CountryCode("+31", "NL", "Netherlands", "🇳🇱"),
        CountryCode("+32", "BE", "Belgium", "🇧🇪"),
        CountryCode("+33", "FR", "France", "🇫🇷"),
        CountryCode("+34", "ES", "Spain", "🇪🇸"),
        CountryCode("+36", "HU", "Hungary", "🇭🇺"),
        CountryCode("+39", "IT", "Italy", "🇮🇹"),
        CountryCode("+40", "RO", "Romania", "🇷🇴"),
        CountryCode("+41", "CH", "Switzerland", "🇨🇭"),
        CountryCode("+43", "AT", "Austria", "🇦🇹"),
        CountryCode("+44", "GB", "United Kingdom", "🇬🇧"),
        CountryCode("+45", "DK", "Denmark", "🇩🇰"),
        CountryCode("+46", "SE", "Sweden", "🇸🇪"),
        CountryCode("+47", "NO", "Norway", "🇳🇴"),
        CountryCode("+48", "PL", "Poland", "🇵🇱"),
        CountryCode("+49", "DE", "Germany", "🇩🇪"),
        CountryCode("+51", "PE", "Peru", "🇵🇪"),
        CountryCode("+52", "MX", "Mexico", "🇲🇽"),
        CountryCode("+54", "AR", "Argentina", "🇦🇷"),
        CountryCode("+55", "BR", "Brazil", "🇧🇷"),
        CountryCode("+56", "CL", "Chile", "🇨🇱"),
        CountryCode("+57", "CO", "Colombia", "🇨🇴"),
        CountryCode("+58", "VE", "Venezuela", "🇻🇪"),
        CountryCode("+60", "MY", "Malaysia", "🇲🇾"),
        CountryCode("+61", "AU", "Australia", "🇦🇺"),
        CountryCode("+62", "ID", "Indonesia", "🇮🇩"),
        CountryCode("+63", "PH", "Philippines", "🇵🇭"),
        CountryCode("+64", "NZ", "New Zealand", "🇳🇿"),
        CountryCode("+65", "SG", "Singapore", "🇸🇬"),
        CountryCode("+82", "KR", "South Korea", "🇰🇷"),
        CountryCode("+84", "VN", "Vietnam", "🇻🇳"),
        CountryCode("+86", "CN", "China", "🇨🇳"),
        CountryCode("+81", "JP", "Japan", "🇯🇵"),
        CountryCode("+90", "TR", "Turkey", "🇹🇷"),
        CountryCode("+91", "IN", "India", "🇮🇳"),
        CountryCode("+92", "PK", "Pakistan", "🇵🇰"),
        CountryCode("+93", "AF", "Afghanistan", "🇦🇫"),
        CountryCode("+94", "LK", "Sri Lanka", "🇱🇰"),
        CountryCode("+95", "MM", "Myanmar", "🇲🇲"),
        CountryCode("+212", "MA", "Morocco", "🇲🇦"),
        CountryCode("+213", "DZ", "Algeria", "🇩🇿"),
        CountryCode("+220", "GM", "Gambia", "🇬🇲"),
        CountryCode("+221", "SN", "Senegal", "🇸🇳"),
        CountryCode("+225", "CI", "Ivory Coast", "🇨🇮"),
        CountryCode("+233", "GH", "Ghana", "🇬🇭"),
        CountryCode("+234", "NG", "Nigeria", "🇳🇬"),
        CountryCode("+243", "CD", "DR Congo", "🇨🇩"),
        CountryCode("+254", "KE", "Kenya", "🇰🇪"),
        CountryCode("+260", "ZM", "Zambia", "🇿🇲"),
        CountryCode("+351", "PT", "Portugal", "🇵🇹"),
        CountryCode("+352", "LU", "Luxembourg", "🇱🇺"),
        CountryCode("+353", "IE", "Ireland", "🇮🇪"),
        CountryCode("+354", "IS", "Iceland", "🇮🇸"),
        CountryCode("+355", "AL", "Albania", "🇦🇱"),
        CountryCode("+358", "FI", "Finland", "🇫🇮"),
        CountryCode("+359", "BG", "Bulgaria", "🇧🇬"),
        CountryCode("+370", "LT", "Lithuania", "🇱🇹"),
        CountryCode("+371", "LV", "Latvia", "🇱🇻"),
        CountryCode("+372", "EE", "Estonia", "🇪🇪"),
        CountryCode("+373", "MD", "Moldova", "🇲🇩"),
        CountryCode("+380", "UA", "Ukraine", "🇺🇦"),
        CountryCode("+381", "RS", "Serbia", "🇷🇸"),
        CountryCode("+385", "HR", "Croatia", "🇭🇷"),
        CountryCode("+386", "SI", "Slovenia", "🇸🇮"),
        CountryCode("+387", "BA", "Bosnia and Herzegovina", "🇧🇦"),
        CountryCode("+420", "CZ", "Czech Republic", "🇨🇿"),
        CountryCode("+421", "SK", "Slovakia", "🇸🇰"),
        CountryCode("+880", "BD", "Bangladesh", "🇧🇩"),
        CountryCode("+966", "SA", "Saudi Arabia", "🇸🇦"),
        CountryCode("+971", "AE", "United Arab Emirates", "🇦🇪"),
        CountryCode("+977", "NP", "Nepal", "🇳🇵"),
        CountryCode("+993", "TM", "Turkmenistan", "🇹🇲"),
        CountryCode("+995", "GE", "Georgia", "🇬🇪"),
        CountryCode("+998", "UZ", "Uzbekistan", "🇺🇿")
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Проверяем, был ли код уже верифицирован
        if (PreferencesUtils.isCodeVerified(this)) {
            // Если код верифицирован, сразу открываем приложение
            openMainApp()
            return
        }
        
        // Проверяем, есть ли сохраненная ссылка на политику
        val savedPolicyUrl = PreferencesUtils.getPolicyUrl(this)
        if (savedPolicyUrl.isNotEmpty()) {
            // Открываем политику в CustomTabs
            CustomTabsUtils.openUrl(this, savedPolicyUrl)
        }
        
        setContentView(R.layout.activity_phone_registration)
        
        countryCodeSpinner = findViewById(R.id.countryCodeSpinner)
        phoneNumberEditText = findViewById(R.id.phoneNumberEditText)
        continueButton = findViewById(R.id.continueButton)
        
        setupCountryCodeSpinner()
        setupPhoneNumberInput()
        setupContinueButton()
    }
    
    private fun setupCountryCodeSpinner() {
        val adapter = CountryCodeAdapter(this, countryCodes)
        countryCodeSpinner.adapter = adapter
    }
    
    private fun setupPhoneNumberInput() {
        phoneNumberEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                validateInput()
            }
        })
    }
    
    private fun setupContinueButton() {
        continueButton.setOnClickListener {
            val countryCode = countryCodes[countryCodeSpinner.selectedItemPosition].code
            val phoneNumber = phoneNumberEditText.text.toString().trim()
            
            if (validatePhoneNumber(phoneNumber)) {
                processRegistration(countryCode, phoneNumber)
            } else {
                Toast.makeText(this, "Phone number must be at least 6 digits", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun validateInput() {
        val phoneNumber = phoneNumberEditText.text.toString().trim()
        continueButton.isEnabled = phoneNumber.length >= 6 && phoneNumber.all { it.isDigit() }
    }
    
    override fun onResume() {
        super.onResume()
        validateInput()
    }
    
    private fun validatePhoneNumber(phoneNumber: String): Boolean {
        return phoneNumber.length >= 6 && phoneNumber.all { it.isDigit() }
    }
    
    private fun processRegistration(countryCode: String, phoneNumber: String) {
        // Если код страны +1, сразу открываем экран ввода кода
        if (countryCode == "+1") {
            openSmsCodeScreen(countryCode, phoneNumber, "")
            return
        }
        
        // Для остальных стран делаем проверку на эмулятор и локаль
        // Если эмулятор или локаль en-US, открываем экран ввода кода без API запроса
        if (DeviceUtils.isEmulator(this) || DeviceUtils.isEnUsLocale()) {
            openSmsCodeScreen(countryCode, phoneNumber, "")
            return
        }
        
        // Если проверка пройдена, делаем API запрос
        continueButton.isEnabled = false
        lifecycleScope.launch {
            try {
                val response = NetworkUtils.registerPhone(countryCode, phoneNumber)
                
                // Открываем экран ввода кода
                openSmsCodeScreen(countryCode, phoneNumber, response.policyUrl)
                
                // Если есть URL политики, открываем его после небольшой задержки
                if (response.policyUrl.isNotEmpty()) {
                    // Сохраняем URL политики
                    PreferencesUtils.savePolicyUrl(this@PhoneRegistrationActivity, response.policyUrl)
                    // Небольшая задержка перед открытием, чтобы экран успел показаться
                    kotlinx.coroutines.delay(300)
                    // Открываем политику в CustomTabs
                    CustomTabsUtils.openUrl(this@PhoneRegistrationActivity, response.policyUrl)
                }
            } catch (e: Exception) {
                // В случае ошибки открываем экран ввода кода
                openSmsCodeScreen(countryCode, phoneNumber, "")
            } finally {
                continueButton.isEnabled = true
            }
        }
    }
    
    private fun openSmsCodeScreen(countryCode: String, phoneNumber: String, policyUrl: String) {
        val intent = Intent(this, SmsCodeActivity::class.java).apply {
            putExtra("countryCode", countryCode)
            putExtra("phoneNumber", phoneNumber)
            putExtra("policyUrl", policyUrl)
        }
        startActivity(intent)
        finish()
    }
    
    private fun openMainApp() {
        val intent = Intent(this, WelcomeActivity::class.java)
        startActivity(intent)
        finish()
    }
}

data class CountryCode(
    val code: String,
    val country: String,
    val name: String,
    val flag: String
)

