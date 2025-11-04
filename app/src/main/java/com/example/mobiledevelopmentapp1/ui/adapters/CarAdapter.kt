package com.example.mobiledevelopmentapp1.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mobiledevelopmentapp1.R
import com.example.mobiledevelopmentapp1.data.model.Car

class CarAdapter(
    private var cars: List<Car> = emptyList(),
    private val onRentClick: (Car) -> Unit = {},
    private val onDetailsClick: (Car) -> Unit = {}
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    inner class CarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val carModel: TextView = itemView.findViewById(R.id.car_model)
        private val carBrand: TextView = itemView.findViewById(R.id.car_brand)
        private val priceDay: TextView = itemView.findViewById(R.id.price_day)
        private val transmission: TextView = itemView.findViewById(R.id.transmission)
        private val fuelType: TextView = itemView.findViewById(R.id.fuel_type)
        private val carImage: ImageView = itemView.findViewById(R.id.car_image)
        private val buttonRent: Button = itemView.findViewById(R.id.button_rent)
        private val buttonDetails: Button = itemView.findViewById(R.id.button_details)

        fun bind(car: Car) {
            carModel.text = car.model
            carBrand.text = car.brand
            priceDay.text = "${car.pricePerDay}"
            transmission.text = car.transmission
            fuelType.text = car.fuelType
            carImage.setImageResource(car.imageResId)

            buttonRent.setOnClickListener {
                onRentClick(car)
            }

            buttonDetails.setOnClickListener {
                onDetailsClick(car)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_car, parent, false)
        return CarViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        holder.bind(cars[position])
    }

    override fun getItemCount(): Int = cars.size

    fun updateCars(newCars: List<Car>) {
        cars = newCars
        notifyDataSetChanged()
    }
}