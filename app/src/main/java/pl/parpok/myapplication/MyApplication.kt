package pl.parpok.myapplication

import android.app.Application
import pl.parpok.myapplication.data.AppContainer
import pl.parpok.myapplication.data.AppDataContainer

class MyApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
