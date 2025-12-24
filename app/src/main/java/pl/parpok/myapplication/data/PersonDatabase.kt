package pl.parpok.myapplication.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [Person::class], version = 1)
abstract class PersonDatabase : RoomDatabase(){
    abstract fun personDao(): PersonDao

    companion object{
        @Volatile
        private var Instace: PersonDatabase? = null

        fun getDatabase(context: Context): PersonDatabase{
            return Instace ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PersonDatabase::class.java,
                    "person_database" // This is the file name for your database
                ).build()
                Instace = instance
                // return instance
                instance
            }
        }
    }
}