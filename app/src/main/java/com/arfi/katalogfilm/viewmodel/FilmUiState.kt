package com.arfi.katalogfilm.viewmodel

import com.arfi.katalogfilm.model.Film

const val ALL_GENRES = "Semua"
private const val HOME_SECTION_SIZE = 5

/** Semua state yang dibutuhkan layar. Daftar turunan dihitung dari [films]. */
data class FilmUiState(
    val films: List<Film> = emptyList(),
    val searchQuery: String = "",
    val selectedGenre: String = ALL_GENRES,
    val favoriteIds: Set<String> = emptySet()
) {
    /** Genre yang benar-benar ada di katalog, untuk pilihan filter. */
    val genres: List<String>
        get() = listOf(ALL_GENRES) + films.map { it.genre }.distinct().sorted()

    /** Hasil pencarian dan filter genre. */
    val visibleFilms: List<Film>
        get() = films.filter { film ->
            film.title.contains(searchQuery.trim(), ignoreCase = true) &&
                (selectedGenre == ALL_GENRES || film.genre == selectedGenre)
        }

    val favoriteFilms: List<Film>
        get() = films.filter { it.id in favoriteIds }

    /** Film populer: rating tertinggi. */
    val popularFilms: List<Film>
        get() = films.sortedByDescending { it.rating }.take(HOME_SECTION_SIZE)

    /** Film terbaru: tahun rilis paling baru. */
    val newestFilms: List<Film>
        get() = films.sortedByDescending { it.year }.take(HOME_SECTION_SIZE)

    /**
     * Rekomendasi: film yang belum difavoritkan dan genrenya sama dengan film favorit.
     * Jika tidak ada yang cocok, tampilkan film lain dengan rating tertinggi.
     */
    val recommendedFilms: List<Film>
        get() {
            val favoriteGenres = favoriteFilms.map { it.genre }.toSet()
            val candidates = films.filter { it.id !in favoriteIds }
            return candidates.filter { it.genre in favoriteGenres }
                .ifEmpty { candidates }
                .sortedByDescending { it.rating }
                .take(HOME_SECTION_SIZE)
        }
}
