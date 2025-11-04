package com.example.mobiledevelopmentapp1.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.data.model.Car
import com.example.mobiledevelopmentapp1.ui.activities.loaders.LoaderActivity
import com.example.mobiledevelopmentapp1.ui.adapters.CarAdapter

class HomepageActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var inputCarName: EditText
    private lateinit var carAdapter: CarAdapter

    private val mockCars = listOf(
        Car(1, "Mercedes Benz", "S 500 Sedan", 2500, "Бензин", "А/Т", R.drawable.ic_car_card),
        Car(2, "BMW", "X5", 4500, "Бензин", "А/Т",R.drawable.ic_bmw),
        Car(3, "Toyota", "Camry", 2000, "Бензин", "А/Т", R.drawable.ic_toyota_camry),
        Car(4, "Honda", "Civic", 1800, "Бензин", "МКП", R.drawable.civic),
        Car(5, "Audi", "A4", 4000, "Бензин", "А/Т", R.drawable.audi_a4)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_homepage)

        initViews()
        setupRecyclerView()
        setupClickListeners()
        loadCars()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewCars)
        inputCarName = findViewById(R.id.input_car_name)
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
        findViewById<ImageView>(R.id.ic_search_car).setOnClickListener {
            performSearch()
        }

        inputCarName.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch()
                true
            } else {
                false
            }
        }
    }

    private fun performSearch() {
        val searchQuery = inputCarName.text.toString().trim()
        if (searchQuery.isNotEmpty()) {
            val intent = Intent(this, LoaderActivity::class.java).apply {
                putExtra("search_query", searchQuery)
            }
            startActivity(intent)
        } else {
            Toast.makeText(this, "Введите марку автомобиля", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadCars() {
        carAdapter.updateCars(mockCars)
    }

    private fun setupBottomNavigation() {
        findViewById<ImageButton>(R.id.home_button).setOnClickListener {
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