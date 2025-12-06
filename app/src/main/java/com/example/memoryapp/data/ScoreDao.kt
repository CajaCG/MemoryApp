package com.example.memoryapp.data

import androidx.room.*

@Dao
interface ScoreDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(score: Score): Long

    @Query("""
        SELECT scores.*, players.name as playerName, players.avatarUri as avatarUri
        FROM scores
        INNER JOIN players ON players.id = scores.playerId
        ORDER BY scores.points DESC, scores.timestamp DESC
    """)
    suspend fun getAllScoresDesc(): List<ScoreWithPlayer>

    @Query("SELECT * FROM scores WHERE playerId = :playerId ORDER BY points DESC")
    suspend fun getScoresForPlayer(playerId: Int): List<Score>
}

data class ScoreWithPlayer(
    @Embedded val score: Score,
    @ColumnInfo(name = "playerName") val playerName: String?,
    @ColumnInfo(name = "avatarUri") val avatarUri: String?
)
