package com.example.idp.results

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.idp.databinding.FragmentResultsBinding
import dagger.hilt.android.AndroidEntryPoint
import java.net.URLEncoder

@AndroidEntryPoint
class ResultsFragment : Fragment() {

    private var _binding: FragmentResultsBinding? = null
    private val binding get() = _binding!!

    private val args: ResultsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categorizationResult = args.categorizationResult

        if (categorizationResult.isNotEmpty()) {
            val primaryResult = categorizationResult.maxByOrNull { it.confidence }
            val resultsText = categorizationResult.joinToString("\n") { result ->
                val confidenceText = when {
                    result.confidence >= 0.75 -> "(High Confidence)"
                    result.confidence >= 0.5 -> "(Medium Confidence)"
                    else -> "(Low Confidence)"
                }
                "- ${result.category} $confidenceText"
            }
            binding.resultsTextView.text = resultsText

            binding.learnMoreButton.setOnClickListener {
                primaryResult?.let {
                    val searchTerm = URLEncoder.encode(it.category, "UTF-8")
                    val url = "https://www.mayoclinic.org/search/search-results?q=$searchTerm"
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    startActivity(intent)
                }
            }
        } else {
            binding.resultsTextView.text = "- No results found."
            binding.learnMoreButton.visibility = View.GONE // Hide button if no results
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}