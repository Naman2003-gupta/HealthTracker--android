package com.example.myloginapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Add Medication Button
        findViewById<android.widget.Button>(R.id.button).setOnClickListener {
            val intent = android.content.Intent(this, AddMedicationActivity::class.java)
            startActivity(intent)
        }

        // History Button
        findViewById<android.widget.Button>(R.id.button2).setOnClickListener {
            val intent = android.content.Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }

        // Logout Button
        findViewById<android.widget.Button>(R.id.button5).setOnClickListener {
            finishAffinity() // Close all activities
        }

        // Image Buttons (Toasts)
        findViewById<android.widget.ImageButton>(R.id.imageButton).setOnClickListener {
            android.widget.Toast.makeText(this, "Settings clicked", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}