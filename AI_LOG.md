# AI Log — Essais & Abonnements

## Journal de Développement IA

- **Date** : Février 2025
- **Outil / Modèle IA** : Assistant IA Android Studio / Gemini
- **Prompts clés** :
  - *"Implémente l'architecture Room, MVVM et les écrans Liste, Ajout, Stats, Archives selon AGENTS.md et donnees.md."*
  - *"Corrige les erreurs de compilation, les imports, le WorkManager et la navigation Compose."*
  - *"Crée le Design System Dark Violet, le composant partagé EmptyStateView et finalise la documentation."*
  - *"Applique la règle métier : un abonnement en essai gratuit a un prix forcé à 0 € et le champ prix est désactivé dans AjoutScreen."*
  - *"Corrige le bug critique d'écrasement des abonnements lors de l'insertion."*
  - *"Ajoute le délai de rappel réglable (F3) via SharedPreferences / AlertDialog et le support bilingue Français / Anglais."*
  - *"Convertis le widget vers Jetpack Glance (100% Compose) et ajoute la conversion des devises courantes (EUR, USD, GBP, CHF, CAD, JPY) avec Retrofit et cache hors-ligne."*
  - *"Corrige le bug d'affichage du sélecteur de catégories dans AjoutScreen pour le libellé 'Cloud / Productivité' en le plaçant en dernier et en organisant l'affichage par paires avec maxLines = 1, softWrap = false."*
  - *"Crée et configure une icône d'application Android moderne (Adaptive Icon) cohérente avec le thème Dark Violet."*

### Code Accepté, Modifié et Rejeté
- **Accepté** : Structure de base des entités Room, DAO, Repositories, ViewModels et StateFlow, squelettes des écrans Jetpack Compose.
- **Modifié** :
  - Correction de l'emplacement et des imports d'`AppContainer` pour éviter les erreurs de packages croisés.
  - Extraction de la logique de formatage de dates et de prix dans `ui/utils/Formatting.kt` pour éviter les erreurs de lint `NonObservableLocale`.
  - Intégration de `EssaisAbonnementsTheme` dans `MainActivity` et tous les previews.
  - Implémentation de la règle métier "Essai gratuit = 0 €" dans `AjoutViewModel` / `AjoutScreen` et gestion robuste des cas limites à 0.0 dans `StatsViewModel`.
  - Normalisation de `abonnementId` dans `AjoutViewModel` pour forcer `0L` en mode création et éviter l'écrasement des entrées par Room.
  - Ajout du paramétrage du délai de rappel (1, 2, 3 ou 7 jours) via SharedPreferences et l'icône Paramètres de `ListeScreen` (`RappelWorker`).
  - Création de `res/values-en/strings.xml` pour le support bilingue complet Français / Anglais.
  - Migration complète du widget vers Jetpack Glance (`EssaisWidget`, `EssaisWidgetReceiver`, mise à jour automatique via `RoomAbonnementsRepository`).
  - Implémentation de `DeviseRepository` avec Retrofit (API Frankfurter v2) et cache SharedPreferences avec taux de secours hors-ligne pour la conversion des devises (EUR, USD, GBP, CHF, CAD, JPY) dans le formulaire d'ajout/modification.
  - Refonte du sélecteur de catégories dans `AjoutScreen` : placement de "Cloud / Productivité" en dernière position sur toute la largeur (`Modifier.fillMaxWidth()`) et affichage des catégories courtes par paires avec `maxLines = 1`, `softWrap = false`.
  - Création des Vector Drawables de l'Adaptive Icon (`ic_launcher_background.xml`, `ic_launcher_foreground.xml`, `ic_launcher_monochrome.xml`) et configuration dans `mipmap-anydpi-v26/` (`ic_launcher.xml` et `ic_launcher_round.xml`).
- **Rejeté** : Utilisation d'opérateurs `!!` ou de couleurs en dur suggérés initialement dans des exemples de code génériques, systématiquement remplacés par des appels sécurisés (`?.`, `?:`) et `MaterialTheme.colorScheme`.

---

## Erreurs concrètes introduites par l'IA et corrigées

