package com.example.mobiledevelopmentapp1.ui.activities.loaders

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.ui.activities.SearchResultActivity

class LoaderActivity : AppCompatActivity() {

    companion object {
        private const val LOADER_DELAY = 2000L
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_loader)

        val searchQuery = intent.getStringExtra("search_query") ?: ""

        Handler(Looper.getMainLooper()).postDelayed({
            navigateToSearchResults(searchQuery)
        }, LOADER_DELAY)
    }

    private fun navigateToSearchResults(searchQuery: String) {
        val intent = Intent(this, SearchResultActivity::class.java).apply {
            putExtra("search_query", searchQuery)
        }
        startActivity(intent)
        finish()
    }
}