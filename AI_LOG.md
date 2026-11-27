# Journal de développement assisté par IA (`AI_LOG.md`)

## Séance 1 — Initialisation, cadrage et refactorisation MVVM
- **Date :** 27/02/2026
- **Objectif :** Créer la structure du projet, ajouter les règles de cadrage `AGENTS.md`, `docs/donnees.md` et refactoriser l'écran Liste selon l'architecture MVVM + Jetpack Compose.
- **Outil & Modèle :** Assistant IA Android Studio
- **Prompts clés :**
  - Création des fichiers de cadrage (`AGENTS.md`, `AI_LOG.md`, `docs/donnees.md`).
  - Configuration de l'architecture MVVM (UiState sealed interface, StateFlow, composables stateless).
- **Décisions (Accepté / Modifié / Rejeté) :**
  - *Accepté* : Structuration propre par sous-packages de fonctionnalités (`ui/liste/`, `ui/ajout/`, `ui/stats/`, `ui/archives/`).
  - *Accepté* : Utilisation des ressources `strings.xml` et MaterialTheme.colorScheme pour éviter le texte et les couleurs en dur.
- **Bilan réflexif :**
  Le respect de `AGENTS.md` garantit la qualité du code Kotlin, l'absence de `!!`, la prévenance contre les fuites de mémoire et une meilleure testabilité avec des composants Compose stateless.
