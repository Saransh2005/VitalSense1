package com.example.vitalsense

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Link the Design to the Code
        // We find the views by the IDs we gave them in the XML file
        val etAge = findViewById<EditText>(R.id.etAge)
        val etHeartRate = findViewById<EditText>(R.id.etHeartRate)
        val btnPredict = findViewById<Button>(R.id.btnPredict)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // 2. Listen for the Button Click
        btnPredict.setOnClickListener {
            // Get the text from the input boxes
            val ageText = etAge.text.toString()
            val heartRateText = etHeartRate.text.toString()

            // Check if the user actually typed something
            if (ageText.isNotEmpty() && heartRateText.isNotEmpty()) {

                // Convert text to numbers (Double allows decimals)
                val age = ageText.toDouble()
                val heartRate = heartRateText.toDouble()

                // ---------------------------------------------------------
                // 3. THE "AI MODEL" (The Formula)
                // ---------------------------------------------------------
                // Imagine our Python analysis said:
                // "Age matters a lot (0.5 importance)" and "Heart Rate matters a little (0.1 importance)"
                // Any score over 50 is "High Risk".

                val riskScore = (age * 1.25) + (heartRate * 0.65) - 80.5

                // 4. Show the Result based on the score
                if (riskScore > 40) {
                    tvResult.text = "Result: High Risk (Score: $riskScore)"
                    tvResult.setTextColor(android.graphics.Color.RED)
                } else {
                    tvResult.text = "Result: Low Risk (Score: $riskScore)"
                    tvResult.setTextColor(android.graphics.Color.GREEN)
                }

            } else {
                // If inputs are empty, show a small pop-up message
                Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            }
        }
    }
}