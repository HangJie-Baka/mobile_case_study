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

    // All words. LiveData means Room re-runs this query and pushes new data
    // whenever the table changes (insert / update / delete).
    @Query("SELECT * FROM words ORDER BY createdAt DESC")
    fun getAll(): LiveData<List<Word>>

    // One word, observed; emits null if it was deleted.
    @Query("SELECT * FROM words WHERE id = :id LIMIT 1")
    fun observeWord(id: Long): LiveData<Word?>

    // One word, one-shot read (used to fill the edit form).
    @Query("SELECT * FROM words WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): Word?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(word: Word)

    @Update
    suspend fun update(word: Word)

    @Delete
    suspend fun delete(word: Word)
}

@Database(entities = [Word::class], version = 1, exportSchema = false)
abstract class WordDatabase : RoomDatabase() {

    abstract fun wordDao(): WordDao

    companion object {
        @Volatile
        private var INSTANCE: WordDatabase? = null

        // Only one database instance should exist in the whole app.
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