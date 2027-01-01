package com.prares.katalogfilm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prares.katalogfilm.model.Film
import com.prares.katalogfilm.ui.components.FavoriteButton
import com.prares.katalogfilm.ui.components.FilmCard

/** Daftar film yang ingin ditonton. Tombol hati menghapus film dari favorit. */
@Composable
fun FavoritesScreen(
    favoriteFilms: List<Film>,
    onFilmClick: (String) -> Unit,
    onRemoveFavorite: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Favorit",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 16.dp)
        )
        if (favoriteFilms.isEmpty()) {
            Text("Belum ada film favorit. Tekan tombol hati di Daftar Film untuk menambahkannya.")
        } else {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(favoriteFilms, key = { it.id }) { film ->
                    FilmCard(
                        film = film,
                        onClick = { onFilmClick(film.id) },
                        actions = {
                            FavoriteButton(
                                isFavorite = true,
                                onClick = { onRemoveFavorite(film.id) }
                            )
                        }
                    )
                }
            }
        }
    }
}
