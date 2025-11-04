package com.example.mobiledevelopmentapp1.ui.activities.onboarding

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.onboarding.Onboarding2Activity
import com.example.mobiledevelopmentapp1.ui.activities.StartEntryActivity

class Onboarding1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding1)

        val buttonSkip = findViewById<TextView>(R.id.button_skip)
        val buttonNext1 = findViewById<Button>(R.id.button_next1)

        buttonSkip.setOnClickListener {
            val intent = Intent(this, StartEntryActivity::class.java)
            startActivity(intent)
            finishAffinity()
        }

        buttonNext1.setOnClickListener {
            val intent = Intent(this, Onboarding2Activity::class.java)
            startActivity(intent)
        }
    }
}