package com.example.memoryapp.data

class Repository(private val db: AppDatabase) {
    private val playerDao = db.playerDao()
    private val scoreDao = db.scoreDao()

    // Players
    suspend fun insertPlayer(player: Player) = playerDao.insert(player)
    suspend fun updatePlayer(player: Player) = playerDao.update(player)
    suspend fun getPlayerById(id: Int) = playerDao.getPlayerById(id)
    suspend fun getAllPlayers() = playerDao.getAllPlayers()
    suspend fun getPlayerByName(name: String) = playerDao.getPlayerByName(name)

    // Scores
    suspend fun insertScore(score: Score) = scoreDao.insert(score)
    suspend fun getAllScoresDesc() = scoreDao.getAllScoresDesc()
    suspend fun getScoresForPlayer(playerId: Int) = scoreDao.getScoresForPlayer(playerId)
}
