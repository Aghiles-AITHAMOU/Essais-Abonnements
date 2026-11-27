package fr.univparis8.essaisabonnements.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AbonnementDao {

    @Query("SELECT * FROM abonnements WHERE estArchive = 0 ORDER BY prochainPrelevement ASC")
    fun observerActifs(): Flow<List<AbonnementEntity>>

    @Query("SELECT * FROM abonnements WHERE estArchive = 1 ORDER BY dateArchivage DESC")
    fun observerArchives(): Flow<List<AbonnementEntity>>

    @Query("SELECT * FROM abonnements WHERE id = :id")
    fun observerParId(id: Long): Flow<AbonnementEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insererOuMettreAJour(abonnement: AbonnementEntity)

    @Query("UPDATE abonnements SET estArchive = 1, dateArchivage = :dateArchivage WHERE id = :id")
    suspend fun archiver(id: Long, dateArchivage: Long)

    @Query("DELETE FROM abonnements WHERE id = :id")
    suspend fun supprimer(id: Long)
}
