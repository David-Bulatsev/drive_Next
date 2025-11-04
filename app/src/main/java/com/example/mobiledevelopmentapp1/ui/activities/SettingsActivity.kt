package com.example.mobiledevelopmentapp1.ui.activities

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.ImageView
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.data.database.AppDatabase
import com.example.mobiledevelopmentapp1.data.database.entities.User
import kotlinx.coroutines.launch

class SettingsActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE)
        db = AppDatabase.Companion.getDatabase(this)

        setupClickListeners()
        loadUserData()
    }

    private fun setupClickListeners() {
        findViewById<ImageView>(R.id.go_profile).setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.go_reservations).setOnClickListener {
            showToast("Мои бронирования (в разработке)")
        }

        findViewById<ImageView>(R.id.go_theme).setOnClickListener {
            showToast("Тема (в разработке)")
        }

        findViewById<ImageView>(R.id.go_notices).setOnClickListener {
            showToast("Уведомления (в разработке)")
        }

        findViewById<ImageView>(R.id.go_connect_auto).setOnClickListener {
            showToast("Подключить автомобиль (в разработке)")
        }

        findViewById<ImageView>(R.id.go_help).setOnClickListener {
            showToast("Помощь (в разработке)")
        }

        findViewById<ImageView>(R.id.go_invite).setOnClickListener {
            showToast("Пригласи друга (в разработке)")
        }

        findViewById<ImageButton>(R.id.home_button).setOnClickListener {
            val intent = Intent(this, HomepageActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<ImageButton>(R.id.favorite_button).setOnClickListener {
            showToast("Закладки (в разработке)")
        }

        findViewById<ImageButton>(R.id.settings_button).setOnClickListener {
        }
    }

    private fun loadUserData() {
        val userId = sharedPreferences.getLong("user_id", -1L)

        if (userId != -1L) {
            lifecycleScope.launch {
                try {
                    val user = db.userDao().getUserById(userId)
                    runOnUiThread {
                        if (user != null) {
                            displayUserData(user)
                        }
                    }
                } catch (e: Exception) {
                }
            }
        }
    }

    private fun displayUserData(user: User) {
        findViewById<TextView>(R.id.textView21).text = "${user.name} ${user.surname}"
        findViewById<TextView>(R.id.settings_mail).text = user.email
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}