package com.prares.katalogfilm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prares.katalogfilm.ui.components.ErrorMessage
import com.prares.katalogfilm.ui.components.FavoriteButton
import com.prares.katalogfilm.ui.components.FilmCard
import com.prares.katalogfilm.ui.components.GenreChips
import com.prares.katalogfilm.ui.components.LoadingMessage
import com.prares.katalogfilm.viewmodel.FilmUiState

/** Daftar film. State pencarian dan genre sekarang datang dari ViewModel. */
@Composable
fun FilmListScreen(
    state: FilmUiState,
    onQueryChange: (String) -> Unit,
    onGenreSelected: (String) -> Unit,
    onFilmClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onRetry: () -> Unit
) {
    val visibleFilms = state.visibleFilms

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
            value = state.searchQuery,
            onValueChange = onQueryChange,
            label = { Text("Cari judul film") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        GenreChips(
            genres = state.genres,
            selectedGenre = state.activeGenre,
            onGenreSelected = onGenreSelected
        )
        if (state.isLoading) {
            LoadingMessage()
        } else if (state.errorMessage != null) {
            ErrorMessage(message = state.errorMessage, onRetry = onRetry)
        } else if (visibleFilms.isEmpty()) {
            Text("Tidak ada film yang cocok. Coba judul atau genre lain.")
        } else {
            Text("${visibleFilms.size} film ditemukan")
            LazyColumn(
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(visibleFilms, key = { it.id }) { film ->
                    FilmCard(
                        film = film,
                        onClick = { onFilmClick(film.id) },
                        actions = {
                            FavoriteButton(
                                isFavorite = film.id in state.favoriteIds,
                                onClick = { onToggleFavorite(film.id) }
                            )
                        }
                    )
                }
            }
        }
    }
}
