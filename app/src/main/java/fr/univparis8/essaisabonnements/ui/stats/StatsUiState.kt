package fr.univparis8.essaisabonnements.ui.stats

data class StatsUiState(
    val totalMensuel: Double = 0.0,
    val totalAnnuel: Double = 0.0,
    val totalEconomies: Double = 0.0,
    val repartitionCategorie: Map<String, Double> = emptyMap(),
    val estVide: Boolean = true
)
