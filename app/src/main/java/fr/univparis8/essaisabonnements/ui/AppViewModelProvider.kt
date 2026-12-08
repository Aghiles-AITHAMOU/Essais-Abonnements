package fr.univparis8.essaisabonnements.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import fr.univparis8.essaisabonnements.EssaisAbonnementsApplication
import fr.univparis8.essaisabonnements.ui.ajout.AjoutViewModel
import fr.univparis8.essaisabonnements.ui.archives.ArchivesViewModel
import fr.univparis8.essaisabonnements.ui.liste.ListeViewModel
import fr.univparis8.essaisabonnements.ui.stats.StatsViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            ListeViewModel(essaisAbonnementsApplication().container.abonnementsRepository)
        }
        initializer {
            AjoutViewModel(
                essaisAbonnementsApplication().container.abonnementsRepository,
                essaisAbonnementsApplication().container.deviseRepository,
                createSavedStateHandle()
            )
        }
        initializer {
            StatsViewModel(essaisAbonnementsApplication().container.abonnementsRepository)
        }
        initializer {
            ArchivesViewModel(essaisAbonnementsApplication().container.abonnementsRepository)
        }
    }
}

fun CreationExtras.essaisAbonnementsApplication(): EssaisAbonnementsApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as EssaisAbonnementsApplication)
