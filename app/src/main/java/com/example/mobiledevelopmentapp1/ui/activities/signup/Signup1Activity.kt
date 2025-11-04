package com.example.mobiledevelopmentapp1.ui.activities.signup

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.data.database.AppDatabase
import com.example.mobiledevelopmentapp1.ui.activities.NoConnectionActivity
import com.example.mobiledevelopmentapp1.ui.activities.signup.Signup2Activity
import com.example.mobiledevelopmentapp1.ui.activities.StartEntryActivity
import com.example.mobiledevelopmentapp1.utils.NetworkUtils
import kotlinx.coroutines.launch

class Signup1Activity : AppCompatActivity() {

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup1)

        db = AppDatabase.Companion.getDatabase(this)

        val buttonSignBack1 = findViewById<ImageButton>(R.id.button_back1)
        val fillEmail1 = findViewById<EditText>(R.id.fill_email1)
        val createPass = findViewById<EditText>(R.id.create_pass)
        val repeatPass = findViewById<EditText>(R.id.repeat_pass)
        val userAgree = findViewById<CheckBox>(R.id.agree)
        val buttonSignNext1 = findViewById<Button>(R.id.button_next_create_acc)
        val showPassCreate = findViewById<ImageButton>(R.id.show_pass_create)
        val showPassRepeat = findViewById<ImageButton>(R.id.show_pass_repeat)

        showPassCreate.setOnClickListener {
            togglePasswordVisibility(createPass)
        }

        showPassRepeat.setOnClickListener {
            togglePasswordVisibility(repeatPass)
        }

        buttonSignNext1.setOnClickListener {

            if (NetworkUtils.isInternetAvailable(this)) {

                val email = fillEmail1.text.toString().trim()
                val pass1 = createPass.text.toString()
                val pass2 = repeatPass.text.toString()

                when {
                    !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                        Toast.makeText(
                            this,
                            "Введите корректный адрес электронной почты.",
                            Toast.LENGTH_SHORT
                        ).show()

                    pass1.isEmpty() || pass2.isEmpty() ->
                        Toast.makeText(this, "Введите пароль.", Toast.LENGTH_SHORT).show()

                    pass1 != pass2 ->
                        Toast.makeText(this, "Пароли не совпадают.", Toast.LENGTH_SHORT).show()

                    !userAgree.isChecked ->
                        Toast.makeText(
                            this,
                            "Необходимо согласиться с условиями обслуживания и политикой конфиденциальности.",
                            Toast.LENGTH_SHORT
                        ).show()

                    else -> {
                        lifecycleScope.launch {
                            checkEmailAndProceed(email, pass1)
                        }
                    }
                }
            }else{
                showNoConnectionScreen()
            }
        }

        buttonSignBack1.setOnClickListener {
            if (NetworkUtils.isInternetAvailable(this)) {
                val intent = Intent(this, StartEntryActivity::class.java)
                startActivity(intent)
                finish()
            }else{
                showNoConnectionScreen()
            }
        }
    }

    private suspend fun checkEmailAndProceed(email: String, password: String) {
        val existingUser = db.userDao().getUserByEmail(email)

        runOnUiThread {
            if (existingUser != null) {
                Toast.makeText(this, "Пользователь с таким email уже зарегистрирован.", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, Signup2Activity::class.java)
                intent.putExtra("email", email)
                intent.putExtra("password", password)
                startActivity(intent)
            }
        }
    }

    private fun togglePasswordVisibility(passwordEditText: EditText) {
        val selection = passwordEditText.selectionEnd

        if (passwordEditText.transformationMethod is PasswordTransformationMethod) {
            passwordEditText.transformationMethod = HideReturnsTransformationMethod.getInstance()
        } else {
            passwordEditText.transformationMethod = PasswordTransformationMethod.getInstance()
        }

        passwordEditText.setSelection(selection)
    }

    private fun showNoConnectionScreen() {
        val intent = Intent(this, NoConnectionActivity::class.java).apply {
            putExtra("previous_activity", "Signup1Activity")
        }
        startActivity(intent)
        finish()
    }

}