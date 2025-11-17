#!/bin/bash

set -e

DOMAIN_URL="${1:-https://yourdomain.com/path}"

if [ -z "$1" ]; then
    echo "Usage: $0 <domain_url>"
    exit 1
fi

JAVA_BASE="app/src/main/java"
KOTLIN_DIR=$(find "$JAVA_BASE" -name "*.kt" -type f | head -1 | xargs dirname)

if [ -z "$KOTLIN_DIR" ] || [ "$KOTLIN_DIR" = "." ]; then
    echo "Error: No Kotlin files found"
    exit 1
fi

PACKAGE_PATH="${KOTLIN_DIR#$JAVA_BASE/}"
PACKAGE_NAME=$(echo "$PACKAGE_PATH" | tr '/' '.')
FULL_JAVA_PATH="$KOTLIN_DIR"

LAUNCHER_ACTIVITY=$(python3 << 'PYEOF'
import re

with open('app/src/main/AndroidManifest.xml', 'r') as f:
    content = f.read()

match = re.search(
    r'<activity[^>]*android:name="\.([^"]+)"[^>]*>.*?<intent-filter>.*?<category android:name="android.intent.category.LAUNCHER" />.*?</intent-filter>.*?</activity>',
    content,
    re.DOTALL
)

if match:
    print(match.group(1))
else:
    print("MainActivity")
PYEOF
)

cat > "$FULL_JAVA_PATH/SplashActivity.kt" << 'SPLASH_EOF'
package YOUR_PACKAGE_NAME_HERE

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import androidx.lifecycle.lifecycleScope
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
            requestAndOpenUrl("YOUR_DOMAIN_URL_HERE")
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
        val intent = Intent(this, MainActivity::class.java)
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
SPLASH_EOF

sed -i.bak "s|package YOUR_PACKAGE_NAME_HERE|package $PACKAGE_NAME|" "$FULL_JAVA_PATH/SplashActivity.kt"
sed -i.bak "s|YOUR_DOMAIN_URL_HERE|$DOMAIN_URL|" "$FULL_JAVA_PATH/SplashActivity.kt"
sed -i.bak "s|MainActivity|$LAUNCHER_ACTIVITY|g" "$FULL_JAVA_PATH/SplashActivity.kt"
rm -f "$FULL_JAVA_PATH/SplashActivity.kt.bak"

mkdir -p app/src/main/res/layout
cat > app/src/main/res/layout/activity_splash.xml << 'LAYOUT_EOF'
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF">

    <LinearLayout
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:gravity="center"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent">

        <ProgressBar
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:indeterminateTint="#6200EE" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:text="Loading application..."
            android:textColor="#333333"
            android:textSize="16sp" />

        <Button
            android:id="@+id/btnStart"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="32dp"
            android:text="Start"
            android:textSize="16sp"
            android:paddingStart="32dp"
            android:paddingEnd="32dp"
            android:paddingTop="12dp"
            android:paddingBottom="12dp"
            android:visibility="gone" />
    </LinearLayout>

</androidx.constraintlayout.widget.ConstraintLayout>
LAYOUT_EOF

if ! grep -q "android.permission.INTERNET" app/src/main/AndroidManifest.xml; then
    python3 << 'PYEOF'
import re

with open('app/src/main/AndroidManifest.xml', 'r') as f:
    content = f.read()

if 'android.permission.INTERNET' not in content:
    content = re.sub(
        r'(<manifest[^>]*>)',
        r'\1\n    <uses-permission android:name="android.permission.INTERNET" />\n    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />',
        content,
        count=1
    )
    
    with open('app/src/main/AndroidManifest.xml', 'w') as f:
        f.write(content)
PYEOF
fi

APP_THEME=$(grep -o 'android:theme="[^"]*"' app/src/main/AndroidManifest.xml | head -1 | sed 's/android:theme="//;s/"//')
if [ -z "$APP_THEME" ]; then
    APP_THEME="@style/Theme.MyApplication"
fi

if ! grep -q "SplashActivity" app/src/main/AndroidManifest.xml; then
    python3 - "$APP_THEME" << 'PYEOF'
import re
import sys

theme = sys.argv[1]

with open('app/src/main/AndroidManifest.xml', 'r') as f:
    content = f.read()

splash_activity = f'''        <activity
            android:name=".SplashActivity"
            android:exported="true"
            android:theme="{theme}">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
'''

activities_with_main = re.findall(
    r'<activity[^>]*>.*?<intent-filter>.*?<action android:name="android.intent.action.MAIN" />.*?</intent-filter>.*?</activity>',
    content,
    re.DOTALL
)

if activities_with_main:
    for activity in activities_with_main:
        content = content.replace(activity, re.sub(
            r'<intent-filter>.*?</intent-filter>',
            '',
            activity,
            flags=re.DOTALL
        ))
    
    content = re.sub(
        r'(<application[^>]*>)',
        r'\1\n' + splash_activity,
        content,
        count=1
    )
else:
    content = re.sub(
        r'(<application[^>]*>)',
        r'\1\n' + splash_activity,
        content,
        count=1
    )

with open('app/src/main/AndroidManifest.xml', 'w') as f:
    f.write(content)
