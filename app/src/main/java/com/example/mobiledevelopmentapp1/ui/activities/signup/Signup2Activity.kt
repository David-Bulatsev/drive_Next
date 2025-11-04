package com.example.mobiledevelopmentapp1.ui.activities.signup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.NoConnectionActivity
import com.example.mobiledevelopmentapp1.ui.activities.signup.Signup3Activity
import com.example.mobiledevelopmentapp1.utils.NetworkUtils
import java.text.SimpleDateFormat
import java.util.Locale

class Signup2Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup2)

        val email = intent.getStringExtra("email") ?: ""
        val password = intent.getStringExtra("password") ?: ""

        val buttonSignBack2 = findViewById<ImageButton>(R.id.button_back2)
        val fillSurname = findViewById<EditText>(R.id.fill_surname)
        val fillName = findViewById<EditText>(R.id.fill_name)
        val fillPatronymic = findViewById<EditText>(R.id.fill_patronymic)
        val fillDate = findViewById<EditText>(R.id.fill_date)
        val genderRadioGroup = findViewById<RadioGroup>(R.id.choose_gender)
        val buttonSignNext2 = findViewById<Button>(R.id.button_next_create_acc2)

        buttonSignNext2.setOnClickListener {
            if (NetworkUtils.isInternetAvailable(this)) {
                val surname = fillSurname.text.toString().trim()
                val name = fillName.text.toString().trim()
                val patronymic = fillPatronymic.text.toString().trim()
                val date = fillDate.text.toString().trim()
                val gender = getSelectedGender(genderRadioGroup)

                if (surname.isEmpty() || name.isEmpty() || date.isEmpty() || gender.isEmpty()) {
                    Toast.makeText(
                        this,
                        "Пожалуйста, заполните все обязательные поля.",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                if (!isValidDate(date)) {
                    Toast.makeText(
                        this,
                        "Введите корректную дату рождения в формате DD/MM/YYYY.",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                val intent = Intent(this, Signup3Activity::class.java)
                intent.putExtra("email", email)
                intent.putExtra("password", password)
                intent.putExtra("surname", surname)
                intent.putExtra("name", name)
                intent.putExtra("patronymic", patronymic)
                intent.putExtra("birthDate", date)
                intent.putExtra("gender", gender)
                startActivity(intent)
            }else{
                showNoConnectionScreen()
            }
        }

        buttonSignBack2.setOnClickListener {
            if (NetworkUtils.isInternetAvailable(this)) {
                val intent = Intent(this, Signup1Activity::class.java)
                startActivity(intent)
                finish()
            }else{
                showNoConnectionScreen()
            }
        }
    }

    private fun getSelectedGender(radioGroup: RadioGroup): String {
        return when (radioGroup.checkedRadioButtonId) {
            R.id.male_gender -> "Мужской"
            R.id.female_gender -> "Женский"
            else -> ""
        }
    }

    private fun isValidDate(date: String): Boolean {
        return try {
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            dateFormat.isLenient = false
            val parsedDate = dateFormat.parse(date)
            parsedDate != null
        } catch (e: Exception) {
            false
        }
    }

    private fun showNoConnectionScreen() {
        val intent = Intent(this, NoConnectionActivity::class.java).apply {
            putExtra("previous_activity", "Signup2Activity")
        }
        startActivity(intent)
        finish()
    }

}