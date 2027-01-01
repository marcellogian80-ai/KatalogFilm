package com.prares.katalogfilm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prares.katalogfilm.data.FilmRepository
import com.prares.katalogfilm.data.local.toFilm
import com.prares.katalogfilm.model.Film
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Menyimpan state dan menerima event dari UI. UI tidak mengubah data secara langsung. */
class FilmViewModel(private val repository: FilmRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(FilmUiState())
    val uiState: StateFlow<FilmUiState> = _uiState.asStateFlow()

    init {
        // Setiap perubahan tabel films langsung masuk ke uiState.
        viewModelScope.launch {
            repository.films.collect { entities ->
                _uiState.update { state ->
                    state.copy(
                        films = entities.map { it.toFilm() },
                        favoriteIds = entities.filter { it.isFavorite }.map { it.id }.toSet(),
                        isLoading = false
                    )
                }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectGenre(genre: String) {
        _uiState.update { it.copy(selectedGenre = genre) }
    }

    fun toggleFavorite(filmId: String) {
        viewModelScope.launch { repository.toggleFavorite(filmId) }
    }

    fun saveFilm(film: Film) {
        viewModelScope.launch { repository.save(film) }
    }

    fun deleteFilm(filmId: String) {
        viewModelScope.launch { repository.delete(filmId) }
    }

    fun loadSampleFilms() {
        viewModelScope.launch { repository.seedSampleFilms() }
    }
}
