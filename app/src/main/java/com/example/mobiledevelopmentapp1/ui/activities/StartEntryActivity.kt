package com.example.mobiledevelopmentapp1.ui.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mobiledevelopmentapp1.utils.NetworkUtils
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.signup.Signup1Activity

class StartEntryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_start_entry)

        val buttonLogin = findViewById<Button>(R.id.button_login_entry)
        val buttonReg = findViewById<Button>(R.id.button_signup_entry)

        buttonLogin.setOnClickListener {
            if (NetworkUtils.isInternetAvailable(this)) {
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
            } else {
                showNoConnectionScreen()
            }
        }

        buttonReg.setOnClickListener {
            if (NetworkUtils.isInternetAvailable(this)) {
                val intent = Intent(this, Signup1Activity::class.java)
                startActivity(intent)
            } else {
                showNoConnectionScreen()
            }
        }
    }

    private fun showNoConnectionScreen() {
        val intent = Intent(this, NoConnectionActivity::class.java).apply {
            putExtra("previous_activity", "StartEntryActivity")
        }
        startActivity(intent)
        finish()
    }
}