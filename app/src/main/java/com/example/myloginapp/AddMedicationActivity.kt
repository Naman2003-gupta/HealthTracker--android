package com.example.myloginapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myloginapp.data.model.Medication
import com.example.myloginapp.data.repository.MedicationRepository
import com.example.myloginapp.databinding.ActivityAddMedicationBinding

class AddMedicationActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAddMedicationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddMedicationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etMedName.text.toString()
            val dosage = binding.etDosage.text.toString()
            if (name.isNotEmpty() && dosage.isNotEmpty()) {
                val medication = Medication(name, dosage)
                MedicationRepository.addMedication(medication)
                
                Toast.makeText(this, "Medication $name saved!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
