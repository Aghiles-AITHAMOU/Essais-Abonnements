package fr.univparis8.essaisabonnements.ui.ajout

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun AjoutRoute(
    viewModel: AjoutViewModel,
    onSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AjoutScreen(
        uiState = uiState,
        onNomChange = viewModel::updateNom,
        onPrixChange = viewModel::updatePrix,
        onPeriodiciteChange = viewModel::updatePeriodicite,
        onCategorieChange = viewModel::updateCategorie,
        onEssaiGratuitChange = viewModel::updateEssaiGratuit,
        onLienResiliationChange = viewModel::updateLienResiliation,
        onNoteChange = viewModel::updateNote,
        onSauvegarder = { viewModel.sauvegarder(onSuccess) },
        modifier = modifier
    )
}
