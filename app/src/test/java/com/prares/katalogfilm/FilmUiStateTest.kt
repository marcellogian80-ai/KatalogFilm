package com.prares.katalogfilm

import com.prares.katalogfilm.data.sampleFilms
import com.prares.katalogfilm.viewmodel.FilmUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FilmUiStateTest {
    private val state = FilmUiState(films = sampleFilms, isLoading = false)

    @Test
    fun pencarianDanGenre_digabung() {
        assertEquals(1, state.copy(searchQuery = " robot ").visibleFilms.size)
        assertEquals(2, state.copy(selectedGenre = "Drama").visibleFilms.size)
        assertTrue(state.copy(searchQuery = "robot", selectedGenre = "Drama").visibleFilms.isEmpty())
    }

    @Test
    fun populerDanTerbaru_terurut() {
        assertEquals("F006", state.popularFilms.first().id)
        assertEquals(2026, state.newestFilms.first().year)
    }

    @Test
    fun rekomendasi_mengikutiGenreFavorit() {
        val withFavorite = state.copy(favoriteIds = setOf("F001"))
        assertEquals(listOf("F009"), withFavorite.recommendedFilms.map { it.id })
    }
}
