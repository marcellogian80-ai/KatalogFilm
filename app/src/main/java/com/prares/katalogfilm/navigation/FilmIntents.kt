package com.prares.katalogfilm.navigation

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.prares.katalogfilm.DetailActivity
import com.prares.katalogfilm.model.Film

/** Kunci data yang dititipkan ke DetailActivity lewat putExtra. */
const val EXTRA_FILM_ID = "com.prares.katalogfilm.EXTRA_FILM_ID"

/** Intent EKSPLISIT: tujuan disebut jelas, yaitu DetailActivity. */
fun openDetailActivity(context: Context, filmId: String) {
    val intent = Intent(context, DetailActivity::class.java)
        .putExtra(EXTRA_FILM_ID, filmId)
    context.startActivity(intent)
}

/** Intent IMPLISIT (ACTION_VIEW): Android yang memilih browser atau YouTube. */
fun searchTrailer(context: Context, title: String) {
    val uri = Uri.parse("https://www.youtube.com/results").buildUpon()
        .appendQueryParameter("search_query", "trailer film $title")
        .build()
    startSafely(context, Intent(Intent.ACTION_VIEW, uri))
}

/** Intent IMPLISIT (ACTION_SEND): membagikan teks ke aplikasi lain. */
fun shareFilm(context: Context, film: Film) {
    val text = "${film.title} (${film.year})\nGenre: ${film.genre}\nRating: ${film.rating}/10\n\n${film.synopsis}"
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    startSafely(context, Intent.createChooser(sendIntent, "Bagikan film"))
}

/** Mencegah crash jika tidak ada aplikasi yang bisa menangani Intent. */
private fun startSafely(context: Context, intent: Intent) {
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, "Tidak ada aplikasi yang bisa membukanya", Toast.LENGTH_SHORT).show()
    }
}
