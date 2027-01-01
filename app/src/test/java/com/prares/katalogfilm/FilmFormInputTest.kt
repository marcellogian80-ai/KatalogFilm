package com.prares.katalogfilm

import com.prares.katalogfilm.model.FilmFormInput
import com.prares.katalogfilm.model.toFilm
import com.prares.katalogfilm.model.validate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FilmFormInputTest {
    private val valid = FilmFormInput(
        title = "Film Uji", genre = "Drama", duration = "100",
        year = "2024", rating = "8,5", synopsis = "Cerita singkat.", posterUrl = ""
    )

    @Test
    fun inputBenar_menjadiFilm() {
        assertTrue(valid.validate().isValid)
        assertEquals(8.5, valid.toFilm("X1")!!.rating, 0.001)
    }

    @Test
    fun inputKosong_ditolakTanpaCrash() {
        val empty = FilmFormInput("", "", "", "", "", "", "")
        val errors = empty.validate()
        assertNotNull(errors.title)
        assertNotNull(errors.genre)
        assertNotNull(errors.duration)
        assertNotNull(errors.year)
        assertNotNull(errors.rating)
        assertNotNull(errors.synopsis)
        assertNull(errors.posterUrl)
        assertNull(empty.toFilm("X1"))
    }

    @Test
    fun angkaTidakValid_ditolak() {
        assertNotNull(valid.copy(duration = "-5").validate().duration)
        assertNotNull(valid.copy(duration = "seratus").validate().duration)
        assertNotNull(valid.copy(duration = "99999999999").validate().duration)
        assertNotNull(valid.copy(year = "1500").validate().year)
        assertNotNull(valid.copy(rating = "11").validate().rating)
        assertNotNull(valid.copy(rating = "NaN").validate().rating)
    }

    @Test
    fun posterHarusHttps() {
        assertNotNull(valid.copy(posterUrl = "http://contoh.com/a.jpg").validate().posterUrl)
        assertNotNull(valid.copy(posterUrl = "https://").validate().posterUrl)
        assertNull(valid.copy(posterUrl = "https://contoh.com/a.jpg").validate().posterUrl)
    }
}

