package com.example.mobiledevelopmentapp1.ui.activities.onboarding

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.StartEntryActivity

class Onboarding3Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding3)

        val buttonSkip = findViewById<TextView>(R.id.button_skip)
        val buttonGo = findViewById<Button>(R.id.button_go)

        buttonSkip.setOnClickListener {
            navigateToAuth()
        }

        buttonGo.setOnClickListener {
            navigateToAuth()
        }
    }

    private fun navigateToAuth() {
        saveOnboardingCompleted()
        val intent = Intent(this, StartEntryActivity::class.java)
        startActivity(intent)
        finishAffinity()
    }

    private fun saveOnboardingCompleted() {
        val sharedPref = getSharedPreferences("app_prefs", MODE_PRIVATE)
        sharedPref.edit { putBoolean("onboarding_completed", true) }
    }
}