package com.example.vitalsense

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.os.Handler
import android.os.Looper

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Wait for 2500 milliseconds (2.5 seconds)
        Handler(Looper.getMainLooper()).postDelayed({

            // Go to Login Page
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Close Splash so user can't go back to it
            finish()

        }, 2500)
    }
}