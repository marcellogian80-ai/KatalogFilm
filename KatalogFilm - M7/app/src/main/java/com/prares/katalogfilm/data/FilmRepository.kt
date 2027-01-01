package com.prares.katalogfilm.data

import com.prares.katalogfilm.data.local.FilmDao
import com.prares.katalogfilm.data.local.FilmEntity
import com.prares.katalogfilm.data.local.toEntity
import com.prares.katalogfilm.model.Film
import kotlinx.coroutines.flow.Flow

/** Menyembunyikan akses DAO dari ViewModel dan UI. */
class FilmRepository(private val dao: FilmDao) {
    val films: Flow<List<FilmEntity>> = dao.observeAll()

    /** ID belum ada di database: tambah. ID sudah ada: ubah, status favorit dipertahankan. */
    suspend fun save(film: Film) {
        val old = dao.findById(film.id)
        if (old == null) {
            dao.insert(film.toEntity())
        } else {
            dao.update(film.toEntity(isFavorite = old.isFavorite))
        }
    }

    suspend fun delete(filmId: String) {
        dao.findById(filmId)?.let { dao.delete(it) }
    }

    suspend fun toggleFavorite(filmId: String) {
        dao.findById(filmId)?.let { dao.update(it.copy(isFavorite = !it.isFavorite)) }
    }

    /** Mengisi data contoh hanya jika tombolnya ditekan dan katalog masih kosong. */
    suspend fun seedSampleFilms() {
        if (dao.countFilms() == 0) {
            dao.insertAll(sampleFilms.map { it.toEntity() })
        }
    }
}
