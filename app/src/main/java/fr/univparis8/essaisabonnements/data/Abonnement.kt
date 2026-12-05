package fr.univparis8.essaisabonnements.data

data class Abonnement(
    val id: Long = 0L,
    val nom: String,
    val prix: Double,
    val devise: String = "EUR",
    val periodicite: String = "MENSUEL",
    val categorie: String = "DIVERTISSEMENT",
    val prochainPrelevement: Long,
    val estEssaiGratuit: Boolean = false,
    val lienResiliation: String? = null,
    val noteLibre: String? = null,
    val estArchive: Boolean = false,
    val dateArchivage: Long? = null
)
