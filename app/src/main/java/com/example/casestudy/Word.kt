package com.example.casestudy

data class Word(
    val id: Long = 0, // Long holds more values than Int, and Room needs a stable id.
    val title: String,
    val meaning: String,
    val synonym: String,
    val details: String,
    val completed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis() // used by "Sort by Date"
)
