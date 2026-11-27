package fr.univparis8.essaisabonnements.ui.liste

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.univparis8.essaisabonnements.data.Abonnement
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
                val maintenant = System.currentTimeMillis()
                val deuxJoursEnMs = 2L * 24 * 60 * 60 * 1000

                var mensuel = 0.0
                var annuel = 0.0

                list.forEach { ab ->
                    val coutM = when (ab.periodicite) {
                        "HEBDO" -> ab.prix * 4.33
                        "MENSUEL" -> ab.prix
                        "ANNUEL" -> ab.prix / 12.0
                        else -> ab.prix
                    }
                    mensuel += coutM
                    annuel += coutM * 12.0
                }

                val essaisProches = list.filter { ab ->
                    ab.estEssaiGratuit && (ab.prochainPrelevement - maintenant) in 0..deuxJoursEnMs
                }

                ListeUiState.Content(
                    abonnements = list,
                    totalMensuel = mensuel,
                    totalAnnuel = annuel,
                    essaisProches = essaisProches
                )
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
}
