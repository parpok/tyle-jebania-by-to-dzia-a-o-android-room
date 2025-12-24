package pl.parpok.myapplication.PeopleView

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import pl.parpok.myapplication.MyApplication

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            PeopleViewViewModel(
                myApplication().container.personRepository
            )
        }
    }
}

fun CreationExtras.myApplication(): MyApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as MyApplication)
