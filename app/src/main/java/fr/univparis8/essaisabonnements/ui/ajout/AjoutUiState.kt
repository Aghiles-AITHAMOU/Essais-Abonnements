package fr.univparis8.essaisabonnements.ui.ajout

data class AjoutUiState(
    val abonnementId: Long? = null,
    val nom: String = "",
    val prix: String = "",
    val devise: String = "EUR",
    val periodicite: String = "MENSUEL",
    val categorie: String = "DIVERTISSEMENT",
    val prochainPrelevement: Long = System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000,
    val estEssaiGratuit: Boolean = false,
    val lienResiliation: String = "",
    val noteLibre: String = "",
    val estValide: Boolean = false
)
