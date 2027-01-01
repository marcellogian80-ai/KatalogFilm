package com.prares.katalogfilm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prares.katalogfilm.ui.components.ErrorMessage
import com.prares.katalogfilm.ui.components.FilmRowSection
import com.prares.katalogfilm.ui.components.LoadingMessage
import com.prares.katalogfilm.viewmodel.FilmUiState

/** Beranda: jumlah film, film populer, film terbaru, dan rekomendasi. */
@Composable
fun HomeScreen(
    state: FilmUiState,
    onFilmClick: (String) -> Unit,
    onAddFilm: () -> Unit,
    onSeedSample: () -> Unit,
    onRetry: () -> Unit,
    onTestNotification: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text("Katalog Film", style = MaterialTheme.typography.headlineMedium)
                Text("${state.films.size} film di katalog, ${state.favoriteFilms.size} favorit")
            }
        }
        if (state.isLoading) {
            item { LoadingMessage(modifier = Modifier.padding(horizontal = 16.dp)) }
        } else if (state.errorMessage != null) {
            item {
                ErrorMessage(
                    message = state.errorMessage,
                    onRetry = onRetry,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        } else if (state.films.isEmpty()) {
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Katalog masih kosong. Tambahkan film pertamamu atau muat data contoh.")
                    Button(onClick = onAddFilm, modifier = Modifier.fillMaxWidth()) {
                        Text("Tambah Film")
                    }
                    OutlinedButton(onClick = onSeedSample, modifier = Modifier.fillMaxWidth()) {
                        Text("Muat 10 Film Contoh")
                    }
                }
            }
        } else {
            item { FilmRowSection("Film Populer", state.popularFilms, onFilmClick) }
            item { FilmRowSection("Film Terbaru", state.newestFilms, onFilmClick) }
            if (state.recommendedFilms.isNotEmpty()) {
                item { FilmRowSection("Rekomendasi", state.recommendedFilms, onFilmClick) }
            }
            item {
                OutlinedButton(
                    onClick = onTestNotification,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                ) { Text("Uji Notifikasi") }
            }
        }
    }
}
