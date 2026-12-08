package fr.univparis8.essaisabonnements

import android.content.Context
import fr.univparis8.essaisabonnements.data.AbonnementsRepository
import fr.univparis8.essaisabonnements.data.RoomAbonnementsRepository
import fr.univparis8.essaisabonnements.data.local.AppDatabase
import fr.univparis8.essaisabonnements.data.remote.DeviseRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AppContainer(private val context: Context) {
    private val database: AppDatabase by lazy {
        AppDatabase.getInstance(context)
    }

    val deviseRepository: DeviseRepository by lazy {
        DeviseRepository(context).also { repo ->
            CoroutineScope(Dispatchers.IO).launch {
                repo.fetchAndCacheRates()
            }
        }
    }

    val abonnementsRepository: AbonnementsRepository by lazy {
        RoomAbonnementsRepository(database.abonnementDao(), context)
    }
}
