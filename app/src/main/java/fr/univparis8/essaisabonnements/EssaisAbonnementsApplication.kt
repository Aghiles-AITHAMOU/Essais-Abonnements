package fr.univparis8.essaisabonnements

import android.app.Application

class EssaisAbonnementsApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
