package com.example.pemrogramanmobilemodul3xml

import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pemrogramanmobilemodul3xml.databinding.FragmentListBinding
import kotlinx.coroutines.launch
import timber.log.Timber

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!


    private val viewModel: GameViewModel by viewModels {
        GameViewModelFactory("Game List Screen")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerViews()
        observeViewModel()
    }

    private fun setupRecyclerViews() {
        val featuredAdapter = FeaturedGameAdapter(
            listGame = DataSource.getGames().take(3),
            onItemClick = { game ->
                viewModel.onDetailClicked(game)
            }
        )
        binding.rvFeatured.layoutManager = LinearLayoutManager(
            requireContext(), LinearLayoutManager.HORIZONTAL, false
        )
        binding.rvFeatured.adapter = featuredAdapter
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    viewModel.games.collect { games ->
                        val gameAdapter = GameAdapter(
                            listGame = games,
                            onDetailClick = { game -> viewModel.onDetailClicked(game) },
                            onSiteClick = { game -> viewModel.onExplicitIntentClicked(game) }
                        )
                        val layoutManager = if (resources.configuration.orientation
                            == Configuration.ORIENTATION_LANDSCAPE
                        ) {
                            GridLayoutManager(requireContext(), 2)
                        } else {
                            LinearLayoutManager(requireContext())
                        }
                        binding.rvGames.layoutManager = layoutManager
                        binding.rvGames.adapter = gameAdapter
                    }
                }

                // Observe event navigasi ke Detail
                launch {
                    viewModel.navigateToDetail.collect { gameId ->
                        if (gameId != null) {
                            Timber.d("Navigasi ke Detail | Game ID: $gameId")
                            val bundle = Bundle().apply { putInt("gameId", gameId) }
                            findNavController().navigate(
                                R.id.action_listFragment_to_detailFragment, bundle
                            )
                            viewModel.onNavigationDone()
                        }
                    }
                }

                launch {
                    viewModel.openUrl.collect { url ->
                        if (url != null) {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                            intent.setPackage("com.android.chrome")
                            if (intent.resolveActivity(requireContext().packageManager) != null) {
                                startActivity(intent)
                            } else {
                                intent.setPackage(null)
                                startActivity(intent)
                            }
                            viewModel.onUrlOpened()
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}