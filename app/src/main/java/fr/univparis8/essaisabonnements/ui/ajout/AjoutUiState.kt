package fr.univparis8.essaisabonnements.ui.ajout

data class AjoutUiState(
    val nom: String = "",
    val prix: String = "",
    val periodicite: String = "MENSUEL",
    val categorie: String = "DIVERTISSEMENT",
    val estEssaiGratuit: Boolean = false,
    val lienResiliation: String = "",
    val noteLibre: String = "",
    val estValide: Boolean = false
)
