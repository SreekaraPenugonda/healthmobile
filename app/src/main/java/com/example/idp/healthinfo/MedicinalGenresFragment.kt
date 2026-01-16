package com.example.idp.healthinfo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.idp.databinding.FragmentMedicinalGenresBinding
import com.example.idp.healthinfo.data.MedicinalData
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MedicinalGenresFragment : Fragment() {

    private var _binding: FragmentMedicinalGenresBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMedicinalGenresBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = MedicinalGenresAdapter(MedicinalData.genres) { genre ->
            if (genre.medicines.isNotEmpty()) {
                val action = MedicinalGenresFragmentDirections.actionMedicinalGenresFragmentToMedicinesFragment(genre.medicines.toTypedArray())
                findNavController().navigate(action)
            } else {
                Toast.makeText(requireContext(), "No medicines available for this genre", Toast.LENGTH_SHORT).show()
            }
        }
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
