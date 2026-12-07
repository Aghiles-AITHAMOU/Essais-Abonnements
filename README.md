# Essais & Abonnements

Application Android native développée en **Kotlin** et **Jetpack Compose**, suivant une architecture **MVVM + Repository** et un stockage 100% local avec **Room**.

## Fonctionnalités (F1 à F5)
- **F1 : Gestion des abonnements** : Ajout, modification et suppression d'abonnements avec sélection de la périodicité (hebdomadaire, mensuelle, annuelle) et de la catégorie.
- **F2 : Synthèse budgétaire** : Calcul automatique des totaux mensuels et annuels, avec répartition par catégorie.
- **F3 : Alertes d'essai gratuit** : Notification automatique et bannière d'alerte déclenchées 2 jours avant l'expiration d'un essai gratuit.
- **F4 : Liens de résiliation & Notes** : Accès direct en un clic au lien de résiliation web et mémos personnels.
- **F5 : Archives & Économies** : Archivage des abonnements résiliés avec calcul des économies annuelles réalisées.

## Architecture technique
- **UI** : 100% Jetpack Compose (Material 3, Navigation Compose, `collectAsStateWithLifecycle`).
- **Persistance** : Room Database (`AppDatabase`, DAO, entités).
- **Background Work** : WorkManager pour la vérification quotidienne des échéances.
- **Sécurité & Qualité** : Zéro opérateur `!!`, aucune couleur en dur, internationalisation via `strings.xml`, gestion rigoureuse des nulls.

## Instructions de compilation
1. Ouvrir le projet dans Android Studio.
2. Synchroniser le projet avec Gradle.
3. Lancer l'application sur un appareil ou un émulateur :
   ```bash
   ./gradlew assembleDebug
   ```
4. Exécuter le lint :
   ```bash
   ./gradlew lintDebug
   ```
