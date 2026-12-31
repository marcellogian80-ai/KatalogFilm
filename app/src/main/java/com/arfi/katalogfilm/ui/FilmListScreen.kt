package com.arfi.katalogfilm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arfi.katalogfilm.model.Film
import com.arfi.katalogfilm.ui.components.FilmCard
import com.arfi.katalogfilm.ui.components.GenreChips

const val ALL_GENRES = "Semua"

/** Daftar film dengan pencarian dan filter genre. State masih disimpan di layar ini. */
@Composable
fun FilmListScreen(
    films: List<Film>,
    onFilmClick: (String) -> Unit
) {
    // rememberSaveable: isi pencarian tidak hilang saat layar diputar.
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedGenre by rememberSaveable { mutableStateOf(ALL_GENRES) }

    val visibleFilms = films.filter { film ->
        film.title.contains(searchQuery.trim(), ignoreCase = true) &&
            (selectedGenre == ALL_GENRES || film.genre == selectedGenre)
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Daftar Film",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 16.dp)
        )
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Cari judul film") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        GenreChips(
            genres = listOf(ALL_GENRES) + films.map { it.genre }.distinct().sorted(),
            selectedGenre = selectedGenre,
            onGenreSelected = { selectedGenre = it }
        )
        Text("${visibleFilms.size} film ditemukan")
        if (visibleFilms.isEmpty()) {
            Text("Tidak ada film yang cocok. Coba judul atau genre lain.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(visibleFilms, key = { it.id }) { film ->
                    FilmCard(film = film, onClick = { onFilmClick(film.id) })
                }
            }
        }
    }
}
