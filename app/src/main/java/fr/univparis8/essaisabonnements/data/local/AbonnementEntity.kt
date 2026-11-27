package fr.univparis8.essaisabonnements.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import fr.univparis8.essaisabonnements.data.Categorie
import fr.univparis8.essaisabonnements.data.Periodicite

@Entity(tableName = "abonnements")
data class AbonnementEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nom: String,
    val prix: Double,
    val devise: String,
    val periodicite: Periodicite,
    val categorie: Categorie,
    val prochainPrelevement: Long,
    val estEssaiGratuit: Boolean,
    val lienResiliation: String?,
    val noteLibre: String?,
    val estArchive: Boolean,
    val dateArchivage: Long?
)
