package com.example.vitalsense

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.content.Intent
import android.widget.Button
import com.google.firebase.auth.FirebaseAuth
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // 1. Link Button 1 (Heart)
        val btnHeart = findViewById<Button>(R.id.btnGoToHeart)
        btnHeart.setOnClickListener {
            // "Intent" means "I intend to move to another page"
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // 2. Link Button 2 (BMI) - We will create this screen next!
        val btnBMI = findViewById<Button>(R.id.btnGoToBMI)
        btnBMI.setOnClickListener {
            val intent = Intent(this, BMIActivity::class.java)
            startActivity(intent)
        }

        // You can add the 3rd button later
        val btnTips = findViewById<Button>(R.id.btnGoToTips)
        btnTips.setOnClickListener {
            val intent = Intent(this, HealthTipsActivity::class.java)
            startActivity(intent)
        }

        // ... your existing code for Heart, BMI, Tips buttons ...

        // LOGOUT BUTTON LOGIC
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {

            // 1. Sign out of Firebase (The App)
            FirebaseAuth.getInstance().signOut()

            // 2. Sign out of Google (The Account Picker)
            // This ensures next time they login, they can choose a DIFFERENT account
            val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).build()
            val googleSignInClient = GoogleSignIn.getClient(this, gso)
            googleSignInClient.signOut().addOnCompleteListener {

                // 3. Go back to Login Screen
                val intent = Intent(this, LoginActivity::class.java)

                // Clear the back stack so they can't press "Back" to return to Dashboard
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

                startActivity(intent)
                finish()
            }
        }
    }
}