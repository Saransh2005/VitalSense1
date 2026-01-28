package com.example.vitalsense

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class BMIActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bmiactivity)

        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val btnCalc = findViewById<Button>(R.id.btnCalculateBMI)
        val tvResult = findViewById<TextView>(R.id.tvBMIResult)

        btnCalc.setOnClickListener {
            val wText = etWeight.text.toString()
            val hText = etHeight.text.toString()

            if (wText.isNotEmpty() && hText.isNotEmpty()) {
                val weight = wText.toDouble()
                val height = hText.toDouble()

                // BMI Formula: Weight / (Height * Height)
                val bmi = weight / (height * height)

                tvResult.text = String.format("Your BMI: %.2f", bmi)
            }
        }
    }
}