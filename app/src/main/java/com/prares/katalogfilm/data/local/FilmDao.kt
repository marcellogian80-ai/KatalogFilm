package com.prares.katalogfilm.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/** Kumpulan perintah database: Create, Read, Update, Delete. */
@Dao
interface FilmDao {
    // READ: Flow mengirim daftar baru setiap kali isi tabel berubah.
    @Query("SELECT * FROM films ORDER BY title COLLATE NOCASE ASC")
    fun observeAll(): Flow<List<FilmEntity>>

    @Query("SELECT * FROM films WHERE id = :filmId LIMIT 1")
    suspend fun findById(filmId: String): FilmEntity?

    @Query("SELECT COUNT(*) FROM films")
    suspend fun countFilms(): Int

    // CREATE
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(film: FilmEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(films: List<FilmEntity>)

    // UPDATE
    @Update
    suspend fun update(film: FilmEntity)

    // DELETE
    @Delete
    suspend fun delete(film: FilmEntity)
}
