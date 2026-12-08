package fr.univparis8.essaisabonnements.ui.ajout

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.univparis8.essaisabonnements.ui.AppViewModelProvider

@Composable
fun AjoutRoute(
    onSuccess: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AjoutViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AjoutScreen(
        uiState = uiState,
        onNomChange = viewModel::updateNom,
        onPrixChange = viewModel::updatePrix,
        onDeviseChange = viewModel::updateDevise,
        estimatedEur = viewModel.getEstimatedEur(),
        onPeriodiciteChange = viewModel::updatePeriodicite,
        onCategorieChange = viewModel::updateCategorie,
        onEssaiGratuitChange = viewModel::updateEssaiGratuit,
        onLienResiliationChange = viewModel::updateLienResiliation,
        onNoteChange = viewModel::updateNote,
        onProchainPrelevementChange = viewModel::updateProchainPrelevement,
        onSauvegarder = { viewModel.sauvegarder(onSuccess) },
        onArchiver = { viewModel.archiverAbonnement(onSuccess) },
        onSupprimer = { viewModel.supprimerAbonnement(onSuccess) },
        onBack = onBack,
        modifier = modifier
    )
}
