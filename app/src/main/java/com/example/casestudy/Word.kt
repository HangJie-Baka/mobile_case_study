package com.example.casestudy

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class Word(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0, // 0 means "not saved yet", Room fills the real id.
    val title: String,
    val meaning: String,
    val synonym: String,
    val details: String,
    val completed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis() // used by "Sort by Date"
)