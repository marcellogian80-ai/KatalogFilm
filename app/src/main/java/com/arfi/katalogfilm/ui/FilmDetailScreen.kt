package com.arfi.katalogfilm.ui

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arfi.katalogfilm.model.Film
import com.arfi.katalogfilm.ui.components.FilmPoster

/** Ringkasan film di dalam NavHost. Film dicari dari ID yang dikirim lewat route. */
@Composable
fun FilmDetailScreen(
    film: Film?,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onOpenSynopsis: (String) -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Kembali") }
        if (film == null) {
            Text("Film tidak ditemukan.")
        } else {
            FilmPoster(film, modifier = Modifier.size(width = 160.dp, height = 240.dp))
            Text(film.title, style = MaterialTheme.typography.headlineSmall)
            Text("Genre: ${film.genre}")
            Text("Durasi: ${film.durationMinutes} menit")
            Text("Tahun rilis: ${film.year}")
            Text("Rating: ★ ${film.rating} dari 10")
            Button(
                onClick = { onOpenSynopsis(film.id) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Sinopsis, Trailer, dan Bagikan") }
            OutlinedButton(
                onClick = { onToggleFavorite(film.id) },
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (isFavorite) "Hapus dari Favorit" else "Tambah ke Favorit") }
        }
    }
}
