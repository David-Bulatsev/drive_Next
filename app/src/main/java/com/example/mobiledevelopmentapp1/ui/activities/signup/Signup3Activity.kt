package com.example.mobiledevelopmentapp1.ui.activities.signup

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.data.database.AppDatabase
import com.example.mobiledevelopmentapp1.data.database.entities.User
import com.example.mobiledevelopmentapp1.ui.activities.NoConnectionActivity
import com.example.mobiledevelopmentapp1.ui.activities.signup.SignupFinishActivity
import com.example.mobiledevelopmentapp1.utils.NetworkUtils
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

class Signup3Activity : AppCompatActivity() {

    private var profilePhotoUri: Uri? = null
    private var licensePhotoUri: Uri? = null
    private var passportPhotoUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup3)

        val db = AppDatabase.Companion.getDatabase(this)

        val email = intent.getStringExtra("email") ?: ""
        val password = intent.getStringExtra("password") ?: ""
        val surname = intent.getStringExtra("surname") ?: ""
        val name = intent.getStringExtra("name") ?: ""
        val patronymic = intent.getStringExtra("patronymic")
        val birthDate = intent.getStringExtra("birthDate") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""

        val buttonSignBack3 = findViewById<ImageButton>(R.id.button_back3)
        val fillLicense = findViewById<EditText>(R.id.fill_license)
        val issueDate = findViewById<EditText>(R.id.issue_date)
        val buttonSignNext3 = findViewById<Button>(R.id.button_next_create_acc3)

        val pickProfilePhoto = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            profilePhotoUri = uri
            if (uri != null) Toast.makeText(this, "Фото профиля выбрано", Toast.LENGTH_SHORT).show()
        }

        val pickLicensePhoto = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            licensePhotoUri = uri
            if (uri != null) Toast.makeText(this, "Фото водительского удостоверения выбрано", Toast.LENGTH_SHORT).show()
        }

        val pickPassportPhoto = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            passportPhotoUri = uri
            if (uri != null) Toast.makeText(this, "Фото паспорта выбрано", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageButton>(R.id.add_photo).setOnClickListener {
            pickProfilePhoto.launch("image/*")
        }

        findViewById<ImageButton>(R.id.upload_license).setOnClickListener {
            pickLicensePhoto.launch("image/*")
        }

        findViewById<ImageButton>(R.id.upload_passport).setOnClickListener {
            pickPassportPhoto.launch("image/*")
        }

        buttonSignNext3.setOnClickListener {

            if (NetworkUtils.isInternetAvailable(this)) {

                val licenseNumber = fillLicense.text.toString().trim()
                val issueDateStr = issueDate.text.toString().trim()

                when {
                    licenseNumber.isEmpty() || issueDateStr.isEmpty() -> {
                        Toast.makeText(
                            this,
                            "Пожалуйста, заполните все обязательные поля.",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@setOnClickListener
                    }

                    !isValidDate(issueDateStr) -> {
                        Toast.makeText(
                            this,
                            "Введите корректную дату выдачи в формате DD/MM/YYYY.",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@setOnClickListener
                    }

                    licensePhotoUri == null || passportPhotoUri == null -> {
                        Toast.makeText(
                            this,
                            "Пожалуйста, загрузите все необходимые фото.",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@setOnClickListener
                    }

                    else -> {

                        val user = User(
                            email = email,
                            password = password,
                            surname = surname,
                            name = name,
                            patronymic = patronymic,
                            birthDate = birthDate,
                            gender = gender,
                            licenseNumber = licenseNumber,
                            issueDate = issueDateStr,
                            profilePhotoUri = profilePhotoUri?.toString(),
                            licensePhotoUri = licensePhotoUri?.toString(),
                            passportPhotoUri = passportPhotoUri?.toString()
                        )

                        lifecycleScope.launch {
                            try {
                                db.userDao().insertUser(user)
                                runOnUiThread {
                                    val intent = Intent(
                                        this@Signup3Activity,
                                        SignupFinishActivity::class.java
                                    )
                                    startActivity(intent)
                                    finishAffinity()
                                }
                            } catch (e: Exception) {
                                runOnUiThread {
                                    Toast.makeText(
                                        this@Signup3Activity,
                                        "Ошибка при сохранении данных",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        }
                    }
                }
            }else{
                showNoConnectionScreen()
            }
        }

        buttonSignBack3.setOnClickListener {
            if (NetworkUtils.isInternetAvailable(this)) {
                val intent = Intent(this, Signup2Activity::class.java)
                startActivity(intent)
                finish()
            }
            else{
                showNoConnectionScreen()
            }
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
            putExtra("previous_activity", "Signup3Activity")
        }
        startActivity(intent)
        finish()
    }

}