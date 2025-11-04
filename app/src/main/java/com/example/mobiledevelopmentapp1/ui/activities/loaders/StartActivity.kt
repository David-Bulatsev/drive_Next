package com.example.mobiledevelopmentapp1.ui.activities.loaders

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.HomepageActivity
import com.example.mobiledevelopmentapp1.ui.activities.StartEntryActivity
import com.example.mobiledevelopmentapp1.ui.activities.onboarding.Onboarding1Activity

class StartActivity : AppCompatActivity() {

    private companion object {
        const val DELAY_DURATION = 3000L
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_start)

        startNextActivityWithDelay()
    }

    private fun startNextActivityWithDelay() {
        Handler(Looper.getMainLooper()).postDelayed({
            checkAppState()
        }, DELAY_DURATION)
    }

    private fun checkAppState() {
        val sharedPref = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val isLoggedIn = sharedPref.getBoolean("is_logged_in", false)
        val isOnboardingCompleted = sharedPref.getBoolean("onboarding_completed", false)

        val intent = when {
            isLoggedIn -> {
                Intent(this, HomepageActivity::class.java)
            }
            isOnboardingCompleted -> {
                Intent(this, StartEntryActivity::class.java)
            }
            else -> {
                Intent(this, Onboarding1Activity::class.java)
            }
        }

        startActivity(intent)
        finish()
    }
}