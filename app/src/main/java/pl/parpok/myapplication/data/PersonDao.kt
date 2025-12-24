package pl.parpok.myapplication.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonDao {
    @Query("SELECT * FROM persons")
    fun getAll(): List<Person>

    @Query("SELECT * FROM persons WHERE id = :id")
    fun getById(id: Int): Flow<Person?>

    @Query("SELECT * FROM persons WHERE name = :name")
    fun getByName(name: String): List<Person>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(person: Person)

    @Delete
    suspend fun delete(person: Person)
}
