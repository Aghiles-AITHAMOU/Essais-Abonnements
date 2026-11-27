package fr.univparis8.essaisabonnements.ui.archives

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ArchivesRoute(
    viewModel: ArchivesViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ArchivesScreen(
        uiState = uiState,
        onSupprimer = viewModel::supprimerDefinitivement,
        modifier = modifier
    )
}
