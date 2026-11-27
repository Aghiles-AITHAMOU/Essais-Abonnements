package fr.univparis8.essaisabonnements.ui.liste

import fr.univparis8.essaisabonnements.data.Abonnement

sealed interface ListeUiState {
    data object Loading : ListeUiState
    data class Content(
        val abonnements: List<Abonnement>,
        val totalMensuel: Double,
        val totalAnnuel: Double,
        val essaisProches: List<Abonnement>
    ) : ListeUiState
    data object Empty : ListeUiState
    data class Error(val message: String) : ListeUiState
}
