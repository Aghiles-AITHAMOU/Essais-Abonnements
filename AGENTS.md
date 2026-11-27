# Instructions de développement — Essais & Abonnements

## Présentation
Application Android native en Kotlin et Jetpack Compose (module unique `app`, package `fr.univparis8.essaisabonnements`).
Données 100% locales avec Room, architecture MVVM + Repository, Jetpack Compose UI.

## Règles Kotlin & Sécurité
- Interdiction stricte de l'opérateur `!!` (utiliser `?.`, `?:` ou une gestion explicite).
- Privilégier `val` et les collections immuables (`filter`, `map`, `sumOf`).
- Aucune clé d'API ou secret dans le code ou les prompts.

## Architecture & UI (Jetpack Compose)
- 100% Jetpack Compose : jamais de XML layout ni de Fragment.
- Organisation par écran dans `ui/<ecran>/` (`<Ecran>Route.kt`, `<Ecran>Screen.kt`, `<Ecran>ViewModel.kt`).
- `XRoute` connecte le ViewModel et collecte l'état via `collectAsStateWithLifecycle()`.
- `XScreen` est stateless : reçoit uniquement un `UiState` (sealed interface), des lambdas et `modifier: Modifier = Modifier`.
- Fournir une `@Preview` par état du `UiState` (Loading, Empty, Content, Error).
- État privé dans le ViewModel (`private val _uiState = MutableStateFlow(...)`), exposé en `StateFlow` public.
- Aucun texte en dur : utiliser `stringResource(R.string....)` dans `res/values/strings.xml`.
- Aucune couleur en dur (`Color(0xFF...)`) : utiliser `MaterialTheme.colorScheme`.
- Renseigner `contentDescription` sur chaque `Icon`.

## Données & Persistance (Room)
- Le fichier `docs/donnees.md` fait foi : aucun champ, type ou nom différent sans validation.
- Entités (`@Entity`), DAO (`@Dao`) et `AppDatabase` placés dans `data/local/`.
- Toutes les fonctions DAO doivent être `suspend` ou retourner un `Flow`.
- Interdiction d'utiliser `allowMainThreadQueries` ou `fallbackToDestructiveMigration`.
- L'UI ne manipule que le modèle domaine `Abonnement`, jamais `AbonnementEntity`.

## Validation avant commit
- Compiler : `./gradlew assembleDebug`
- Vérifier le lint : `./gradlew lint`
