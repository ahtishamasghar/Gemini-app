package com.geminiweb.app

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.browser.customtabs.CustomTabColorSchemeParams
import androidx.browser.customtabs.CustomTabsClient
import androidx.browser.customtabs.CustomTabsIntent

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<Button>(R.id.open_button).setOnClickListener { openGemini() }
        if (savedInstanceState == null) openGemini()
    }

    private fun openGemini() {
        val message = findViewById<TextView>(R.id.status_message)
        val serviceIntent = Intent(CUSTOM_TABS_SERVICE)
        val providers = packageManager.queryIntentServices(serviceIntent, 0)
            .map { it.serviceInfo.packageName }
        val preferred = CustomTabsClient.getPackageName(this, null)
        val candidates = (listOfNotNull(CHROME_PACKAGE, preferred) + providers)
            .distinct()
            .filter { it in providers }

        val colors = CustomTabColorSchemeParams.Builder()
            .setToolbarColor(getColor(R.color.background))
            .build()
        for (browser in candidates) {
            val tab = CustomTabsIntent.Builder()
                .setShowTitle(false)
                .setUrlBarHidingEnabled(true)
                .setDefaultColorSchemeParams(colors)
                .build()
            tab.intent.setPackage(browser)
            try {
                tab.launchUrl(this, Uri.parse(GEMINI_URL))
                message.setText(R.string.return_message)
                return
            } catch (_: ActivityNotFoundException) {
                // A provider may have been disabled or removed; try the next one.
            } catch (_: SecurityException) {
                // An inaccessible provider must not prevent trying another browser.
            }
        }
        message.setText(if (candidates.isEmpty()) R.string.no_browser else R.string.browser_unavailable)
    }

    private companion object {
        const val CHROME_PACKAGE = "com.android.chrome"
        const val CUSTOM_TABS_SERVICE = "android.support.customtabs.action.CustomTabsService"
        const val GEMINI_URL = "https://gemini.google.com/"
    }
}
