package com.example.idp.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.idp.AboutUsActivity
import com.example.idp.HelpAndSupportActivity
import com.example.idp.R
import com.example.idp.databinding.FragmentProfileBinding
import com.example.idp.disclaimer.DisclaimerActivity
import com.example.idp.history.SymptomHistoryActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        binding.symptomHistoryButton.setOnClickListener {
            val intent = Intent(requireContext(), com.example.idp.history.SymptomHistoryActivity::class.java)
            startActivity(intent)
        }

        binding.disclaimersTextView.setOnClickListener {
            val intent = Intent(requireContext(), com.example.idp.disclaimer.DisclaimerActivity::class.java)
            startActivity(intent)
        }

        binding.helpSupportTextView.setOnClickListener {
            startActivity(Intent(requireContext(), HelpAndSupportActivity::class.java))
        }

        binding.aboutUsTextView.setOnClickListener {
            startActivity(Intent(requireContext(), AboutUsActivity::class.java))
        }

        binding.saveProfileButton.setOnClickListener {
            val name = binding.nameEditText.text.toString().trim()
            val age = binding.ageEditText.text.toString().trim()
            val gender = binding.genderEditText.text.toString().trim()
            val conditions = binding.conditionsEditText.text.toString().trim()

            if (name.isEmpty() || age.isEmpty() || gender.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.saveProfile(name, age.toInt(), gender, conditions)
                Toast.makeText(requireContext(), "Profile saved", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun observeViewModel() {
        viewModel.profile.observe(viewLifecycleOwner) { profile ->
            if (profile != null) {
                binding.nameEditText.setText(profile.name)
                binding.ageEditText.setText(profile.age.toString())
                binding.genderEditText.setText(profile.gender)
                binding.conditionsEditText.setText(profile.preExistingConditions)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