### Erreur 1 : Incohérence de package pour `AppContainer`
- **Description** : L'IA a initialement placé `AppContainer.kt` dans le package `fr.univparis8.essaisabonnements` mais a généré des instructions d'importation pointant vers `fr.univparis8.essaisabonnements.data.AppContainer` dans `EssaisAbonnementsApplication.kt`.
- **Détection & Correction** : Détecté lors de la compilation Gradle (`e: Unresolved reference 'AppContainer'`). Corrigé en alignant les déclarations de package et en supprimant l'import superflu (les classes de la même racine étant accessibles directement).

### Erreur 2 : Violation de l'observation de la locale dans Compose (`NonObservableLocale`)
- **Description** : L'IA a inséré des appels directs à `Locale.getDefault()` à l'intérieur de fonctions `@Composable` (`SimpleDateFormat` et `String.format`) pour formater les prix et les dates.
- **Détection & Correction** : Détecté par l'analyse statique de lint (`./gradlew lintDebug`). Corrigé en extrayant le formatage dans des fonctions utilitaires non composables situées dans `ui/utils/Formatting.kt`.

### Erreur 3 : Écrasement des abonnements lors de l'insertion (ID par défaut à `-1L`)
- **Description** : L'argument de navigation `abonnementId` par défaut était configuré à `-1L` pour les nouvelles créations. `AjoutViewModel` récupérait `-1L` via `SavedStateHandle` et transmettait `id = -1L` à Room lors de l'enregistrement. Room (`@Insert(onConflict = OnConflictStrategy.REPLACE)`) interprétait `id = -1L` comme une clé primaire explicite (et non `0L` pour l'auto-incrémentation), ce qui faisait que chaque nouvel abonnement écrasait le précédent en occupant la même clé `-1`.
- **Détection & Correction** : Détecté lors de tests fonctionnels où l'ajout d'un second abonnement remplaçait le premier. Corrigé dans `AjoutViewModel` en filtrant `abonnementId` : si `rawId <= 0L`, il est normalisé à `null`, garantissant que l'entité transmise à Room utilise `0L` pour que l'auto-incrémentation génère des clés uniques.

---

## Bilan Réflexif

### 1. Où l'IA a fait gagner le plus de temps
L'intelligence artificielle a été particulièrement précieuse pour accélérer le développement répétitif (boilerplate) :
- La mise en place initiale du code source Room (génération des entités annotées, des DAO et du mapping des entités vers les modèles domaine).
- La structure de base des ViewModels basés sur `StateFlow` et `SharingStarted.WhileSubscribed`.
- Le squelette des écrans Jetpack Compose Material 3 (listes, cartes, champs de saisie, chips, barres de navigation) et la rédaction des documentations (`README.md`, politiques de confidentialité et fiche store).

### 2. Où l'IA a induit en erreur
Malgré ses performances, l'IA a montré des limites nécessitant une vigilance constante du développeur :
- **Gestion des imports et packages** : Génération de chemins d'importation incorrects ou redondants entre les sous-packages (`.data`, `.ui`).
- **Règles spécifiques à Compose** : Utilisation d'API sensibles au contexte d'exécution (comme `Locale.getDefault()` dans des scopes Composable) qui échappent aux vérifications purement syntaxiques et nécessitent les outils de lint d'Android Studio.
- **Rigidité des contrats de données** : Tendance à modifier implicitement les types (par exemple, en créant des enums Kotlin pour `Periodicite` ou `Categorie`) alors que le dictionnaire de données `docs/donnees.md` exigeait strictement des `String`.

### 3. Ce qui serait fait différemment sur un prochain projet
Pour un projet futur, la méthodologie serait affinée sur les points suivants :
- **Fixation stricte des contrats de données dès le premier jour** : Valider et verrouiller le dictionnaire de données (`docs/donnees.md`) et interdire à l'IA toute initiative sur les types primitifs vs enums avant d'implémenter les couches UI.
- **Intégration continue du linter** : Lancer `./gradlew lintDebug` dès l'implémentation de chaque écran pour intercepter immédiatement les violations de bonnes pratiques Compose (comme `NonObservableLocale` ou `InlinedApi`) plutôt que de les traiter en fin de parcours.
- **Modularisation des tests unitaires** : Écrire les tests des ViewModels et des Repositories en parallèle du code de production pour valider le comportement métier de manière autonome.
