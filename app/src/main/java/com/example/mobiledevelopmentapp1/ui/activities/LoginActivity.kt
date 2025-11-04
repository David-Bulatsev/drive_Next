package com.example.mobiledevelopmentapp1.ui.activities

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.lifecycle.lifecycleScope
import com.example.mobiledevelopmentapp1.data.database.AppDatabase
import com.example.mobiledevelopmentapp1.utils.NetworkUtils
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.signup.Signup1Activity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE)
        db = AppDatabase.Companion.getDatabase(this)

        setupClickListeners()
        checkExistingSession()
    }

    private fun setupClickListeners() {
        val fillEmail = findViewById<EditText>(R.id.fill_email)
        val fillPass = findViewById<EditText>(R.id.fill_pass)
        val buttonEnter = findViewById<Button>(R.id.button_enter)
        val loginPassVisibility = findViewById<ImageButton>(R.id.login_pass_visibility)
        val buttonRegisterFromLogin = findViewById<TextView>(R.id.register)
        val buttonEnterGoogle = findViewById<Button>(R.id.button_enter_google)
        val forgotPass = findViewById<TextView>(R.id.forgot_pass)

        buttonRegisterFromLogin.setOnClickListener {
            if (NetworkUtils.isInternetAvailable(this)) {
                val intent = Intent(this, Signup1Activity::class.java)
                startActivity(intent)
            } else {
                showNoConnectionScreen()
            }
        }

        buttonEnterGoogle.setOnClickListener {
            if (NetworkUtils.isInternetAvailable(this)) {
                Toast.makeText(this, "Вход через Google в разработке", Toast.LENGTH_SHORT).show()
            } else {
                showNoConnectionScreen()
            }
        }

        forgotPass.setOnClickListener {
            Toast.makeText(this, "Восстановление пароля в разработке", Toast.LENGTH_SHORT).show()
        }

        loginPassVisibility.setOnClickListener {
            if (fillPass.transformationMethod is PasswordTransformationMethod) {
                fillPass.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                fillPass.transformationMethod = PasswordTransformationMethod.getInstance()
            }
        }

        buttonEnter.setOnClickListener {

            if (NetworkUtils.isInternetAvailable(this)) {

                val email = fillEmail.text.toString().trim()
                val password = fillPass.text.toString()

                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(this, "Введите корректный адрес электронной почты", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (password.isEmpty()) {
                    Toast.makeText(this, "Введите пароль", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (password.length < 6) {
                    Toast.makeText(this, "Пароль должен содержать минимум 6 символов", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                lifecycleScope.launch {
                    try {
                        val user = db.userDao().loginUser(email, password)

                        runOnUiThread {
                            buttonEnter.isEnabled = true
                            buttonEnter.text = "Войти"

                            if (user != null) {
                                saveLoginSession(user.id, user.email)
                                Toast.makeText(this@LoginActivity, "Вход выполнен успешно!", Toast.LENGTH_SHORT).show()

                                val intent = Intent(this@LoginActivity, HomepageActivity::class.java)
                                startActivity(intent)
                                finishAffinity()
                            } else {
                                Toast.makeText(this@LoginActivity, "Неверный email или пароль", Toast.LENGTH_SHORT).show()
                            }
                        }
                    } catch (e: Exception) {
                        runOnUiThread {
                            buttonEnter.isEnabled = true
                            buttonEnter.text = "Войти"
                            Toast.makeText(this@LoginActivity, "Ошибка при входе: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }else{
                showNoConnectionScreen()
            }
        }
    }

    private fun saveLoginSession(userId: Long, email: String) {
        sharedPreferences.edit {
            putBoolean("is_logged_in", true)
            putLong("user_id", userId)
            putString("user_email", email)
        }
    }

    private fun checkExistingSession() {
        val isLoggedIn = sharedPreferences.getBoolean("is_logged_in", false)
        if (isLoggedIn) {
            val intent = Intent(this, HomepageActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun showNoConnectionScreen() {
        val intent = Intent(this, NoConnectionActivity::class.java).apply {
            putExtra("previous_activity", "LoginActivity")
        }
        startActivity(intent)
        finish()
    }
}