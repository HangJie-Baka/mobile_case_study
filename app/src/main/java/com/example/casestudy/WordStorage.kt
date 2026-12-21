package com.example.casestudy

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update

@Dao
interface WordDao {

    // Difficulty: Easy - Explanation: Returns a live list of all words ordered by creation date, updating automatically when the table changes.
    @Query("SELECT * FROM words ORDER BY createdAt DESC")
    fun getAll(): LiveData<List<Word>>

    // Difficulty: Easy - Explanation: Returns a live word for the given id so the details screen updates or closes if it is deleted.
    @Query("SELECT * FROM words WHERE id = :id LIMIT 1")
    fun observeWord(id: Long): LiveData<Word?>

    // Difficulty: Easy - Explanation: Fetches one word by id once, used to prefill the edit form.
    @Query("SELECT * FROM words WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): Word?

    // Difficulty: Easy - Explanation: Inserts a new word into the Room database, replacing any conflicting row.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(word: Word)

    // Difficulty: Easy - Explanation: Updates an existing word in the Room database.
    @Update
    suspend fun update(word: Word)

    // Difficulty: Easy - Explanation: Deletes the given word from the Room database.
    @Delete
    suspend fun delete(word: Word)
}

@Database(entities = [Word::class], version = 1, exportSchema = false)
abstract class WordDatabase : RoomDatabase() {

    // Difficulty: Easy - Explanation: Provides the DAO used to access the words table.
    abstract fun wordDao(): WordDao

    companion object {
        @Volatile
        private var INSTANCE: WordDatabase? = null

        // Difficulty: Normal - Explanation: Creates and reuses the single database instance for the whole app in a thread-safe way.
        fun getInstance(context: Context): WordDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    WordDatabase::class.java,
                    "word_database"
                ).build().also { INSTANCE = it }
            }
    }
}
