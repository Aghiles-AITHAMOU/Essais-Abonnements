package fr.univparis8.essaisabonnements.ui.liste

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.univparis8.essaisabonnements.ui.AppViewModelProvider

@Composable
fun ListeRoute(
    onAjouterClick: () -> Unit,
    onAbonnementClick: (Long) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ListeViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ListeScreen(
        uiState = uiState,
        onAjouterClick = onAjouterClick,
        onModifierAbonnement = onAbonnementClick,
        onArchiver = viewModel::archiverAbonnement,
        modifier = modifier
    )
}
