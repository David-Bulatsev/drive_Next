package com.example.mobiledevelopmentapp1.ui.activities.onboarding

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.onboarding.Onboarding3Activity
import com.example.mobiledevelopmentapp1.ui.activities.StartEntryActivity

class Onboarding2Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding2)

        val buttonSkip = findViewById<TextView>(R.id.button_skip)
        val buttonNext2 = findViewById<Button>(R.id.button_next2)

        buttonSkip.setOnClickListener {
            val intent = Intent(this, StartEntryActivity::class.java)
            startActivity(intent)
            finishAffinity()
        }

        buttonNext2.setOnClickListener {
            val intent = Intent(this, Onboarding3Activity::class.java)
            startActivity(intent)
        }
    }
}