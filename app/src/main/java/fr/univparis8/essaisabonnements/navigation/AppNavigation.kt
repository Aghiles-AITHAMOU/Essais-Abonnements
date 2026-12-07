package fr.univparis8.essaisabonnements.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import fr.univparis8.essaisabonnements.R
import fr.univparis8.essaisabonnements.ui.ajout.AjoutRoute
import fr.univparis8.essaisabonnements.ui.archives.ArchivesRoute
import fr.univparis8.essaisabonnements.ui.liste.ListeRoute
import fr.univparis8.essaisabonnements.ui.stats.StatsRoute

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    val showBottomBar = currentRoute == "liste" || currentRoute == "stats" || currentRoute == "archives"

    Scaffold(
        modifier = modifier,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == "liste",
                        onClick = {
                            navController.navigate("liste") {
                                popUpTo("liste") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.List,
                                contentDescription = stringResource(R.string.tab_abonnements)
                            )
                        },
                        label = { Text(stringResource(R.string.tab_abonnements)) }
                    )
                    NavigationBarItem(
                        selected = currentRoute == "stats",
                        onClick = {
                            navController.navigate("stats") {
                                popUpTo("liste") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.BarChart,
                                contentDescription = stringResource(R.string.tab_stats)
                            )
                        },
                        label = { Text(stringResource(R.string.tab_stats)) }
                    )
                    NavigationBarItem(
                        selected = currentRoute == "archives",
                        onClick = {
                            navController.navigate("archives") {
                                popUpTo("liste") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Archive,
                                contentDescription = stringResource(R.string.tab_archives)
                            )
                        },
                        label = { Text(stringResource(R.string.tab_archives)) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "liste",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("liste") {
                ListeRoute(
                    onAjouterClick = { navController.navigate("ajout") },
                    onAbonnementClick = { id -> navController.navigate("ajout?abonnementId=$id") }
                )
            }
            composable("stats") {
                StatsRoute()
            }
            composable("archives") {
                ArchivesRoute()
            }
            composable(
                route = "ajout?abonnementId={abonnementId}",
                arguments = listOf(navArgument("abonnementId") {
                    type = NavType.LongType
                    defaultValue = -1L
                })
            ) { backStackEntry ->
                val idArg = backStackEntry.arguments?.getLong("abonnementId") ?: -1L
                val abonnementId = if (idArg > 0L) idArg else null
                AjoutRoute(
                    onSuccess = { navController.popBackStack() },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
