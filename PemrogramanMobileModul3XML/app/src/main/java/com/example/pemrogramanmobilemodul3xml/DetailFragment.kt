package com.example.pemrogramanmobilemodul3xml

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.pemrogramanmobilemodul3xml.databinding.FragmentDetailBinding
import timber.log.Timber

class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val gameId = arguments?.getInt("gameId") ?: 0
        val game = DataSource.getGames().find { it.id == gameId }

        game?.let {
            Timber.d("Data game dipilih ditampilkan di Detail: ${it.title}, Genre: ${it.genre}, Developer: ${it.developer}")
            binding.tvDetailTitle.text = it.title
            binding.tvDetailYear.text = it.year.toString()
            binding.tvDetailGenre.text = it.genre
            binding.tvDetailPlatform.text = it.platform
            binding.tvDetailDeveloper.text = it.developer
            binding.tvDetailDescription.text = it.description
            binding.ivDetailImage.setImageResource(it.imageRes)
        }
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}