package com.example.idp.healthinfo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.idp.databinding.ItemMedicineBinding
import com.example.idp.healthinfo.data.Medicine

class MedicinesAdapter(
    private val medicines: List<Medicine>,
    private val onMedicineClick: (Medicine) -> Unit
) : RecyclerView.Adapter<MedicinesAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMedicineBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val medicine = medicines[position]
        holder.bind(medicine)
        holder.itemView.setOnClickListener { onMedicineClick(medicine) }
    }

    override fun getItemCount() = medicines.size

    class ViewHolder(private val binding: ItemMedicineBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(medicine: Medicine) {
            binding.medicineName.text = medicine.name
        }
    }
}
