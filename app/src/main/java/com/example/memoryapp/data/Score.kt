package com.example.memoryapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scores")
data class Score(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val playerId: Int,
    val points: Int,
    val timestamp: Long = System.currentTimeMillis()
)


