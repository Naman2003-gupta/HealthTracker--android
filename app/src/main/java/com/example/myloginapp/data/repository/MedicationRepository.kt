package com.example.myloginapp.data.repository

import com.example.myloginapp.data.model.Medication

object MedicationRepository {
    private val medications = mutableListOf<Medication>()

    fun addMedication(medication: Medication) {
        medications.add(medication)
    }

    fun getMedications(): List<Medication> {
        return medications.toList()
    }
}
