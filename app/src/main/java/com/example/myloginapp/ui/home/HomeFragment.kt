package com.example.myloginapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myloginapp.data.repository.MedicationRepository
import com.example.myloginapp.databinding.FragmentHomeBinding
import com.example.myloginapp.ui.adapter.MedicationAdapter

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: MedicationAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        loadData()
        
        // Settings/Profile button click
        binding.btnSettings.setOnClickListener {
             // Ideally Navigate to Profile Tab
        }
        
        // Add Medication button click
        binding.btnAdd.setOnClickListener {
             val intent = android.content.Intent(requireContext(), com.example.myloginapp.AddMedicationActivity::class.java)
             startActivity(intent)
        }
    }
    
    override fun onResume() {
        super.onResume()
        loadData() // Refresh data when returning logic
    }

    private fun setupRecyclerView() {
        adapter = MedicationAdapter(emptyList())
        binding.rvMedications.adapter = adapter
        binding.rvMedications.layoutManager = LinearLayoutManager(context)
    }

    private fun loadData() {
        val data = MedicationRepository.getMedications()
        adapter.updateData(data)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
