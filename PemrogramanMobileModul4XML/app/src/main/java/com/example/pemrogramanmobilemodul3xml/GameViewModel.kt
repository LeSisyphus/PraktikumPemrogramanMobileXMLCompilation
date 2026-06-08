package com.example.pemrogramanmobilemodul3xml

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import timber.log.Timber

class GameViewModel(private val screenTitle: String) : ViewModel() {

    private val _games = MutableStateFlow<List<Game>>(emptyList())
    val games: StateFlow<List<Game>> = _games

    private val _navigateToDetail = MutableStateFlow<Int?>(null)
    val navigateToDetail: StateFlow<Int?> = _navigateToDetail

    private val _openUrl = MutableStateFlow<String?>(null)
    val openUrl: StateFlow<String?> = _openUrl

    init {
        loadGames()
    }

    private fun loadGames() {
        val data = DataSource.getGames()
        _games.value = data
        data.forEach { game ->
            Timber.d("Item masuk ke list: ${game.title} | Screen: $screenTitle")
        }
    }

    fun onDetailClicked(game: Game) {
        Timber.d("Tombol Detail ditekan | Game: ${game.title}, ID: ${game.id}")
        _navigateToDetail.value = game.id
    }

    fun onExplicitIntentClicked(game: Game) {
        Timber.d("Tombol Explicit Intent (Site) ditekan | Game: ${game.title}, URL: ${game.officialUrl}")
        _openUrl.value = game.officialUrl
    }

    fun onNavigationDone() {
        _navigateToDetail.value = null
    }

    fun onUrlOpened() {
        _openUrl.value = null
    }
}