package com.prares.katalogfilm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prares.katalogfilm.model.Film
import com.prares.katalogfilm.ui.components.FilmPoster

/** Isi DetailActivity: poster besar, sinopsis lengkap, dan dua Intent implisit. */
@Composable
fun FilmSynopsisScreen(
    film: Film?,
    isLoading: Boolean,
    onBack: () -> Unit,
    onSearchTrailer: (Film) -> Unit,
    onShare: (Film) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Kembali") }
        if (film == null) {
            Text(if (isLoading) "Memuat film..." else "Film tidak ditemukan.")
        } else {
            FilmPoster(
                film = film,
                modifier = Modifier
                    .size(width = 220.dp, height = 330.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Text(film.title, style = MaterialTheme.typography.headlineSmall)
            Text("${film.genre}, ${film.durationMinutes} menit, ${film.year}")
            Text(film.synopsis, style = MaterialTheme.typography.bodyLarge)
            Button(onClick = { onSearchTrailer(film) }, modifier = Modifier.fillMaxWidth()) {
                Text("Cari Trailer")
            }
            OutlinedButton(onClick = { onShare(film) }, modifier = Modifier.fillMaxWidth()) {
                Text("Bagikan")
            }
        }
    }
}
