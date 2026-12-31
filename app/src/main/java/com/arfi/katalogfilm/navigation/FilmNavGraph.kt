package com.arfi.katalogfilm.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.arfi.katalogfilm.data.sampleFilms
import com.arfi.katalogfilm.ui.FilmDetailScreen
import com.arfi.katalogfilm.ui.FilmListScreen

private const val FILMS = "films"
private const val DETAIL = "detail/{filmId}"

/** Dua tujuan: daftar film dan detail. Yang dikirim ke detail hanya ID film. */
@Composable
fun FilmNavGraph(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = FILMS, modifier = modifier) {
        composable(FILMS) {
            FilmListScreen(
                films = sampleFilms,
                onFilmClick = { filmId -> navController.navigate("detail/$filmId") }
            )
        }
        composable(
            route = DETAIL,
            arguments = listOf(navArgument("filmId") { type = NavType.StringType })
        ) { entry ->
            val filmId = entry.arguments?.getString("filmId")
            FilmDetailScreen(
                film = sampleFilms.firstOrNull { it.id == filmId },
                onBack = { navController.popBackStack() },
                onOpenSynopsis = { openDetailActivity(context, it) }
            )
        }
    }
}
