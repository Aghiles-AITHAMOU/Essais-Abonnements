package fr.univparis8.essaisabonnements.data

import kotlinx.coroutines.flow.Flow
import fr.univparis8.essaisabonnements.data.Periodicite
import fr.univparis8.essaisabonnements.data.Categorie
import fr.univparis8.essaisabonnements.data.local.AbonnementDao
import fr.univparis8.essaisabonnements.data.remote.TauxDeChange

interface AbonnementsRepository {
    private val dap : AbonnementDao,
    private val api : TauxDeChange
    fun observerActifs(): Flow<List<Abonnement>>
    fun observerArchives(): Flow<List<Abonnement>>
    fun observerParId(id: Long): Flow<Abonnement?>
    suspend fun enregistrer(abonnement: Abonnement)
    suspend fun archiver(id: Long, dateArchivage: Long = System.currentTimeMillis())
    suspend fun supprimer(id: Long)

    suspend fun obtenirMontantEuro(abonnement : Abonnement): Double /*{
        if (abonnement.devise  != "EUR"){
            return abonnement.prix / api.obtenirTauxDeChange(abonnement.devise, "EUR")
        }
        return abonnement.prix
    }*/ // à utliser plus tard c'est pour la tausx de change
}
