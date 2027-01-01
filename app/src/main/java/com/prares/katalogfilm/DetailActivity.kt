package com.prares.katalogfilm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.prares.katalogfilm.data.FilmRepository
import com.prares.katalogfilm.data.local.FilmDatabase
import com.prares.katalogfilm.navigation.EXTRA_FILM_ID
import com.prares.katalogfilm.navigation.searchTrailer
import com.prares.katalogfilm.navigation.shareFilm
import com.prares.katalogfilm.ui.FilmSynopsisScreen
import com.prares.katalogfilm.ui.theme.KatalogFilmTheme
import com.prares.katalogfilm.viewmodel.FilmViewModel
import com.prares.katalogfilm.viewmodel.FilmViewModelFactory

/** Activity kedua. Dibuka dengan Intent eksplisit yang membawa ID film. */
class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Yang dikirim hanya ID, lalu data film dicari berdasarkan ID itu.
        val filmId = intent.getStringExtra(EXTRA_FILM_ID)
        val repository = FilmRepository(FilmDatabase.getInstance(applicationContext).filmDao())

        setContent {
            val viewModel: FilmViewModel = viewModel(factory = FilmViewModelFactory(repository))
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            KatalogFilmTheme {
                Scaffold { innerPadding ->
                    FilmSynopsisScreen(
                        film = state.films.firstOrNull { it.id == filmId },
                        isLoading = state.isLoading,
                        onBack = { finish() },
                        onSearchTrailer = { searchTrailer(this, it.title) },
                        onShare = { shareFilm(this, it) },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
