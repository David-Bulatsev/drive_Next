package com.example.mobiledevelopmentapp1.ui.activities

import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mobiledevelopmentapp1.R

class NoConnectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_noconnection)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        val buttonRetry = findViewById<Button>(R.id.button_retry_int)

        buttonRetry.setOnClickListener {
            checkConnectionAndProceed()
        }
    }

    private fun checkConnectionAndProceed() {
        if (isInternetAvailable()) {
            handleSuccessfulConnection()
        }
    }

    private fun handleSuccessfulConnection() {

        val previousActivityClass = intent.getStringExtra("previous_activity")

        when (previousActivityClass) {
            "HomepageActivity" -> {
                val intent = Intent(this, HomepageActivity::class.java)
                startActivity(intent)
            }
            else -> {
                val intent = Intent(this, StartEntryActivity::class.java)
                startActivity(intent)
            }
        }

        finish()
    }

    private fun isInternetAvailable(): Boolean {
        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val networkCapabilities = connectivityManager.getNetworkCapabilities(network) ?: return false

        return networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}