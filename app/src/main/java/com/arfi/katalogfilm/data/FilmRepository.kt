package com.arfi.katalogfilm.data

import com.arfi.katalogfilm.model.Film

/** Satu-satunya pintu menuju data. Di Modul 5 isinya diganti menjadi Room. */
class FilmRepository {
    fun getAllFilms(): List<Film> = sampleFilms
}
