package fr.univparis8.essaisabonnements.ui.archives

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.univparis8.essaisabonnements.data.AbonnementsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ArchivesViewModel(
    private val repository: AbonnementsRepository
) : ViewModel() {

    val uiState: StateFlow<ArchivesUiState> = repository.observerArchives()
        .map { list ->
            if (list.isEmpty()) ArchivesUiState.Empty else ArchivesUiState.Content(list)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ArchivesUiState.Loading
        )

    fun supprimerDefinitivement(id: Long) {
        viewModelScope.launch {
            repository.supprimer(id)
        }
    }
}
