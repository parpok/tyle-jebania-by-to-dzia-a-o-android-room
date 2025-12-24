package pl.parpok.myapplication.data

import android.content.Context

interface AppContainer {
    val personRepository: PersonRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val personRepository: PersonRepository by lazy {
        LocalPersonRepository(PersonDatabase.getDatabase(context).personDao())
    }
}
