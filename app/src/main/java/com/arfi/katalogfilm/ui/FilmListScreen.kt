package com.arfi.katalogfilm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arfi.katalogfilm.model.Film
import com.arfi.katalogfilm.ui.components.FilmCard

/** Daftar dinamis. LazyColumn menggantikan RecyclerView + Adapter pada Modul 2. */
@Composable
fun FilmListScreen(
    films: List<Film>,
    onFilmClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Daftar Film",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 16.dp)
        )
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(films, key = { it.id }) { film ->
                FilmCard(film = film, onClick = { onFilmClick(film.id) })
            }
        }
    }
}
