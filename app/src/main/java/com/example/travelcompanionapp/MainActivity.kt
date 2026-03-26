package com.example.travelcompanionapp

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerCategory: Spinner
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var inputValue: EditText
    private lateinit var btnConvert: Button
    private lateinit var resultText: TextView

    private lateinit var categoryIcon: TextView
    private lateinit var fromIcon: TextView
    private lateinit var toIcon: TextView

    private val categories = arrayOf("Currency", "Fuel Efficiency & Distance", "Temperature")
    private val currencyUnits = arrayOf("USD", "AUD", "EUR", "JPY", "GBP")
    private val fuelUnits = arrayOf("mpg", "km/L", "gallon", "liter", "nautical mile", "km")
    private val temperatureUnits = arrayOf("Celsius", "Fahrenheit", "Kelvin")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerCategory = findViewById(R.id.spinnerCategory)
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        inputValue = findViewById(R.id.inputValue)
        btnConvert = findViewById(R.id.btnConvert)
        resultText = findViewById(R.id.resultText)

        categoryIcon = findViewById(R.id.categoryIcon)
        fromIcon = findViewById(R.id.fromIcon)
        toIcon = findViewById(R.id.toIcon)

        val categoryAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categories
        )
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = categoryAdapter

        spinnerCategory.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                updateUnits(position)
                updateCategoryIcon(categories[position])
                updateUnitIcons()
                resultText.text = "Result will appear here"
                inputValue.text.clear()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerFrom.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                updateUnitIcons()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerTo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                updateUnitIcons()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        updateUnits(0)
        updateCategoryIcon(categories[0])
        updateUnitIcons()

        btnConvert.setOnClickListener {
            convertValue()
        }
    }

    private fun updateUnits(position: Int) {
        val units = when (position) {
            0 -> currencyUnits
            1 -> fuelUnits
            else -> temperatureUnits
        }

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            units
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter
    }

    private fun updateCategoryIcon(category: String) {
        categoryIcon.text = when (category) {
            "Currency" -> "💱"
            "Fuel Efficiency & Distance" -> "⛽"
            "Temperature" -> "🌡️"
            else -> "📌"
        }
    }

    private fun updateUnitIcons() {
        val from = spinnerFrom.selectedItem?.toString() ?: return
        val to = spinnerTo.selectedItem?.toString() ?: return

        fromIcon.text = getUnitIcon(from)
        toIcon.text = getUnitIcon(to)
    }

    private fun getUnitIcon(unit: String): String {
        return when (unit) {
            "USD" -> "🇺🇸"
            "AUD" -> "🇦🇺"
            "EUR" -> "🇪🇺"
            "JPY" -> "🇯🇵"
            "GBP" -> "🇬🇧"

            "mpg" -> "⛽"
            "km/L" -> "🛣️"
            "gallon" -> "🛢️"
            "liter" -> "💧"
            "nautical mile" -> "⚓"
            "km" -> "📍"

            "Celsius" -> "🌡️"
            "Fahrenheit" -> "🔥"
            "Kelvin" -> "❄️"

            else -> "📌"
        }
    }

    private fun convertValue() {
        val input = inputValue.text.toString().trim()

        if (input.isEmpty() || input == "-" || input == "." || input == "-.") {
            resultText.text = "Please enter a valid value"
            Toast.makeText(this, "Please enter a valid value", Toast.LENGTH_SHORT).show()
            return
        }

        val value = input.toDoubleOrNull()
        if (value == null) {
            resultText.text = "Please enter a valid number"
            Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show()
            return
        }

        val category = spinnerCategory.selectedItem.toString()
        val from = spinnerFrom.selectedItem.toString()
        val to = spinnerTo.selectedItem.toString()

        if (from == to) {
            resultText.text = "Same unit selected. Result: %.2f".format(value)
            return
        }

        if (category == "Currency" && value < 0) {
            resultText.text = "Currency cannot be negative"
            Toast.makeText(this, "Currency cannot be negative", Toast.LENGTH_SHORT).show()
            return
        }

        if (category == "Fuel Efficiency & Distance" && value < 0) {
            resultText.text = "Fuel cannot be negative"
            Toast.makeText(this, "Fuel cannot be negative", Toast.LENGTH_SHORT).show()
            return
        }

        val result = when (category) {
            "Currency" -> convertCurrency(value, from, to)
            "Fuel Efficiency & Distance" -> convertFuel(value, from, to)
            "Temperature" -> convertTemperature(value, from, to)
            else -> value
        }

        resultText.text = "Result: %.2f".format(result)
    }

    private fun convertCurrency(value: Double, from: String, to: String): Double {
        val usdValue = when (from) {
            "USD" -> value
            "AUD" -> value / 1.55
            "EUR" -> value / 0.92
            "JPY" -> value / 148.50
            "GBP" -> value / 0.78
            else -> value
        }

        return when (to) {
            "USD" -> usdValue
            "AUD" -> usdValue * 1.55
            "EUR" -> usdValue * 0.92
            "JPY" -> usdValue * 148.50
            "GBP" -> usdValue * 0.78
            else -> usdValue
        }
    }

    private fun convertFuel(value: Double, from: String, to: String): Double {
        if (from == "mpg" && to == "km/L") return value * 0.425
        if (from == "km/L" && to == "mpg") return value / 0.425
        if (from == "gallon" && to == "liter") return value * 3.785
        if (from == "liter" && to == "gallon") return value / 3.785
        if (from == "nautical mile" && to == "km") return value * 1.852
        if (from == "km" && to == "nautical mile") return value / 1.852
        return value
    }

    private fun convertTemperature(value: Double, from: String, to: String): Double {
        if (from == "Celsius" && to == "Fahrenheit") return (value * 1.8) + 32
        if (from == "Fahrenheit" && to == "Celsius") return (value - 32) / 1.8
        if (from == "Celsius" && to == "Kelvin") return value + 273.15
        if (from == "Kelvin" && to == "Celsius") return value - 273.15
        if (from == "Fahrenheit" && to == "Kelvin") return ((value - 32) / 1.8) + 273.15
        if (from == "Kelvin" && to == "Fahrenheit") return ((value - 273.15) * 1.8) + 32
        return value
    }
}