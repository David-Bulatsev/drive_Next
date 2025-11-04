package com.example.mobiledevelopmentapp1.ui.activities

import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import java.util.Calendar
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.lifecycle.lifecycleScope
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.data.database.AppDatabase
import com.example.mobiledevelopmentapp1.data.database.entities.User
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProfileActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var db: AppDatabase
    private var currentUser: User? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { handleImageSelection(it) }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE)
        db = AppDatabase.Companion.getDatabase(this)

        setupClickListeners()
        loadUserData()
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.add_prof_photo).setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        findViewById<TextView>(R.id.button_exit_prof).setOnClickListener {
            logoutUser()
        }

        findViewById<ImageButton>(R.id.home_button).setOnClickListener {
            val intent = Intent(this, HomepageActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<ImageButton>(R.id.favorite_button).setOnClickListener {
            Toast.makeText(this, "Закладки (в разработке)", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageButton>(R.id.settings_button).setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
            finish()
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
                            currentUser = user
                            displayUserData(user)
                        }
                    }
                } catch (e: Exception) {
                    runOnUiThread {
                        Toast.makeText(this@ProfileActivity, "Ошибка загрузки данных", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun displayUserData(user: User) {
        findViewById<TextView>(R.id.user_name).text = "${user.name} ${user.surname}"

        findViewById<TextView>(R.id.profile_mail).text = user.email

        findViewById<TextView>(R.id.prof_pass).text = user.password

        findViewById<TextView>(R.id.profile_gender).text = user.gender

        findViewById<TextView>(R.id.profile_google).text = user.email

        val joinDate = formatRegistrationDate(user.registrationDate)
        findViewById<TextView>(R.id.join_date).text = "Присоединился $joinDate"

    }

    private fun formatRegistrationDate(registrationDate: String): String {
        val inputFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val date = inputFormat.parse(registrationDate) ?: Date()

        val calendar = Calendar.getInstance()
        calendar.time = date

        val month = calendar.get(Calendar.MONTH)
        val year = calendar.get(Calendar.YEAR)

        val monthNames = arrayOf(
            "январе", "феврале", "марте", "апреле", "мае", "июне",
            "июле", "августе", "сентябре", "октябре", "ноябре", "декабре"
        )

        return "в ${monthNames[month]} $year"
    }

    private fun handleImageSelection(uri: Uri) {
        findViewById<ImageView>(R.id.profile_photo).setImageURI(uri)
        Toast.makeText(this, "Фото профиля обновлено", Toast.LENGTH_SHORT).show()
    }

    private fun logoutUser() {
        sharedPreferences.edit {
            putBoolean("is_logged_in", false)
            remove("user_id")
            remove("user_email")
        }

        val intent = Intent(this, StartEntryActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()

        Toast.makeText(this, "Вы вышли из аккаунта", Toast.LENGTH_SHORT).show()
    }

}