package com.example.idp.healthinfo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.idp.R
import com.example.idp.databinding.FragmentHealthInfoBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HealthInfoFragment : Fragment() {

    private var _binding: FragmentHealthInfoBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHealthInfoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.medicinalInfoCard.setOnClickListener {
            findNavController().navigate(R.id.action_healthInfoFragment_to_medicinalGenresFragment)
        }

        binding.doctorInfoCard.setOnClickListener {
            findNavController().navigate(R.id.action_healthInfoFragment_to_doctorInfoFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
