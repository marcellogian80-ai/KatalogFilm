package com.prares.katalogfilm.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.prares.katalogfilm.R

/** Tombol hati. Penuh berarti film sudah masuk favorit. */
@Composable
fun FavoriteButton(isFavorite: Boolean, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            painter = painterResource(
                if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
            ),
            contentDescription = if (isFavorite) "Hapus dari favorit" else "Tambah ke favorit",
            tint = MaterialTheme.colorScheme.primary
        )
    }
}
