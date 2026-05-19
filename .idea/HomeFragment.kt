package com.example.sahanasub.fragments

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sahanasub.adapter.EmergencyAdapter
import com.example.sahanasub.databinding.FragmentHomeBinding
import com.example.sahanasub.model.EmergencyPost

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: EmergencyAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emergencies = mutableListOf(
            EmergencyPost("1", "O-", "City Hospital", "Town Center"),
            EmergencyPost("2", "B+", "Red Cross", "North Panchayat"),
            EmergencyPost("3", "A+", "Grace Clinic", "South Town")
        )

        adapter = EmergencyAdapter(emergencies)
        binding.rvEmergencies.layoutManager = LinearLayoutManager(context)
        binding.rvEmergencies.adapter = adapter

        // Simulated Alert within 5 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            if (isAdded) {
                showEmergencyDialog()
            }
        }, 3000)
    }

    private fun showEmergencyDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("BLOOD ALERT!")
            .setMessage("Urgent O+ needed at District Hospital NOW!")
            .setPositiveButton("Acknowledge") { dialog, _ -> dialog.dismiss() }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
