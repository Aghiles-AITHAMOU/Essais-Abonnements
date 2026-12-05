package fr.univparis8.essaisabonnements.ui.ajout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.univparis8.essaisabonnements.data.Abonnement
import fr.univparis8.essaisabonnements.data.AbonnementsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AjoutViewModel(
    private val repository: AbonnementsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AjoutUiState())
    val uiState: StateFlow<AjoutUiState> = _uiState.asStateFlow()

    fun updateNom(nom: String) {
        _uiState.update { current ->
            current.copy(nom = nom, estValide = valider(nom, current.prix))
        }
    }

    fun updatePrix(prix: String) {
        _uiState.update { current ->
            current.copy(prix = prix, estValide = valider(current.nom, prix))
        }
    }

    fun updatePeriodicite(periodicite: String) {
        _uiState.update { it.copy(periodicite = periodicite) }
    }

    fun updateCategorie(categorie: String) {
        _uiState.update { it.copy(categorie = categorie) }
    }

    fun updateEssaiGratuit(estEssai: Boolean) {
        _uiState.update { it.copy(estEssaiGratuit = estEssai) }
    }

    fun updateLienResiliation(lien: String) {
        _uiState.update { it.copy(lienResiliation = lien) }
    }

    fun updateNote(note: String) {
        _uiState.update { it.copy(noteLibre = note) }
    }

    private fun valider(nom: String, prix: String): Boolean {
        val prixVal = prix.toDoubleOrNull()
        return nom.isNotBlank() && prixVal != null && prixVal > 0
    }

    fun sauvegarder(onSuccess: () -> Unit) {
        val state = _uiState.value
        val prixVal = state.prix.toDoubleOrNull() ?: 0.0
        if (!state.estValide) return

        viewModelScope.launch {
            repository.enregistrer(
                Abonnement(
                    nom = state.nom.trim(),
                    prix = prixVal,
                    periodicite = state.periodicite,
                    categorie = state.categorie,
                    prochainPrelevement = System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000,
                    estEssaiGratuit = state.estEssaiGratuit,
                    lienResiliation = state.lienResiliation.ifBlank { null },
                    noteLibre = state.noteLibre.ifBlank { null }
                )
            )
            onSuccess()
        }
    }
}
