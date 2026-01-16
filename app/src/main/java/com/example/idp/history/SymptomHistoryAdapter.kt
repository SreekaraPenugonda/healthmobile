package com.example.idp.history

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.idp.R
import com.example.idp.database.SymptomRecord
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SymptomHistoryAdapter : ListAdapter<SymptomRecord, SymptomHistoryAdapter.SymptomViewHolder>(SymptomDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SymptomViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_symptom_record, parent, false)
        return SymptomViewHolder(view)
    }

    override fun onBindViewHolder(holder: SymptomViewHolder, position: Int) {
        val record = getItem(position)
        holder.bind(record)
    }

    class SymptomViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val dateTextView: TextView = itemView.findViewById(R.id.dateTextView)
        private val symptomsTextView: TextView = itemView.findViewById(R.id.symptomsTextView)
        private val categoriesTextView: TextView = itemView.findViewById(R.id.categoriesTextView)
        private val notesTextView: TextView = itemView.findViewById(R.id.notesTextView)
        private val diseaseTextView: TextView = itemView.findViewById(R.id.diseaseTextView)

        fun bind(record: SymptomRecord) {
            dateTextView.text = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(record.timestamp))
            symptomsTextView.text = record.symptoms
            categoriesTextView.text = record.categories
            notesTextView.text = record.notes
            notesTextView.isVisible = record.notes.isNotBlank()
            diseaseTextView.text = record.disease
            diseaseTextView.isVisible = record.disease.isNotBlank()
        }
    }
}

class SymptomDiffCallback : DiffUtil.ItemCallback<SymptomRecord>() {
    override fun areItemsTheSame(oldItem: SymptomRecord, newItem: SymptomRecord): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: SymptomRecord, newItem: SymptomRecord): Boolean {
        return oldItem == newItem
    }
}