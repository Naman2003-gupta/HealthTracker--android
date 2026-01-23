package com.example.myloginapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myloginapp.data.model.Medication
import com.example.myloginapp.databinding.ItemMedicationBinding

class MedicationAdapter(
    private var medications: List<Medication>,
    private val onItemClick: ((Medication) -> Unit)? = null
) : RecyclerView.Adapter<MedicationAdapter.MedicationViewHolder>() {

    inner class MedicationViewHolder(val binding: ItemMedicationBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicationViewHolder {
        val binding = ItemMedicationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MedicationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MedicationViewHolder, position: Int) {
        val medication = medications[position]
        with(holder.binding) {
            tvMedName.text = medication.name
            tvDosage.text = medication.dosage
            tvContext.text = "After Dinner" // Placeholder text as per UI design for now
            
            // Handle clicks if needed
            root.setOnClickListener {
                onItemClick?.invoke(medication)
            }
        }
    }

    override fun getItemCount() = medications.size

    fun updateData(newMedications: List<Medication>) {
        medications = newMedications
        notifyDataSetChanged()
    }
}
