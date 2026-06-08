package com.example.pemrogramanmobilemodul3xml

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pemrogramanmobilemodul3xml.databinding.ItemFeaturedGameBinding

class FeaturedGameAdapter(
    private val listGame: List<Game>,
    private val onItemClick: (Game) -> Unit  // ← tambahkan ini
) : RecyclerView.Adapter<FeaturedGameAdapter.FeaturedViewHolder>() {

    class FeaturedViewHolder(val binding: ItemFeaturedGameBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeaturedViewHolder {
        val binding = ItemFeaturedGameBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FeaturedViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FeaturedViewHolder, position: Int) {
        val game = listGame[position]
        holder.binding.ivFeaturedImage.setImageResource(game.imageRes)
        holder.binding.tvFeaturedTitle.text = game.title
        holder.binding.tvFeaturedYear.text = game.year.toString()

        holder.itemView.setOnClickListener {
            onItemClick(game)  // ← serahkan ke Fragment/ViewModel
        }
    }

    override fun getItemCount() = listGame.size
}