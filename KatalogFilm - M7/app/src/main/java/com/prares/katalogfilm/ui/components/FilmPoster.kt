package com.prares.katalogfilm.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.prares.katalogfilm.R
import com.prares.katalogfilm.model.Film

private enum class PosterStatus { LOADING, SUCCESS, ERROR }

@Composable
fun FilmPoster(film: Film, modifier: Modifier = Modifier) {
    PosterImage(title = film.title, posterUrl = film.posterUrl, modifier = modifier)
}

/**
 * Memuat poster dengan Coil. Sumbernya bisa URL https, foto galeri, atau file assets.
 * Ada tiga keadaan: sedang memuat, berhasil, dan gagal (bisa diketuk untuk mencoba lagi).
 */
@Composable
fun PosterImage(title: String, posterUrl: String, modifier: Modifier = Modifier) {
    var status by remember(posterUrl) { mutableStateOf(PosterStatus.LOADING) }
    var attempt by remember(posterUrl) { mutableIntStateOf(0) }

    Box(
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .background(MaterialTheme.colorScheme.secondaryContainer),
        contentAlignment = Alignment.Center
    ) {
        if (posterUrl.isBlank()) {
            // Film tanpa poster: tampilkan huruf pertama judulnya.
            Text(
                text = title.take(1).uppercase(),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        } else {
            // Nilai attempt berubah = AsyncImage dibuat ulang = gambar diminta lagi.
            key(attempt) {
                AsyncImage(
                    model = posterUrl,
                    contentDescription = "Poster $title",
                    modifier = Modifier.matchParentSize(),
                    onLoading = { status = PosterStatus.LOADING },
                    onSuccess = { status = PosterStatus.SUCCESS },
                    onError = { status = PosterStatus.ERROR },
                    contentScale = ContentScale.Crop
                )
            }
            when (status) {
                PosterStatus.LOADING -> CircularProgressIndicator(modifier = Modifier.size(28.dp))
                PosterStatus.ERROR -> RetryPoster(
                    onRetry = {
                        status = PosterStatus.LOADING
                        attempt++
                    },
                    modifier = Modifier.matchParentSize()
                )
                PosterStatus.SUCCESS -> Unit
            }
        }
    }
}

@Composable
private fun RetryPoster(onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.clickable(onClick = onRetry),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_refresh),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSecondaryContainer
        )
        Text(
            text = "Coba lagi",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}
