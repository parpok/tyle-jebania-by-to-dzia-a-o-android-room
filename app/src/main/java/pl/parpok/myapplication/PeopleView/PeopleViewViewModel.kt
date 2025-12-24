package pl.parpok.myapplication.PeopleView

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import pl.parpok.myapplication.data.Person
import pl.parpok.myapplication.data.PersonRepository

data class PeopleUiState(
    val personDetails: PersonDetails = PersonDetails(),
    val isEntryValid: Boolean = false
)

data class PersonDetails(
    val id: Int = 0,
    val name: String? = ""
)

fun PersonDetails.toPerson(): Person = Person(
    id = id,
    name = name
)

fun Person.toPersonDetails(): PersonDetails = PersonDetails(
    id = id,
    name = name
)

class PeopleViewViewModel(
    private val personRepository: PersonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PeopleUiState())
    val uiState: StateFlow<PeopleUiState> = _uiState.asStateFlow()

    val people: StateFlow<List<Person>> = personRepository.getAllPeopleStream()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun updateUiState(personDetails: PersonDetails) {
        _uiState.update {
            it.copy(
                personDetails = personDetails,
                isEntryValid = validateInput(personDetails)
            )
        }
    }

    private fun validateInput(uiState: PersonDetails = _uiState.value.personDetails): Boolean {
        return with(uiState) {
            name?.isNotBlank() ?: false
        }
    }

    suspend fun insertPerson() {
        if (validateInput()) {
             personRepository.insertPerson(uiState.value.personDetails.toPerson())
        }
    }

    suspend fun deletePerson(person: Person) {
        personRepository.deletePerson(person)
    }

}