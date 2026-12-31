package com.arfi.katalogfilm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.arfi.katalogfilm.data.sampleFilms
import com.arfi.katalogfilm.navigation.EXTRA_FILM_ID
import com.arfi.katalogfilm.navigation.searchTrailer
import com.arfi.katalogfilm.navigation.shareFilm
import com.arfi.katalogfilm.ui.FilmSynopsisScreen
import com.arfi.katalogfilm.ui.theme.KatalogFilmTheme

/** Activity kedua. Dibuka dengan Intent eksplisit yang membawa ID film. */
class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Yang dikirim hanya ID, lalu data film dicari berdasarkan ID itu.
        val filmId = intent.getStringExtra(EXTRA_FILM_ID)
        val film = sampleFilms.firstOrNull { it.id == filmId }

        setContent {
            KatalogFilmTheme {
                Scaffold { innerPadding ->
                    FilmSynopsisScreen(
                        film = film,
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
