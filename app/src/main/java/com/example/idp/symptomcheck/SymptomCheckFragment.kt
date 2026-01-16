package com.example.idp.symptomcheck

import android.content.Intent
import android.os.Bundle
import android.text.SpannableStringBuilder
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.text.bold
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.idp.databinding.FragmentSymptomCheckBinding
import com.example.idp.emergency.EmergencyActivity
import com.example.idp.history.HealthTimelineViewModel
import com.example.idp.logic.LanguageProvider
import com.example.idp.logic.SymptomCategorizer
import com.example.idp.model.SafetyTier
import com.example.idp.profile.ProfileRepository
import com.example.idp.symptominput.SymptomInputViewModel
import com.google.android.material.chip.Chip
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SymptomCheckFragment : Fragment() {

    private var _binding: FragmentSymptomCheckBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SymptomInputViewModel by viewModels()
    private val healthTimelineViewModel: HealthTimelineViewModel by viewModels()
    @Inject lateinit var languageProvider: LanguageProvider
    @Inject lateinit var symptomCategorizer: SymptomCategorizer
    @Inject lateinit var profileRepository: ProfileRepository

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSymptomCheckBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            symptomCategorizer.allSymptoms
        )
        binding.symptomEditText.setAdapter(adapter)

        binding.submitSymptomsButton.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                val profile = profileRepository.getProfile()
                val ageGroup = when {
                    profile == null -> "Adult"
                    profile.age < 18 -> "Child"
                    profile.age > 65 -> "Senior"
                    else -> "Adult"
                }

                val symptoms = StringBuilder()
                val freeTextSymptom = binding.symptomEditText.text.toString().trim()
                if (freeTextSymptom.isNotEmpty()) {
                    symptoms.append(freeTextSymptom)
                }

                for (i in 0 until binding.symptomChipGroup.childCount) {
                    val chip = binding.symptomChipGroup.getChildAt(i) as Chip
                    if (chip.isChecked) {
                        if (symptoms.isNotEmpty()) {
                            symptoms.append(", ")
                        }
                        symptoms.append(chip.text)
                    }
                }

                val selectedSeverityId = binding.severityRadioGroup.checkedRadioButtonId
                val selectedDurationId = binding.durationRadioGroup.checkedRadioButtonId

                if (symptoms.isEmpty()) {
                    Toast.makeText(
                        requireContext(),
                        "Please enter or select at least one symptom",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (selectedSeverityId == -1) {
                    Toast.makeText(requireContext(), "Please select a severity", Toast.LENGTH_SHORT).show()
                } else if (selectedDurationId == -1) {
                    Toast.makeText(requireContext(), "Please select a duration", Toast.LENGTH_SHORT).show()
                } else {
                    val severity = (view?.findViewById<RadioButton>(selectedSeverityId))?.text.toString()
                    val duration = (view?.findViewById<RadioButton>(selectedDurationId))?.text.toString()
                    val notes = binding.notesEditText.text.toString().trim()
                    val disease = binding.diseaseEditText.text.toString().trim()
                    healthTimelineViewModel.checkForSimilarSymptoms(symptoms.toString())
                    viewModel.processSymptoms(
                        ageGroup,
                        symptoms.toString(),
                        severity,
                        duration,
                        notes,
                        disease,
                        profile?.preExistingConditions ?: ""
                    )
                }
            }
        }
    }

    private fun observeViewModel() {
        viewModel.categorizationResult.observe(viewLifecycleOwner) { result ->
            if (result.isNotEmpty()) {
                val action = SymptomCheckFragmentDirections.actionSymptomCheckFragmentToResultsFragment(result.toTypedArray())
                findNavController().navigate(action)
            }
        }

        viewModel.engineResult.observe(viewLifecycleOwner) { result ->
            when (result.safetyTier) {
                SafetyTier.CRITICAL -> {
                    val intent = Intent(requireContext(), EmergencyActivity::class.java)
                    startActivity(intent)
                    requireActivity().finish()
                }
                SafetyTier.WARNING -> {
                    val message = SpannableStringBuilder()
                    message.bold { append("Explanation:\n") }
                    message.append(result.explanation ?: "")
                    message.append("\n\n")
                    message.bold { append("Temporary Self-Care:\n") }
                    message.append(result.temporarySolution ?: "")

                    AlertDialog.Builder(requireContext())
                        .setTitle(languageProvider.getTitleFor(result.safetyTier))
                        .setMessage(message)
                        .setPositiveButton("I Understand", null)
                        .show()
                }
                SafetyTier.MILD -> {
                    if (result.followupQuestion != null) {
                        val input = EditText(requireContext())
                        AlertDialog.Builder(requireContext())
                            .setTitle("Follow-up Question")
                            .setMessage(result.followupQuestion)
                            .setView(input)
                            .setPositiveButton("Submit") { _, _ ->
                                val answer = input.text.toString()
                                // Re-process with the new information
                            }
                            .show()
                    }
                }
            }
        }

        healthTimelineViewModel.similarSymptoms.observe(viewLifecycleOwner) { similarSymptoms ->
            if (similarSymptoms.isNotEmpty()) {
                Toast.makeText(requireContext(), "It looks like you\'ve reported similar symptoms before.", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}