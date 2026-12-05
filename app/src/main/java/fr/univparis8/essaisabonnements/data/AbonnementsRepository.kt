package fr.univparis8.essaisabonnements.data

import kotlinx.coroutines.flow.Flow

interface AbonnementsRepository {
    fun observerActifs(): Flow<List<Abonnement>>
    fun observerArchives(): Flow<List<Abonnement>>
    fun observerParId(id: Long): Flow<Abonnement?>
    suspend fun enregistrer(abonnement: Abonnement)
    suspend fun archiver(id: Long, dateArchivage: Long = System.currentTimeMillis())
    suspend fun supprimer(id: Long)

    suspend fun obtenirMontantEuro(abonnement: Abonnement): Double
}
