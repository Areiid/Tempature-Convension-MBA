package com.example.tempatureconversionapp

/**
 * Name: Anthony R.
 * Date: August 13, 2026
 * Description: Temperature Conversion Application
 */

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tempatureconversionapp.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConvert.setOnClickListener {
            convertTemperature()
        }
    }

    private fun convertTemperature() {
        val inputText = binding.etTemperature.text.toString()
        if (inputText.isEmpty()) {
            Toast.makeText(this, getString(R.string.invalid_input), Toast.LENGTH_SHORT).show()
            return
        }

        val inputVal = inputText.toDoubleOrNull()
        if (inputVal == null) {
            Toast.makeText(this, getString(R.string.invalid_input), Toast.LENGTH_SHORT).show()
            return
        }

        if (binding.rbFToC.isChecked) {
            // Fahrenheit to Celsius
            if (inputVal < -100 || inputVal > 250) {
                Toast.makeText(this, getString(R.string.out_of_range_f), Toast.LENGTH_SHORT).show()
                binding.tvResult.text = ""
            } else {
                val result = (inputVal - 32) * 5 / 9
                displayResult(result, "°C")
            }
        } else {
            // Celsius to Fahrenheit
            if (inputVal < -75 || inputVal > 125) {
                Toast.makeText(this, getString(R.string.out_of_range_c), Toast.LENGTH_SHORT).show()
                binding.tvResult.text = ""
            } else {
                val result = (inputVal * 9 / 5) + 32
                displayResult(result, "°F")
            }
        }
    }

    private fun displayResult(value: Double, unit: String) {
        val resultStr = String.format(Locale.getDefault(), "%.2f %s", value, unit)
        binding.tvResult.text = getString(R.string.result_prefix) + resultStr
    }
}