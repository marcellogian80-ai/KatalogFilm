package com.prares.katalogfilm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prares.katalogfilm.data.FilmRepository
import com.prares.katalogfilm.data.local.toFilm
import com.prares.katalogfilm.model.Film
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Menyimpan state dan menerima event dari UI. UI tidak mengubah data secara langsung. */
class FilmViewModel(private val repository: FilmRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(FilmUiState())
    val uiState: StateFlow<FilmUiState> = _uiState.asStateFlow()

    private var filmsJob: Job? = null

    init {
        observeFilms()
    }

    /** Mengamati tabel films. Dipanggil lagi oleh tombol Coba Lagi jika gagal. */
    fun observeFilms() {
        filmsJob?.cancel()
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        filmsJob = viewModelScope.launch {
            repository.films
                .catch {
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = "Data film gagal dibaca.")
                    }
                }
                .collect { entities ->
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

    /** onSuccess baru dipanggil setelah Room benar-benar selesai menyimpan. */
    fun saveFilm(film: Film, onSuccess: () -> Unit, onFailure: () -> Unit) {
        if (_uiState.value.isSaving) return // mencegah simpan ganda
        _uiState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            try {
                repository.save(film)
                onSuccess()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                onFailure()
            } finally {
                _uiState.update { it.copy(isSaving = false) }
            }
        }
    }

    fun deleteFilm(filmId: String, onSuccess: () -> Unit, onFailure: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.delete(filmId)
                onSuccess()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                onFailure()
            }
        }
    }

    fun loadSampleFilms() {
        viewModelScope.launch { repository.seedSampleFilms() }
    }
}
