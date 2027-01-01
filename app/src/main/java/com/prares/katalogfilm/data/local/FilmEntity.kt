package com.prares.katalogfilm.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.prares.katalogfilm.model.Film

/** Bentuk tabel "films" di database. Satu objek = satu baris. */
@Entity(tableName = "films")
data class FilmEntity(
    @PrimaryKey val id: String,
    val title: String,
    val genre: String,
    val durationMinutes: Int,
    val year: Int,
    val rating: Double,
    val synopsis: String,
    val posterUrl: String,
    val isFavorite: Boolean = false
)

fun FilmEntity.toFilm() =
    Film(id, title, genre, durationMinutes, year, rating, synopsis, posterUrl)

fun Film.toEntity(isFavorite: Boolean = false) =
    FilmEntity(id, title, genre, durationMinutes, year, rating, synopsis, posterUrl, isFavorite)
