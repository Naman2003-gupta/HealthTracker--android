package com.example.myloginapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Add New Medication Button
        val btnAddMedication = findViewById<android.widget.Button>(R.id.button4)
        btnAddMedication.setOnClickListener {
            val intent = android.content.Intent(this, AddMedicationActivity::class.java)
            startActivity(intent)
        }

        // Settings/Profile Icon
        val btnSettings = findViewById<android.widget.ImageView>(R.id.imageView4)
        btnSettings.setOnClickListener {
            val intent = android.content.Intent(this, MainActivity3::class.java)
            startActivity(intent)
        }

        // Test Button
        val btnTest = findViewById<android.widget.Button>(R.id.button3)
        btnTest.setOnClickListener {
            android.widget.Toast.makeText(this, "Button Clicked!", android.widget.Toast.LENGTH_SHORT).show()
        }

        // Refresh Button
        val btnRefresh = findViewById<android.widget.ImageButton>(R.id.imageButton2)
        btnRefresh.setOnClickListener {
            android.widget.Toast.makeText(this, "Refreshing...", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}