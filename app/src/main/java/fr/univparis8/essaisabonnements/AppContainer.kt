package fr.univparis8.essaisabonnements

import android.content.Context
import fr.univparis8.essaisabonnements.data.AbonnementsRepository
import fr.univparis8.essaisabonnements.data.RoomAbonnementsRepository
import fr.univparis8.essaisabonnements.data.local.AppDatabase

class AppContainer(context: Context) {
    private val database: AppDatabase by lazy {
        AppDatabase.getInstance(context)
    }

    val abonnementsRepository: AbonnementsRepository by lazy {
        RoomAbonnementsRepository(database.abonnementDao())
    }
}
