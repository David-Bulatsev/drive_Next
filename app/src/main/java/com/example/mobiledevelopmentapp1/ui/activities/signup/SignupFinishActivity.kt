package com.example.mobiledevelopmentapp1.ui.activities.signup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.LoginActivity
import com.example.mobiledevelopmentapp1.ui.activities.NoConnectionActivity
import com.example.mobiledevelopmentapp1.utils.NetworkUtils

class SignupFinishActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup_finish)

        val buttonEndReg = findViewById<Button>(R.id.button_next_finish)

        buttonEndReg.setOnClickListener{
            if (NetworkUtils.isInternetAvailable(this)) {
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
            }else{
                showNoConnectionScreen()
            }
        }
    }

    private fun showNoConnectionScreen() {
        val intent = Intent(this, NoConnectionActivity::class.java).apply {
            putExtra("previous_activity", "Signup3Activity")
        }
        startActivity(intent)
        finish()
    }

}