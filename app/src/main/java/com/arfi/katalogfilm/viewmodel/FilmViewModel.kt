package com.arfi.katalogfilm.viewmodel

import androidx.lifecycle.ViewModel
import com.arfi.katalogfilm.data.FilmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** Menyimpan state dan menerima event dari UI. UI tidak mengubah data secara langsung. */
class FilmViewModel : ViewModel() {
    private val repository = FilmRepository()

    private val _uiState = MutableStateFlow(FilmUiState(films = repository.getAllFilms()))
    val uiState: StateFlow<FilmUiState> = _uiState.asStateFlow()

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectGenre(genre: String) {
        _uiState.update { it.copy(selectedGenre = genre) }
    }

    fun toggleFavorite(filmId: String) {
        _uiState.update { state ->
            val newIds = if (filmId in state.favoriteIds) {
                state.favoriteIds - filmId
            } else {
                state.favoriteIds + filmId
            }
            state.copy(favoriteIds = newIds)
        }
    }
}
