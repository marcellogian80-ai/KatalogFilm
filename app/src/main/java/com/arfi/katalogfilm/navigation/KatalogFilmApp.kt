package com.arfi.katalogfilm.navigation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.arfi.katalogfilm.R
import com.arfi.katalogfilm.ui.FavoritesScreen
import com.arfi.katalogfilm.ui.FilmDetailScreen
import com.arfi.katalogfilm.ui.FilmListScreen
import com.arfi.katalogfilm.ui.HomeScreen
import com.arfi.katalogfilm.viewmodel.FilmViewModel

private const val HOME = "home"
private const val FILMS = "films"
private const val FAVORITES = "favorites"
private const val DETAIL = "detail/{filmId}"

private data class MainTab(val route: String, val label: String, @DrawableRes val icon: Int)

private val mainTabs = listOf(
    MainTab(HOME, "Beranda", R.drawable.ic_home),
    MainTab(FILMS, "Film", R.drawable.ic_movie),
    MainTab(FAVORITES, "Favorit", R.drawable.ic_favorite)
)

/** Kerangka aplikasi: Bottom Navigation, NavHost, dan penghubung ViewModel ke layar. */
@Composable
fun KatalogFilmApp(viewModel: FilmViewModel = viewModel()) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openDetail(filmId: String) {
        navController.navigate("detail/$filmId") { launchSingleTop = true }
    }

    // Hanya kembali jika layar masih aktif, supaya ketukan ganda tidak menutup dua layar.
    fun goBack(entry: NavBackStackEntry) {
        if (entry.lifecycle.currentState == Lifecycle.State.RESUMED) {
            navController.popBackStack()
        }
    }

    Scaffold(
        bottomBar = {
            // Bottom bar hanya tampil di menu utama, tidak di halaman detail.
            if (mainTabs.any { it.route == currentRoute }) {
                NavigationBar {
                    mainTabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = { navigateToTab(tab.route) },
                            icon = { Icon(painterResource(tab.icon), contentDescription = null) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(HOME) {
                HomeScreen(state = state, onFilmClick = ::openDetail)
            }
            composable(FILMS) {
                FilmListScreen(
                    state = state,
                    onQueryChange = viewModel::updateSearchQuery,
                    onGenreSelected = viewModel::selectGenre,
                    onFilmClick = ::openDetail,
                    onToggleFavorite = viewModel::toggleFavorite
                )
            }
            composable(FAVORITES) {
                FavoritesScreen(
                    favoriteFilms = state.favoriteFilms,
                    onFilmClick = ::openDetail,
                    onRemoveFavorite = viewModel::toggleFavorite
                )
            }
            composable(
                route = DETAIL,
                arguments = listOf(navArgument("filmId") { type = NavType.StringType })
            ) { entry ->
                val filmId = entry.arguments?.getString("filmId")
                FilmDetailScreen(
                    film = state.films.firstOrNull { it.id == filmId },
                    isFavorite = filmId in state.favoriteIds,
                    onBack = { goBack(entry) },
                    onOpenSynopsis = { openDetailActivity(context, it) },
                    onToggleFavorite = viewModel::toggleFavorite
                )
            }
        }
    }
}
