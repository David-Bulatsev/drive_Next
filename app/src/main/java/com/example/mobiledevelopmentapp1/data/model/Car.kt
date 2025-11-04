package com.example.mobiledevelopmentapp1.data.model

data class Car(
    val id: Int,
    val brand: String,
    val model: String,
    val pricePerDay: Int,
    val fuelType: String,
    val transmission: String,
    val imageResId: Int
)