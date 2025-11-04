package com.example.mobiledevelopmentapp1.ui.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.data.model.Car
import com.example.mobiledevelopmentapp1.ui.adapters.CarAdapter

class SearchResultActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var carAdapter: CarAdapter
    private lateinit var textSearchQuery: TextView

    // Все доступные автомобили (в реальном приложении загружались бы с сервера)
    private val allCars = listOf(
        Car(1, "Mercedes Benz", "S 500 Sedan", 2500, "Бензин", "А/Т", R.drawable.ic_car_card),
        Car(2, "BMW", "X5", 4500, "Бензин", "А/Т",R.drawable.ic_bmw),
        Car(3, "Toyota", "Camry", 2000, "Бензин", "А/Т", R.drawable.ic_toyota_camry),
        Car(4, "Honda", "Civic", 1800, "Бензин", "МКП", R.drawable.civic),
        Car(5, "Audi", "A4", 4000, "Бензин", "А/Т", R.drawable.audi_a4),
        Car(6, "Mercedes Benz", "C-Class", 2500, "Бензин", "А/Т", R.drawable.ic_car_card)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_result)

        initViews()
        setupRecyclerView()
        setupClickListeners()

        val searchQuery = intent.getStringExtra("search_query") ?: ""
        performSearch(searchQuery)
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewSearchResults)
        textSearchQuery = findViewById(R.id.textSearchQuery)

        setupBottomNavigation()
    }

    private fun setupRecyclerView() {
        carAdapter = CarAdapter(
            onRentClick = { car ->
                Toast.makeText(this, "Бронирование: ${car.brand} ${car.model}", Toast.LENGTH_SHORT).show()
            },
            onDetailsClick = { car ->
                Toast.makeText(this, "Детали: ${car.brand} ${car.model}", Toast.LENGTH_SHORT).show()
            }
        )
        recyclerView.adapter = carAdapter
    }

    private fun setupClickListeners() {
        findViewById<ImageView>(R.id.imageView10).setOnClickListener {
            val intent = Intent(this, HomepageActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun performSearch(searchQuery: String) {
        Handler(Looper.getMainLooper()).postDelayed({
            try {
                val filteredCars = if (searchQuery.isNotEmpty()) {
                    allCars.filter { car ->
                        car.brand.contains(searchQuery, ignoreCase = true) ||
                                car.model.contains(searchQuery, ignoreCase = true)
                    }
                } else {
                    allCars
                }

                runOnUiThread {
                    textSearchQuery.text = "Результаты по запросу: \"$searchQuery\""

                    if (filteredCars.isNotEmpty()) {
                        carAdapter.updateCars(filteredCars)
                    } else {
                        Toast.makeText(
                            this,
                            "По запросу \"$searchQuery\" ничего не найдено",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(
                        this,
                        "Ошибка при поиске: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }, 1000)
    }

    private fun setupBottomNavigation() {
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
        }
    }
}