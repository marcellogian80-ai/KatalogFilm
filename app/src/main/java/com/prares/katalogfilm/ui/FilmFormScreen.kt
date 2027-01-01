package com.prares.katalogfilm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.prares.katalogfilm.model.Film
import com.prares.katalogfilm.model.FilmFormInput
import com.prares.katalogfilm.model.filmGenres
import com.prares.katalogfilm.model.toFilm
import com.prares.katalogfilm.model.validate
import com.prares.katalogfilm.ui.components.GenreChips
import java.util.UUID

/** Satu form untuk dua keperluan: film == null berarti tambah, selain itu ubah. */
@Composable
fun FilmFormScreen(
    film: Film?,
    onSave: (Film) -> Unit,
    onCancel: () -> Unit
) {
    // ID baru dibuat sekali saja dan ikut tersimpan saat layar diputar.
    val filmId = rememberSaveable(film?.id) { film?.id ?: UUID.randomUUID().toString() }
    var title by rememberSaveable(film?.id) { mutableStateOf(film?.title.orEmpty()) }
    var genre by rememberSaveable(film?.id) { mutableStateOf(film?.genre.orEmpty()) }
    var duration by rememberSaveable(film?.id) { mutableStateOf(film?.durationMinutes?.toString().orEmpty()) }
    var year by rememberSaveable(film?.id) { mutableStateOf(film?.year?.toString().orEmpty()) }
    var rating by rememberSaveable(film?.id) { mutableStateOf(film?.rating?.toString().orEmpty()) }
    var synopsis by rememberSaveable(film?.id) { mutableStateOf(film?.synopsis.orEmpty()) }
    var posterUrl by rememberSaveable(film?.id) { mutableStateOf(film?.posterUrl.orEmpty()) }

    // Pesan error baru ditampilkan setelah tombol Simpan pernah ditekan.
    var showErrors by rememberSaveable(film?.id) { mutableStateOf(false) }

    val input = FilmFormInput(title, genre, duration, year, rating, synopsis, posterUrl)
    val errors = input.validate()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = if (film == null) "Tambah Film" else "Ubah Film",
            style = MaterialTheme.typography.headlineSmall
        )
        FormField("Judul", title, { title = it }, errors.title.takeIf { showErrors })

        Text("Genre", style = MaterialTheme.typography.titleSmall)
        GenreChips(genres = filmGenres, selectedGenre = genre, onGenreSelected = { genre = it })
        if (showErrors && errors.genre != null) {
            Text(errors.genre, color = MaterialTheme.colorScheme.error)
        }

        FormField(
            "Durasi (menit)", duration, { duration = it },
            errors.duration.takeIf { showErrors }, KeyboardType.Number
        )
        FormField(
            "Tahun rilis", year, { year = it },
            errors.year.takeIf { showErrors }, KeyboardType.Number
        )
        FormField(
            "Rating (0 sampai 10)", rating, { rating = it },
            errors.rating.takeIf { showErrors }, KeyboardType.Decimal
        )
        FormField(
            "Sinopsis", synopsis, { synopsis = it },
            errors.synopsis.takeIf { showErrors }, singleLine = false
        )
        FormField(
            "URL poster (boleh kosong)", posterUrl, { posterUrl = it },
            errors.posterUrl.takeIf { showErrors }, KeyboardType.Uri
        )

        Button(
            onClick = {
                showErrors = true
                // toFilm mengembalikan null jika input belum valid, jadi tidak ada yang disimpan.
                input.toFilm(filmId)?.let(onSave)
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Simpan") }
        OutlinedButton(onClick = onCancel, modifier = Modifier.fillMaxWidth()) { Text("Batal") }
    }
}

/** OutlinedTextField dengan pesan error di bawahnya. */
@Composable
private fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    error: String?,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = error != null,
        supportingText = if (error != null) {
            { Text(error) }
        } else {
            null
        },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 3,
        modifier = Modifier.fillMaxWidth()
    )
}
