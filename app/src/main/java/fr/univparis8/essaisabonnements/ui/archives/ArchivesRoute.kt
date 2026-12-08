package fr.univparis8.essaisabonnements.ui.archives

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.univparis8.essaisabonnements.ui.AppViewModelProvider

@Composable
fun ArchivesRoute(
    modifier: Modifier = Modifier,
    viewModel: ArchivesViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ArchivesScreen(
        uiState = uiState,
        onSupprimer = viewModel::supprimerDefinitivement,
        modifier = modifier
    )
}
