package com.example.myloginapp.data.model

data class Medication(
    val name: String,
    val dosage: String,
    val time: Long = System.currentTimeMillis()
)
