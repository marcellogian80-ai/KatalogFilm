package com.arfi.katalogfilm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.arfi.katalogfilm.navigation.FilmNavGraph
import com.arfi.katalogfilm.ui.theme.KatalogFilmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KatalogFilmTheme {
                Scaffold { innerPadding ->
                    FilmNavGraph(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
