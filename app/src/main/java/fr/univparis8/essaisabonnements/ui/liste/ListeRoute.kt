package fr.univparis8.essaisabonnements.ui.liste

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ListeRoute(
    viewModel: ListeViewModel,
    onModifierAbonnement: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ListeScreen(
        uiState = uiState,
        onModifierAbonnement = onModifierAbonnement,
        onArchiver = viewModel::archiverAbonnement,
        modifier = modifier
    )
}
