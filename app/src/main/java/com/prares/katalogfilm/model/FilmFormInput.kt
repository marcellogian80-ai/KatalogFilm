package com.prares.katalogfilm.model

import java.util.Calendar

/** Isi form apa adanya (semua teks), sebelum dipastikan benar. */
data class FilmFormInput(
    val title: String,
    val genre: String,
    val duration: String,
    val year: String,
    val rating: String,
    val synopsis: String,
    val posterUrl: String
)

/** Pesan kesalahan tiap kolom. Null berarti kolom tersebut sudah benar. */
data class FilmFormErrors(
    val title: String? = null,
    val genre: String? = null,
    val duration: String? = null,
    val year: String? = null,
    val rating: String? = null,
    val synopsis: String? = null,
    val posterUrl: String? = null
) {
    val isValid: Boolean
        get() = listOf(title, genre, duration, year, rating, synopsis, posterUrl).all { it == null }
}

private const val FIRST_FILM_YEAR = 1888

// Angka desimal boleh ditulis dengan koma (8,5) atau titik (8.5).
private fun FilmFormInput.ratingValue(): Double? = rating.trim().replace(',', '.').toDoubleOrNull()

/** Memeriksa semua kolom. toIntOrNull mencegah crash jika input bukan angka. */
fun FilmFormInput.validate(): FilmFormErrors {
    val maxYear = Calendar.getInstance().get(Calendar.YEAR) + 5
    val durationValue = duration.trim().toIntOrNull()
    val yearValue = year.trim().toIntOrNull()
    val ratingValue = ratingValue()
    val poster = posterUrl.trim()

    return FilmFormErrors(
        title = when {
            title.isBlank() -> "Judul wajib diisi"
            title.trim().length > 100 -> "Judul maksimal 100 karakter"
            else -> null
        },
        genre = if (genre in filmGenres) null else "Pilih salah satu genre",
        duration = if (durationValue != null && durationValue in 1..600) {
            null
        } else {
            "Durasi harus angka 1 sampai 600 menit"
        },
        year = if (yearValue != null && yearValue in FIRST_FILM_YEAR..maxYear) {
            null
        } else {
            "Tahun harus angka $FIRST_FILM_YEAR sampai $maxYear"
        },
        rating = if (ratingValue != null && ratingValue in 0.0..10.0) {
            null
        } else {
            "Rating harus angka 0 sampai 10"
        },
        synopsis = if (synopsis.isBlank()) "Sinopsis wajib diisi" else null,
        posterUrl = if (isValidPoster(poster)) null else "URL poster harus diawali https://"
    )
}

// Poster boleh kosong, URL https, foto galeri (content://), atau poster contoh (assets).
private fun isValidPoster(poster: String): Boolean =
    poster.isEmpty() ||
            (poster.startsWith("https://") && poster.length > "https://".length) ||
            poster.startsWith("content://") ||
            poster.startsWith("file:///android_asset/")

/** Mengubah input menjadi Film. Hasilnya null jika masih ada kolom yang salah. */
fun FilmFormInput.toFilm(id: String): Film? {
    if (!validate().isValid) return null
    return Film(
        id = id,
        title = title.trim(),
        genre = genre,
        durationMinutes = duration.trim().toIntOrNull() ?: return null,
        year = year.trim().toIntOrNull() ?: return null,
        rating = ratingValue() ?: return null,
        synopsis = synopsis.trim(),
        posterUrl = posterUrl.trim()
    )
}
