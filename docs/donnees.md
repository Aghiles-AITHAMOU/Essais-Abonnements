# Dictionnaire de données — Essais & Abonnements

## Table `abonnements` (`AbonnementEntity`)

| Champ Kotlin | Type Kotlin | Colonne SQLite | Nullabilité | Signification et règles |
| :--- | :--- | :--- | :--- | :--- |
| `id` | `Long` | `INTEGER` | Obligatoire (`NOT NULL`) | Clé primaire auto-générée par Room (`0L` à l'insertion) |
| `nom` | `String` | `TEXT` | Obligatoire (`NOT NULL`) | Nom du service (ex: Netflix, Spotify) |
| `prix` | `Double` | `REAL` | Obligatoire (`NOT NULL`) | Montant de l'échéance (strictement positif) |
| `devise` | `String` | `TEXT` | Obligatoire (`NOT NULL`) | Code devise ISO (`EUR`, `USD`, `GBP`), défaut `"EUR"` |
| `periodicite` | `String` | `TEXT` | Obligatoire (`NOT NULL`) | Valeurs : `"HEBDO"`, `"MENSUEL"`, `"ANNUEL"` |
| `categorie` | `String` | `TEXT` | Obligatoire (`NOT NULL`) | Valeurs : `"DIVERTISSEMENT"`, `"SPORT"`, `"SHOPPING"`, `"CLOUD"`, `"AUTRE"` |
| `prochainPrelevement` | `Long` | `INTEGER` | Obligatoire (`NOT NULL`) | Timestamp en millisecondes (UTC) de la prochaine échéance |
| `estEssaiGratuit` | `Boolean` | `INTEGER` | Obligatoire (`NOT NULL`) | `true` si période d'essai (alerte J-2 activée) |
| `lienResiliation` | `String?` | `TEXT` | Optionnel (`NULL`) | URL de la page de résiliation |
| `noteLibre` | `String?` | `TEXT` | Optionnel (`NULL`) | Mémo libre de l'utilisateur |
| `estArchive` | `Boolean` | `INTEGER` | Obligatoire (`NOT NULL`) | `false` = actif, `true` = résilié/archivé |
| `dateArchivage` | `Long?` | `INTEGER` | Optionnel (`NULL`) | Timestamp en millisecondes de la résiliation (pour calcul des économies) |

## Requêtes DAO (`AbonnementDao`)
1. `observerActifs()` : `SELECT * FROM abonnements WHERE estArchive = 0 ORDER BY prochainPrelevement ASC` -> `Flow<List<AbonnementEntity>>`
2. `observerArchives()` : `SELECT * FROM abonnements WHERE estArchive = 1 ORDER BY dateArchivage DESC` -> `Flow<List<AbonnementEntity>>`
3. `observerParId(id: Long)` : `SELECT * FROM abonnements WHERE id = :id` -> `Flow<AbonnementEntity?>`
4. `insererOuMettreAJour(abonnement: AbonnementEntity)` : `@Upsert` -> `suspend`
5. `archiver(id: Long, dateArchivage: Long)` : `UPDATE abonnements SET estArchive = 1, dateArchivage = :dateArchivage WHERE id = :id` -> `suspend`
6. `supprimer(id: Long)` : `DELETE FROM abonnements WHERE id = :id` -> `suspend`
