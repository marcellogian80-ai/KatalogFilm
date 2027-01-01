package com.prares.katalogfilm.model

/** Satu data film. Dipakai oleh semua layar. */
data class Film(
    val id: String,
    val title: String,
    val genre: String,
    val durationMinutes: Int,
    val year: Int,
    val rating: Double,
    val synopsis: String,
    val posterUrl: String = ""
)

/** Pilihan genre yang boleh dipakai di aplikasi. */
val filmGenres = listOf(
    "Aksi", "Animasi", "Drama", "Fantasi",
    "Fiksi Ilmiah", "Horor", "Komedi", "Petualangan"
)
