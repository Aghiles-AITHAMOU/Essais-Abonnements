package fr.univparis8.essaisabonnements.ui.ajout

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.univparis8.essaisabonnements.data.Abonnement
import fr.univparis8.essaisabonnements.data.AbonnementsRepository
import fr.univparis8.essaisabonnements.data.remote.DeviseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AjoutViewModel(
    private val repository: AbonnementsRepository,
    private val deviseRepository: DeviseRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val rawId: Long? = savedStateHandle.get<Long>("abonnementId")
    private val abonnementId: Long? = if (rawId != null && rawId > 0L) rawId else null

    private val _uiState = MutableStateFlow(AjoutUiState(abonnementId = abonnementId))
    val uiState: StateFlow<AjoutUiState> = _uiState.asStateFlow()

    init {
        if (abonnementId != null) {
            viewModelScope.launch {
                val ab = repository.observerParId(abonnementId).first()
                if (ab != null) {
                    _uiState.update {
                        it.copy(
                            nom = ab.nom,
                            prix = ab.prix.toString(),
                            devise = ab.devise,
                            periodicite = ab.periodicite,
                            categorie = ab.categorie,
                            prochainPrelevement = ab.prochainPrelevement,
                            estEssaiGratuit = ab.estEssaiGratuit,
                            lienResiliation = ab.lienResiliation ?: "",
                            noteLibre = ab.noteLibre ?: "",
                            estValide = valider(ab.nom, ab.prix.toString(), ab.estEssaiGratuit)
                        )
                    }
                }
            }
        }
    }

    fun updateNom(nom: String) {
        _uiState.update { current ->
            current.copy(nom = nom, estValide = valider(nom, current.prix, current.estEssaiGratuit))
        }
    }

    fun updatePrix(prix: String) {
        val normalizedPrix = prix.replace(',', '.')
        _uiState.update { current ->
            if (current.estEssaiGratuit) {
                current.copy(prix = "0", estValide = valider(current.nom, "0", true))
            } else {
                current.copy(prix = prix, estValide = valider(current.nom, normalizedPrix, false))
            }
        }
    }

    fun updateDevise(devise: String) {
        _uiState.update { it.copy(devise = devise) }
    }

    fun getEstimatedEur(): Double? {
        val state = _uiState.value
        val prixVal = state.prix.replace(',', '.').toDoubleOrNull() ?: return null
        return if (state.devise == "EUR") null else deviseRepository.convertToEur(prixVal, state.devise)
    }

    fun updatePeriodicite(periodicite: String) {
        _uiState.update { it.copy(periodicite = periodicite) }
    }

    fun updateCategorie(categorie: String) {
        _uiState.update { it.copy(categorie = categorie) }
    }

    fun updateProchainPrelevement(timestamp: Long) {
        _uiState.update { it.copy(prochainPrelevement = timestamp) }
    }

    fun updateEssaiGratuit(estEssai: Boolean) {
        _uiState.update { current ->
            val newPrix = if (estEssai) "0" else ""
            current.copy(
                estEssaiGratuit = estEssai,
                prix = newPrix,
                devise = "EUR",
                estValide = valider(current.nom, newPrix, estEssai)
            )
        }
    }

    fun updateLienResiliation(lien: String) {
        _uiState.update { it.copy(lienResiliation = lien) }
    }

    fun updateNote(note: String) {
        _uiState.update { it.copy(noteLibre = note) }
    }

    private fun valider(nom: String, prix: String, estEssai: Boolean): Boolean {
        val prixVal = prix.replace(',', '.').toDoubleOrNull()
        return if (estEssai) {
            nom.isNotBlank() && prixVal != null && prixVal == 0.0
        } else {
            nom.isNotBlank() && prixVal != null && prixVal > 0.0
        }
    }

    fun sauvegarder(onSuccess: () -> Unit) {
        val state = _uiState.value
        val prixSaisi = state.prix.replace(',', '.').toDoubleOrNull() ?: 0.0
        val prixVal = if (state.estEssaiGratuit) 0.0 else deviseRepository.convertToEur(prixSaisi, state.devise)
        if (!state.estValide) return

        viewModelScope.launch {
            val abonnement = Abonnement(
                id = state.abonnementId ?: 0L,
                nom = state.nom.trim(),
                prix = prixVal,
                devise = "EUR",
                periodicite = state.periodicite,
                categorie = state.categorie,
                prochainPrelevement = state.prochainPrelevement,
                estEssaiGratuit = state.estEssaiGratuit,
                lienResiliation = state.lienResiliation.ifBlank { null },
                noteLibre = state.noteLibre.ifBlank { null }
            )
            repository.enregistrer(abonnement)
            onSuccess()
        }
    }

    fun archiverAbonnement(onSuccess: () -> Unit) {
        val id = stateId() ?: return
        viewModelScope.launch {
            repository.archiver(id, System.currentTimeMillis())
            onSuccess()
        }
    }

    fun supprimerAbonnement(onSuccess: () -> Unit) {
        val id = stateId() ?: return
        viewModelScope.launch {
            repository.supprimer(id)
            onSuccess()
        }
    }

    private fun stateId(): Long? = _uiState.value.abonnementId
}
