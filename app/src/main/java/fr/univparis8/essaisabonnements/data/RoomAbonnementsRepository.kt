package fr.univparis8.essaisabonnements.data

import fr.univparis8.essaisabonnements.data.local.AbonnementDao
import fr.univparis8.essaisabonnements.data.local.AbonnementEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomAbonnementsRepository(
    private val dao: AbonnementDao
) : AbonnementsRepository {

    override fun observerActifs(): Flow<List<Abonnement>> =
        dao.observerActifs().map { list -> list.map { it.versAbonnement() } }

    override fun observerArchives(): Flow<List<Abonnement>> =
        dao.observerArchives().map { list -> list.map { it.versAbonnement() } }

    override fun observerParId(id: Long): Flow<Abonnement?> =
        dao.observerParId(id).map { it?.versAbonnement() }

    override suspend fun enregistrer(abonnement: Abonnement) {
        dao.insererOuMettreAJour(abonnement.versEntity())
    }

    override suspend fun archiver(id: Long, dateArchivage: Long) {
        dao.archiver(id, dateArchivage)
    }

    override suspend fun supprimer(id: Long) {
        dao.supprimer(id)
    }

    override suspend fun obtenirMontantEuro(abonnement: Abonnement): Double {
        return abonnement.prix
    }

    private fun AbonnementEntity.versAbonnement() = Abonnement(
        id = id,
        nom = nom,
        prix = prix,
        devise = devise,
        periodicite = periodicite,
        categorie = categorie,
        prochainPrelevement = prochainPrelevement,
        estEssaiGratuit = estEssaiGratuit,
        lienResiliation = lienResiliation,
        noteLibre = noteLibre,
        estArchive = estArchive,
        dateArchivage = dateArchivage
    )

    private fun Abonnement.versEntity() = AbonnementEntity(
        id = id,
        nom = nom,
        prix = prix,
        devise = devise,
        periodicite = periodicite,
        categorie = categorie,
        prochainPrelevement = prochainPrelevement,
        estEssaiGratuit = estEssaiGratuit,
        lienResiliation = lienResiliation,
        noteLibre = noteLibre,
        estArchive = estArchive,
        dateArchivage = dateArchivage
    )
}
