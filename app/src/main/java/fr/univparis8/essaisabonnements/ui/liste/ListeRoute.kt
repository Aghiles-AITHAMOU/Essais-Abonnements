package fr.univparis8.essaisabonnements.ui.liste

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ListeRoute(
    viewModel: ListeViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ListeScreen(
        uiState = uiState,
        onArchiver = { id -> viewModel.archiverAbonnement(id) },
        onSupprimer = { id -> viewModel.supprimerAbonnement(id) },
        modifier = modifier
    )
}
