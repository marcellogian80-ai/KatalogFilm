package com.prares.katalogfilm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.prares.katalogfilm.data.FilmRepository

/** Diperlukan karena FilmViewModel sekarang mempunyai parameter repository. */
class FilmViewModelFactory(
    private val repository: FilmRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(FilmViewModel::class.java))
        return FilmViewModel(repository) as T
    }
}
