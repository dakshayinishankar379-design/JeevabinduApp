package com.example.sahanasub.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.sahanasub.R
import com.example.sahanasub.databinding.FragmentRegistryBinding

class RegistryFragment : Fragment() {

    private var _binding: FragmentRegistryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegistryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString()
            if (name.isNotEmpty()) {
                // In a real app, save to Database/Preferences
                Toast.makeText(context, "Verifying OTP...", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_registryFragment_to_homeFragment)
            } else {
                binding.etName.error = "Name required"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
