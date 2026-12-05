package fr.univparis8.essaisabonnements

import android.app.Application
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import fr.univparis8.essaisabonnements.notifications.NotificationHelper
import fr.univparis8.essaisabonnements.notifications.RappelWorker
import java.util.concurrent.TimeUnit

class EssaisAbonnementsApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        //canal de notifs
        NotificationHelper.creerCanalNotification(this)
        //vérification
        val requeteRappel = PeriodicWorkRequestBuilder<RappelWorker>(
            24, TimeUnit.HOURS
        ).build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "verification_rappels_abonnements",
            ExistingPeriodicWorkPolicy.KEEP,
            requeteRappel
        )
    }
}
