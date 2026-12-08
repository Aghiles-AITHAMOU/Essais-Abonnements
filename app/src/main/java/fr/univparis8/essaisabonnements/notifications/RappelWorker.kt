package fr.univparis8.essaisabonnements.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import fr.univparis8.essaisabonnements.EssaisAbonnementsApplication
import kotlinx.coroutines.flow.first

class RappelWorker(context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val app = applicationContext as? EssaisAbonnementsApplication ?: return Result.failure()
        return try {
            val listeAbonnements = app.container.abonnementsRepository
                .observerActifs()
                .first()

            val prefs = applicationContext.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            val reminderDelay = prefs.getInt("reminder_delay_days", 1)

            val maintenant = System.currentTimeMillis()
            val msParJour = 86_400_000L

            listeAbonnements.forEach { abonnement ->
                val joursRestants = ((abonnement.prochainPrelevement - maintenant) / msParJour).toInt()

                val doitAlerter = if (abonnement.estEssaiGratuit) {
                    joursRestants in 0..2
                } else {
                    joursRestants in 0..reminderDelay
                }

                if (doitAlerter) {
                    NotificationHelper.afficherRappel(
                        context = applicationContext,
                        abonnement = abonnement,
                        joursRestants = joursRestants
                    )
                }
            }

            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
