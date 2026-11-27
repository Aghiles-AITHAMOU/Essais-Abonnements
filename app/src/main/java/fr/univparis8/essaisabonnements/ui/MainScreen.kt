package fr.univparis8.essaisabonnements.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.univparis8.essaisabonnements.R
import fr.univparis8.essaisabonnements.ui.ajout.AjoutRoute
import fr.univparis8.essaisabonnements.ui.archives.ArchivesRoute
import fr.univparis8.essaisabonnements.ui.liste.ListeRoute
import fr.univparis8.essaisabonnements.ui.stats.StatsRoute

enum class ScreenTab(val titleRes: Int, val icon: ImageVector) {
    Liste(R.string.tab_abonnements, Icons.Default.List),
    Stats(R.string.tab_stats, Icons.Default.BarChart),
    Archives(R.string.tab_archives, Icons.Default.Archive)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(ScreenTab.Liste) }
    var showFormularAjout by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (showFormularAjout) {
                            stringResource(R.string.action_ajouter)
                        } else {
                            stringResource(selectedTab.titleRes)
                        }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            if (!showFormularAjout) {
                NavigationBar {
                    ScreenTab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            label = { Text(stringResource(tab.titleRes)) },
                            icon = { Icon(tab.icon, contentDescription = stringResource(tab.titleRes)) }
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            if (selectedTab == ScreenTab.Liste && !showFormularAjout) {
                FloatingActionButton(
                    onClick = { showFormularAjout = true },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = stringResource(R.string.action_ajouter)
                    )
                }
            }
        }
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)

        if (showFormularAjout) {
            AjoutRoute(
                viewModel = viewModel(factory = AppViewModelProvider.Factory),
                onSuccess = { showFormularAjout = false },
                modifier = modifier
            )
        } else {
            when (selectedTab) {
                ScreenTab.Liste -> ListeRoute(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    modifier = modifier
                )
                ScreenTab.Stats -> StatsRoute(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    modifier = modifier
                )
                ScreenTab.Archives -> ArchivesRoute(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    modifier = modifier
                )
            }
        }
    }
}
