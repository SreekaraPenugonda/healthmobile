package com.example.idp.history

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.idp.R
import com.example.idp.database.SymptomRecord
import com.example.idp.databinding.ActivitySymptomHistoryBinding
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@AndroidEntryPoint
class SymptomHistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySymptomHistoryBinding
    private val viewModel: SymptomHistoryViewModel by viewModels()
    private var latestRecord: SymptomRecord? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySymptomHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = SymptomHistoryAdapter()
        binding.historyRecyclerView.adapter = adapter
        binding.historyRecyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.allRecords.observe(this) { records ->
            adapter.submitList(records)
            latestRecord = records.firstOrNull()
        }

        binding.prepareForDoctorButton.setOnClickListener {
            latestRecord?.let { record ->
                val summary = createSummary(record)
                shareSummary(summary)
            }
        }
    }

    private fun createSummary(record: SymptomRecord): String {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(record.timestamp))
        return "Symptom Report on $date:\n"
            .plus("Symptoms: ${record.symptoms}\n")
            .plus("Severity: ${record.severity}\n")
            .plus("Duration: ${record.duration}\n")
            .plus("Categories: ${record.categories}\n")
            .plus("Suspected Disease: ${record.disease}\n")
            .plus("Notes: ${record.notes}")
    }

    private fun shareSummary(summary: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Symptom Summary")
            putExtra(Intent.EXTRA_TEXT, summary)
        }
        startActivity(Intent.createChooser(intent, "Share Symptom Summary"))
    }
}
