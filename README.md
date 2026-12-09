# Essais & Abonnements

Application Android native développée en **Kotlin** et **Jetpack Compose**, conçue pour offrir un contrôle total et sécurisé sur les abonnements numériques et services récurrents.

## Présentation & Problème résolu
Dans un contexte où les abonnements mensuels et les périodes d'essai gratuit se multiplient (streaming, cloud, applications, services de sport ou de shopping), il est facile de perdre le fil de ses dépenses ou d'oublier de résilier un essai avant le premier prélèvement. 
**Essais & Abonnements** résout ce problème en centralisant la gestion de tous vos contrats de manière totalement transparente, sans nécessiter de compte en ligne ni de connexion Internet.

### Principe fondamental : 100% Local & Privé
Toutes vos données sont stockées exclusivement sur votre appareil grâce à une base de données **Room**. Aucun serveur distant n'est utilisé, garantissant une confidentialité absolue et un fonctionnement hors-ligne permanent.

---

## Fonctionnalités (F1 à F5 & Avancées)

- **F1 : Gestion complète des abonnements** : Ajout, modification et suppression d'abonnements avec choix du nom, du prix, de la devise (EUR, USD, GBP, CHF, CAD, JPY avec conversion automatique), de la périodicité (hebdomadaire, mensuelle, annuelle) et de la catégorie.
- **F2 : Synthèse budgétaire & Statistiques** : Calcul en temps réel des charges mensuelles et annuelles, accompagné d'une répartition claire des dépenses par catégorie.
- **F3 : Alertes de fin d'essai gratuit & Rappels réglables** : Notifications push locales (via WorkManager) avec délai de rappel paramétrable (1, 2, 3 ou 7 jours) et alertes spécifiques pour les essais gratuits.
- **F4 : Liens de résiliation & Notes libres** : Accès direct en un clic au lien web de résiliation et mémos personnels pour chaque service.
- **F5 : Archives & Économies réalisées** : Archivage des abonnements résiliés avec calcul automatique des économies annuelles cumulées.
- **Widget Écran d'accueil (Jetpack Glance)** : Widget 100 % Compose affichant le total mensuel et le prochain renouvellement en temps réel avec mise à jour automatique.
- **Support Bilingue (Français / Anglais)** : Traduction complète et naturelle de l'interface et des notifications.

---

## Architecture Technique & Arborescence

L'application suit une architecture **MVVM (Model-View-ViewModel) + Repository** avec des flux réactifs (`StateFlow`).

```
fr.univparis8.essaisabonnements/
│
├── data/                  # Sources de données et persistance Room
│   ├── local/             # Room Database, Daos, Entities
│   └── remote/            # DeviseRepository (Retrofit + Frankfurter API v2)
│
├── navigation/            # Gestion de la navigation Compose
│
├── notifications/         # WorkManager et gestion des notifications locales
│
├── ui/                    # Couche présentation (Jetpack Compose)
│   ├── ajout/             # Écran d'ajout / modification (Devises & Catégories)
│   ├── archives/          # Écran des archives et économies
│   ├── components/        # Composants partagés (EmptyStateView)
│   ├── liste/             # Écran principal (Abonnements & Paramètres de rappel)
│   ├── stats/             # Écran des statistiques et graphiques
│   ├── theme/             # Design System (Material 3 Dark Violet)
│   └── utils/             # Utilitaires de formatage (prix, dates)
│
├── widget/                # Widget Jetpack Glance (EssaisWidget & Receiver)
├── EssaisAbonnementsApplication.kt
├── MainActivity.kt
└── AppContainer.kt
```

---

## Captures d'écran (UI)

*Emplacements prévus pour les captures d'écran dans le dépôt :*
- `store/screenshots/liste.png` — Écran principal (Abonnements actifs & Résumé)
- `store/screenshots/ajout.png` — Écran d'ajout / modification d'un abonnement
- `store/screenshots/stats.png` — Écran des statistiques et répartition
- `store/screenshots/archives.png` — Écran des archives et économies

---

## Instructions de Compilation & Exécution

1. **Prérequis** : Android Studio Ladybug (ou version récente), JDK 11 ou supérieur, SDK Android 37.
2. **Clonage / Ouverture** : Ouvrir le dossier du projet dans Android Studio.
3. **Synchronisation Gradle** : Laisser Gradle synchroniser les dépendances.
4. **Compilation (Debug)** :
   ```bash
   ./gradlew assembleDebug
   ```
5. **Vérification du Lint** :
   ```bash
   ./gradlew lintDebug
   ```
6. **Exécution** : Lancer l'application sur un émulateur ou un appareil physique Android (compatible Android 13+ pour les notifications).
