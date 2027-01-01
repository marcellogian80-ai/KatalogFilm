package com.prares.katalogfilm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.prares.katalogfilm.R
import com.prares.katalogfilm.model.Film
import com.prares.katalogfilm.ui.components.DeleteFilmDialog
import com.prares.katalogfilm.ui.components.FilmCard

/** Manajemen film: tambah, ubah, dan hapus. */
@Composable
fun ManageFilmsScreen(
    films: List<Film>,
    onAddFilm: () -> Unit,
    onEditFilm: (String) -> Unit,
    onDeleteFilm: (String) -> Unit
) {
    // Hanya ID yang disimpan, supaya tetap aman saat layar diputar.
    var deleteId by rememberSaveable { mutableStateOf<String?>(null) }
    val filmToDelete = films.firstOrNull { it.id == deleteId }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Kelola Film",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 16.dp)
        )
        Button(onClick = onAddFilm, modifier = Modifier.fillMaxWidth()) { Text("Tambah Film") }
        if (films.isEmpty()) {
            Text("Belum ada film di katalog.")
        } else {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(films, key = { it.id }) { film ->
                    FilmCard(
                        film = film,
                        onClick = { onEditFilm(film.id) },
                        actions = {
                            Column {
                                IconButton(onClick = { onEditFilm(film.id) }) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_edit),
                                        contentDescription = "Ubah ${film.title}"
                                    )
                                }
                                IconButton(onClick = { deleteId = film.id }) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_delete),
                                        contentDescription = "Hapus ${film.title}",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    )
                }
            }
        }
    }

    if (filmToDelete != null) {
        DeleteFilmDialog(
            filmTitle = filmToDelete.title,
            onConfirm = {
                deleteId = null
                onDeleteFilm(filmToDelete.id)
            },
            onDismiss = { deleteId = null }
        )
    }
}
