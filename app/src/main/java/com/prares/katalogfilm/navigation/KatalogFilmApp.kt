package com.prares.katalogfilm.navigation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import com.prares.katalogfilm.R
import com.prares.katalogfilm.data.FilmRepository
import com.prares.katalogfilm.data.local.FilmDatabase
import com.prares.katalogfilm.ui.FavoritesScreen
import com.prares.katalogfilm.ui.FilmDetailScreen
import com.prares.katalogfilm.ui.FilmFormScreen
import com.prares.katalogfilm.ui.FilmListScreen
import com.prares.katalogfilm.ui.HomeScreen
import com.prares.katalogfilm.ui.ManageFilmsScreen
import com.prares.katalogfilm.viewmodel.FilmViewModel
import com.prares.katalogfilm.viewmodel.FilmViewModelFactory

private const val HOME = "home"
private const val FILMS = "films"
private const val FAVORITES = "favorites"
private const val MANAGE = "manage"
private const val DETAIL = "detail/{filmId}"
private const val FORM = "form?filmId={filmId}"

private data class MainTab(val route: String, val label: String, @DrawableRes val icon: Int)

private val mainTabs = listOf(
    MainTab(HOME, "Beranda", R.drawable.ic_home),
    MainTab(FILMS, "Film", R.drawable.ic_movie),
    MainTab(FAVORITES, "Favorit", R.drawable.ic_favorite),
    MainTab(MANAGE, "Kelola", R.drawable.ic_edit)
)

/** Kerangka aplikasi: Bottom Navigation, NavHost, dan penghubung ViewModel ke layar. */
@Composable
fun KatalogFilmApp() {
    val context = LocalContext.current
    val appContext = context.applicationContext
    val repository = remember(appContext) {
        FilmRepository(FilmDatabase.getInstance(appContext).filmDao())
    }
    val viewModel: FilmViewModel = viewModel(factory = FilmViewModelFactory(repository))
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

    // Tanpa ID berarti tambah film, dengan ID berarti ubah film.
    fun openForm(filmId: String = "") {
        navController.navigate("form?filmId=$filmId") { launchSingleTop = true }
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
            // consumeWindowInsets mencegah jarak ganda saat keyboard muncul di form.
            modifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding)
        ) {
            composable(HOME) {
                HomeScreen(
                    state = state,
                    onFilmClick = ::openDetail,
                    onAddFilm = { openForm() },
                    onSeedSample = viewModel::loadSampleFilms
                )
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
            composable(MANAGE) {
                ManageFilmsScreen(
                    films = state.films,
                    onAddFilm = { openForm() },
                    onEditFilm = { openForm(it) },
                    onDeleteFilm = viewModel::deleteFilm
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
                    onToggleFavorite = viewModel::toggleFavorite,
                    onEdit = { openForm(it) },
                    onDelete = {
                        viewModel.deleteFilm(it)
                        goBack(entry)
                    }
                )
            }
            composable(
                route = FORM,
                arguments = listOf(navArgument("filmId") {
                    type = NavType.StringType
                    defaultValue = ""
                })
            ) { entry ->
                val filmId = entry.arguments?.getString("filmId").orEmpty()
                val film = state.films.firstOrNull { it.id == filmId }
                if (filmId.isNotEmpty() && film == null) {
                    // Mode ubah, tetapi datanya belum dimuat atau sudah dihapus.
                    Text(if (state.isLoading) "Memuat film..." else "Film tidak ditemukan.")
                } else {
                    FilmFormScreen(
                        film = film,
                        onSave = {
                            viewModel.saveFilm(it)
                            goBack(entry)
                        },
                        onCancel = { goBack(entry) }
                    )
                }
            }
        }
    }
}
