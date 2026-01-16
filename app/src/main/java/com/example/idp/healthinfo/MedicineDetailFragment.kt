package com.example.idp.healthinfo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.idp.databinding.FragmentMedicineDetailBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MedicineDetailFragment : Fragment() {

    private var _binding: FragmentMedicineDetailBinding? = null
    private val binding get() = _binding!!

    private val args: MedicineDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMedicineDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val medicine = args.medicine
        binding.medicineName.text = medicine.name
        binding.medicineDescription.text = medicine.description
        binding.medicineUses.text = medicine.uses
        binding.medicineHowToUse.text = medicine.howToUse
        binding.medicineWhenToUse.text = medicine.whenToUse
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
