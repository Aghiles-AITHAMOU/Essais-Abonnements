package fr.univparis8.essaisabonnements.ui.archives

import fr.univparis8.essaisabonnements.data.Abonnement

sealed interface ArchivesUiState {
    data object Loading : ArchivesUiState
    data class Content(val abonnements: List<Abonnement>) : ArchivesUiState
    data object Empty : ArchivesUiState
}
