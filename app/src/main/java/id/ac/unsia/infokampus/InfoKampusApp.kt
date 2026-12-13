package id.ac.unsia.infokampus

import android.app.Application
import id.ac.unsia.infokampus.di.AppContainer

class InfoKampusApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
