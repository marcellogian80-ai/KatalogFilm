package com.prares.katalogfilm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.prares.katalogfilm.navigation.KatalogFilmApp
import com.prares.katalogfilm.ui.theme.KatalogFilmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KatalogFilmTheme { KatalogFilmApp() }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview(){
    KatalogFilmTheme() {KatalogFilmApp()}
}
