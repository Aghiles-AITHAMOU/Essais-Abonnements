package fr.univparis8.essaisabonnements.ui.liste

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.univparis8.essaisabonnements.data.AbonnementsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ListeViewModel(
    private val repository: AbonnementsRepository
) : ViewModel() {

    val uiState: StateFlow<ListeUiState> = repository.observerActifs()
        .map { list ->
            if (list.isEmpty()) {
                ListeUiState.Empty
            } else {
                ListeUiState.Content(list)
            }
        }
        .catch { e ->
            emit(ListeUiState.Error(e.localizedMessage ?: "Erreur inconnue"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ListeUiState.Loading
        )

    fun archiverAbonnement(id: Long) {
        viewModelScope.launch {
            repository.archiver(id)
        }
    }

    fun supprimerAbonnement(id: Long) {
        viewModelScope.launch {
            repository.supprimer(id)
        }
    }
}
