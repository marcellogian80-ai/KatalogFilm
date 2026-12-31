package com.arfi.katalogfilm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.arfi.katalogfilm.data.sampleFilms
import com.arfi.katalogfilm.navigation.openDetailActivity
import com.arfi.katalogfilm.ui.FilmListScreen
import com.arfi.katalogfilm.ui.theme.KatalogFilmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KatalogFilmTheme {
                Scaffold { innerPadding ->
                    FilmListScreen(
                        films = sampleFilms,
                        onFilmClick = { filmId -> openDetailActivity(this, filmId) },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
