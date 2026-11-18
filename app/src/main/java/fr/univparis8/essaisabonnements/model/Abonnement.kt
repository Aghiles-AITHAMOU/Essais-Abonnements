package fr.univparis8.essaisabonnements.model

import java.time.LocalDate

//structure pour stcoker les données de l'abonnement

data class Abonnement(
    val id: Int = 0, //identifiant unique de l'abonnement
    val nom: String,
    val price: Float, //le prix de l'abonnement
    val Category: String, //le type de service
    val periodicity : String,
    val ProchainRenouvellement : LocalDate,
    val isFreeTrial: Boolean,
    val lienResiliation: String,
    val note: String
)