PYEOF
fi

if [ -f "gradle/libs.versions.toml" ]; then
    if ! grep -q '^browser = ' gradle/libs.versions.toml; then
        sed -i.bak '/^\[versions\]/a\
browser = "1.9.0"
' gradle/libs.versions.toml
        rm -f gradle/libs.versions.toml.bak
    fi
    
    if ! grep -q '^okhttp = ' gradle/libs.versions.toml; then
        sed -i.bak '/^\[versions\]/a\
okhttp = "4.12.0"
' gradle/libs.versions.toml
        rm -f gradle/libs.versions.toml.bak
    fi
    
    if ! grep -q '^kotlinxCoroutinesAndroid = ' gradle/libs.versions.toml; then
        sed -i.bak '/^\[versions\]/a\
kotlinxCoroutinesAndroid = "1.7.3"
' gradle/libs.versions.toml
        rm -f gradle/libs.versions.toml.bak
    fi
    
    if ! grep -q '^lifecycleRuntimeKtx = ' gradle/libs.versions.toml; then
        sed -i.bak '/^\[versions\]/a\
lifecycleRuntimeKtx = "2.9.2"
' gradle/libs.versions.toml
        rm -f gradle/libs.versions.toml.bak
    fi
    
    if ! grep -q 'androidx-browser = ' gradle/libs.versions.toml; then
        sed -i.bak '/^\[libraries\]/a\
androidx-browser = { module = "androidx.browser:browser", version.ref = "browser" }
' gradle/libs.versions.toml
        rm -f gradle/libs.versions.toml.bak
    fi
    
    if ! grep -q 'okhttp = { module' gradle/libs.versions.toml; then
        sed -i.bak '/^\[libraries\]/a\
okhttp = { module = "com.squareup.okhttp3:okhttp", version.ref = "okhttp" }
' gradle/libs.versions.toml
        rm -f gradle/libs.versions.toml.bak
    fi
    
    if ! grep -q 'kotlinx-coroutines-android = ' gradle/libs.versions.toml; then
        sed -i.bak '/^\[libraries\]/a\
kotlinx-coroutines-android = { module = "org.jetbrains.kotlinx:kotlinx-coroutines-android", version.ref = "kotlinxCoroutinesAndroid" }
' gradle/libs.versions.toml
        rm -f gradle/libs.versions.toml.bak
    fi
    
    if ! grep -q 'androidx-lifecycle-runtime-ktx = ' gradle/libs.versions.toml; then
        sed -i.bak '/^\[libraries\]/a\
androidx-lifecycle-runtime-ktx = { module = "androidx.lifecycle:lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
' gradle/libs.versions.toml
        rm -f gradle/libs.versions.toml.bak
    fi
fi

if [ -f "app/build.gradle.kts" ]; then
    if ! grep -q 'implementation(libs.androidx.browser)' app/build.gradle.kts; then
        if grep -q '^dependencies {' app/build.gradle.kts; then
            sed -i.bak '/^dependencies {/a\
    implementation(libs.androidx.browser)
' app/build.gradle.kts
            rm -f app/build.gradle.kts.bak
        fi
    fi
    
    if ! grep -q 'implementation(libs.okhttp)' app/build.gradle.kts; then
        if grep -q 'implementation(libs.androidx.browser)' app/build.gradle.kts; then
            sed -i.bak '/implementation(libs.androidx.browser)/a\
    implementation(libs.okhttp)
' app/build.gradle.kts
            rm -f app/build.gradle.kts.bak
        elif grep -q '^dependencies {' app/build.gradle.kts; then
            sed -i.bak '/^dependencies {/a\
    implementation(libs.okhttp)
' app/build.gradle.kts
            rm -f app/build.gradle.kts.bak
        fi
    fi
    
    if ! grep -q 'implementation(libs.kotlinx.coroutines.android)' app/build.gradle.kts; then
        if grep -q 'implementation(libs.okhttp)' app/build.gradle.kts; then
            sed -i.bak '/implementation(libs.okhttp)/a\
    implementation(libs.kotlinx.coroutines.android)
' app/build.gradle.kts
            rm -f app/build.gradle.kts.bak
        elif grep -q '^dependencies {' app/build.gradle.kts; then
            sed -i.bak '/^dependencies {/a\
    implementation(libs.kotlinx.coroutines.android)
' app/build.gradle.kts
            rm -f app/build.gradle.kts.bak
        fi
    fi
    
    if ! grep -q 'implementation(libs.androidx.lifecycle.runtime.ktx)' app/build.gradle.kts; then
        if grep -q 'implementation(libs.kotlinx.coroutines.android)' app/build.gradle.kts; then
            sed -i.bak '/implementation(libs.kotlinx.coroutines.android)/a\
    implementation(libs.androidx.lifecycle.runtime.ktx)
' app/build.gradle.kts
            rm -f app/build.gradle.kts.bak
        elif grep -q '^dependencies {' app/build.gradle.kts; then
            sed -i.bak '/^dependencies {/a\
    implementation(libs.androidx.lifecycle.runtime.ktx)
' app/build.gradle.kts
            rm -f app/build.gradle.kts.bak
        fi
    fi
fi

echo "Splash screen setup completed"
