package com.class4evs.domain.repository

import com.class4evs.domain.model.Achievement
import com.class4evs.domain.model.ChallengeRecord
import com.class4evs.domain.model.ChallengeType
import com.class4evs.domain.model.Class4EVSGame
import com.class4evs.domain.model.Class4EVSLevel
import com.class4evs.domain.model.Difficulty
import com.class4evs.domain.model.EconomyState
import com.class4evs.domain.model.PuzzleProfile
import com.class4evs.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class4EVSGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class4EVSGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class4EVSGame?
    suspend fun createEndlessGame(wave: Int): Class4EVSGame
    suspend fun saveGame(game: Class4EVSGame): Long
    suspend fun getGame(gameId: Long): Class4EVSGame?
    suspend fun getInProgressGame(): Class4EVSGame?
    fun observeInProgressGame(): Flow<Class4EVSGame?>
    suspend fun completeGame(game: Class4EVSGame): Class4EVSGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class4EVSLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class4EVSGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class4EVSGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class4EVSGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class4evs.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class4evs.domain.model.UserPreferences) -> com.class4evs.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
