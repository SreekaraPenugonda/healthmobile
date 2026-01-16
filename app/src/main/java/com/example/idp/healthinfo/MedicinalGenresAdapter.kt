package com.example.idp.healthinfo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.idp.databinding.ItemGenreBinding
import com.example.idp.healthinfo.data.MedicinalGenre

class MedicinalGenresAdapter(
    private val genres: List<MedicinalGenre>,
    private val onGenreClick: (MedicinalGenre) -> Unit
) : RecyclerView.Adapter<MedicinalGenresAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemGenreBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val genre = genres[position]
        holder.bind(genre)
        holder.itemView.setOnClickListener { onGenreClick(genre) }
    }

    override fun getItemCount() = genres.size

    class ViewHolder(private val binding: ItemGenreBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(genre: MedicinalGenre) {
            binding.genreName.text = genre.name
        }
    }
}
