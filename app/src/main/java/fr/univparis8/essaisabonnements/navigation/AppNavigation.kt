package fr.univparis8.essaisabonnements.navigation

import kotlinx.serialization.Serializable

sealed interface NavKey

@Serializable
data object ListeKey : NavKey

@Serializable
data class AjoutKey(val abonnementId: Long? = null) : NavKey

@Serializable
data object StatsKey : NavKey

@Serializable
data object ArchivesKey : NavKey
