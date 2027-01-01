package com.prares.katalogfilm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.prares.katalogfilm.navigation.KatalogFilmApp
import com.prares.katalogfilm.notifications.FilmNotifier
import com.prares.katalogfilm.ui.theme.KatalogFilmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        FilmNotifier.createChannel(this)
        setContent {
            KatalogFilmTheme {
                KatalogFilmApp() }
        }
    }
}
