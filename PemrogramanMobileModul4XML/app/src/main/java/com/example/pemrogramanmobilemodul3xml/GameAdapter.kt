package com.example.pemrogramanmobilemodul3xml

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pemrogramanmobilemodul3xml.databinding.ItemGameBinding

class GameAdapter(
    val listGame: List<Game>,
    private val onDetailClick: (Game) -> Unit,
    private val onSiteClick: (Game) -> Unit
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    class GameViewHolder(binding: ItemGameBinding) : RecyclerView.ViewHolder(binding.root) {
        val ivGameImage = binding.ivGameImage
        val tvTitle = binding.tvTitle
        val tvYear = binding.tvYear
        val tvGenre = binding.tvGenre
        val tvPlatform = binding.tvPlatform
        val tvDescription = binding.tvDescription
        val btnSite = binding.btnSite
        val btnDetail = binding.btnDetail
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = listGame[position]
        holder.ivGameImage.setImageResource(game.imageRes)
        holder.tvTitle.text = game.title
        holder.tvYear.text = game.year.toString()
        holder.tvGenre.text = game.genre
        holder.tvPlatform.text = game.platform
        holder.tvDescription.text = game.description

        holder.btnSite.setOnClickListener {
            onSiteClick(game)
        }
        holder.btnDetail.setOnClickListener {
            onDetailClick(game)
        }
    }

    override fun getItemCount() = listGame.size
}