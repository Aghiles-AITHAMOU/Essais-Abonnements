package fr.univparis8.essaisabonnements.ui.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.univparis8.essaisabonnements.data.Abonnement
import fr.univparis8.essaisabonnements.data.AbonnementsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class StatsViewModel(
    repository: AbonnementsRepository
) : ViewModel() {

    val uiState: StateFlow<StatsUiState> = combine(
        repository.observerActifs(),
        repository.observerArchives()
    ) { actifs, archives ->
        calculerStats(actifs, archives)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StatsUiState()
    )

    private fun calculerStats(actifs: List<Abonnement>, archives: List<Abonnement>): StatsUiState {
        if (actifs.isEmpty() && archives.isEmpty()) {
            return StatsUiState(estVide = true)
        }

        var mensuel = 0.0
        var annuel = 0.0
        val mapCat = mutableMapOf<String, Double>()

        actifs.forEach { ab ->
            val coutMensuel = when (ab.periodicite) {
                "HEBDO" -> ab.prix * 4.33
                "MENSUEL" -> ab.prix
                "ANNUEL" -> ab.prix / 12.0
                else -> ab.prix
            }
            mensuel += coutMensuel
            annuel += coutMensuel * 12.0

            mapCat[ab.categorie] = (mapCat[ab.categorie] ?: 0.0) + coutMensuel
        }

        var economies = 0.0
        archives.forEach { ab ->
            val coutMensuel = when (ab.periodicite) {
                "HEBDO" -> ab.prix * 4.33
                "MENSUEL" -> ab.prix
                "ANNUEL" -> ab.prix / 12.0
                else -> ab.prix
            }
            economies += coutMensuel * 12.0
        }

        val estVide = actifs.isEmpty() && archives.isEmpty() || (mensuel == 0.0 && annuel == 0.0 && economies == 0.0 && actifs.all { it.estEssaiGratuit })

        return StatsUiState(
            totalMensuel = mensuel,
            totalAnnuel = annuel,
            totalEconomies = economies,
            repartitionCategorie = mapCat,
            estVide = estVide
        )
    }
}
