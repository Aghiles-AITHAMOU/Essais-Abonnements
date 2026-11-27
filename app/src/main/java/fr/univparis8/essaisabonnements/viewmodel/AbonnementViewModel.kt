package fr.univparis8.essaisabonnements.viewmodel

import androidx.lifecycle.ViewModel
import fr.univparis8.essaisabonnements.model.Abonnement
import java.time.LocalDate

class AbonnementViewModel : ViewModel(){
    val listeAbonnementFactices = listOf(
        Abonnement(
            id = 1,
            nom = "Netflix",
            price = 13.49f,
            Category = "Divertissement",
            periodicity = "Mensuel",
            ProchainRenouvellement = LocalDate.of(2026, 11, 12),
            isFreeTrial = false,
            lienResiliation = "netflix.com/account",
            note = "Une Note"
        )
    )



}

