package com.example.idp.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.idp.databinding.FragmentSymptomHistoryBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SymptomHistoryFragment : Fragment() {

    private var _binding: FragmentSymptomHistoryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SymptomHistoryViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSymptomHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = SymptomHistoryAdapter()
        binding.historyRecyclerView.adapter = adapter
        binding.historyRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.allRecords.observe(viewLifecycleOwner) { records ->
            records?.let { adapter.submitList(it) }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}