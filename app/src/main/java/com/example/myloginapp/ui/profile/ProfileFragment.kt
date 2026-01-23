package com.example.myloginapp.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.myloginapp.AddMedicationActivity
import com.example.myloginapp.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Add Medication Click
        binding.optAddMedication.setOnClickListener {
            // Navigate to AddMedicationActivity
             val intent = Intent(requireContext(), AddMedicationActivity::class.java)
             startActivity(intent)
        }

        // History Click
        binding.optHistory.setOnClickListener {
            // Ideally navigate to History Fragment via BottomNav
            // For now just show toast or we can try to switch tab if we have access to parent activity
            Toast.makeText(requireContext(), "Go into History Tab", Toast.LENGTH_SHORT).show()
        }
        
        // Logout
        binding.btnLogout.setOnClickListener {
            Toast.makeText(requireContext(), "Logged Out", Toast.LENGTH_SHORT).show()
            // Implement logout logic here
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
