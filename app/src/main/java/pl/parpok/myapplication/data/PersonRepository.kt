package pl.parpok.myapplication.data

import kotlinx.coroutines.flow.Flow

// This is the "contract" or the "menu".
// It defines WHAT can be done, but not HOW it gets done.
interface PersonRepository {

    // "Get me a list of all people."
    fun getAllPeopleStream(): Flow<List<Person>>

    // "Get me a specific person by their ID."
    fun getPeopleByIDSteam(id: Int): Flow<Person?>

    // "Add this new person."
    suspend fun insertPerson(person: Person)

    // "Delete this person."
    suspend fun deletePerson(person: Person)
}

// This class is the "Chef" who works in the local kitchen.
// It promises to follow the PersonRepository contract.
class LocalPersonRepository(private val personDao: PersonDao) : PersonRepository {

    // Contract: You must have a function called getAllPeopleStream().
    // How I do it: I'll ask the personDao (the pantry) to get all items.
    override fun getAllPeopleStream(): Flow<List<Person>> = personDao.getAll() as Flow<List<Person>>

    // Contract: You must have a function called getPeopleByIDSteam().
    // How I do it: I'll ask the personDao to get an item by its ID.
    override fun getPeopleByIDSteam(id: Int): Flow<Person?> = personDao.getById(id)

    // Contract: You must have a function called insertPerson().
    // How I do it: I'll tell the personDao to insert this person.
    override suspend fun insertPerson(person: Person) {
        personDao.insert(person) // This calls the DAO's method
    }

    // Contract: You must have a function called deletePerson().
    // How I do it: I'll tell the personDao to delete this person.
    override suspend fun deletePerson(person: Person) {
        personDao.delete(person) // This calls the DAO's method
    }
}
