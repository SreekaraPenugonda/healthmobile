package com.example.idp.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.idp.AboutUsActivity
import com.example.idp.HelpAndSupportActivity
import com.example.idp.R
import com.example.idp.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val quotes by lazy { listOf(
        getString(R.string.home_quote_1),
        getString(R.string.home_quote_2),
        getString(R.string.home_quote_3)
    )}

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        setupAnimations()
    }

    private fun setupUI() {
        setGreeting()

        binding.symptomCheckCard.setOnClickListener {
            findNavController().navigate(R.id.symptomCheckFragment)
        }

        binding.healthInfoCard.setOnClickListener {
            findNavController().navigate(R.id.health_info_nav)
        }

        binding.profileCard.setOnClickListener {
            findNavController().navigate(R.id.profileFragment)
        }

        // Setup quotes in ViewFlipper
        quotes.forEach { quote ->
            val textView = LayoutInflater.from(requireContext()).inflate(R.layout.item_quote, binding.quoteFlipper, false) as TextView
            textView.text = quote
            binding.quoteFlipper.addView(textView)
        }
        binding.quoteFlipper.startFlipping()
    }

    private fun setupAnimations() {
        // Greeting animation
        val fadeIn = AnimationUtils.loadAnimation(requireContext(), android.R.anim.fade_in)
        binding.greetingTextView.startAnimation(fadeIn)
    }

    private fun setGreeting() {
        val calendar = Calendar.getInstance()
        val greeting = when (calendar.get(Calendar.HOUR_OF_DAY)) {
            in 0..11 -> getString(R.string.home_greeting_morning)
            in 12..16 -> getString(R.string.home_greeting_afternoon)
            in 17..23 -> getString(R.string.home_greeting_evening)
            else -> getString(R.string.home_greeting_default)
        }
        binding.greetingTextView.text = greeting
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
