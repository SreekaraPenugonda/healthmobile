package com.example.idp.healthinfo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.idp.databinding.FragmentDoctorInfoBinding
import com.example.idp.healthinfo.data.DoctorData
import com.google.android.material.chip.Chip
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DoctorInfoFragment : Fragment() {

    private var _binding: FragmentDoctorInfoBinding? = null
    private val binding get() = _binding!!

    private val selectedCategories = mutableSetOf<String>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDoctorInfoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupCategoryChips()

        binding.applyButton.setOnClickListener {
            filterDoctors()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun setupCategoryChips() {
        DoctorData.categories.forEach { category ->
            val chip = Chip(requireContext())
            chip.text = category.name
            chip.isCheckable = true
            chip.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    selectedCategories.add(category.name)
                } else {
                    selectedCategories.remove(category.name)
                }
            }
            binding.chipGroup.addView(chip)
        }
    }

    private fun filterDoctors() {
        val filteredDoctors = if (selectedCategories.isEmpty()) {
            DoctorData.doctors
        } else {
            DoctorData.doctors.filter { doctor ->
                doctor.categories.any { category -> selectedCategories.contains(category.name) }
            }
        }
        binding.recyclerView.adapter = DoctorAdapter(filteredDoctors)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
