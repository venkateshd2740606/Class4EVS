package com.class4evs.multiplayer

import com.class4evs.domain.model.Class4EVSGame
import com.class4evs.domain.model.Difficulty
import com.class4evs.domain.model.EvsStepMode
import com.class4evs.domain.model.MultiplayerMode
import com.class4evs.domain.model.MultiplayerSession
import com.class4evs.engine.Class4EVSEngine
import com.class4evs.engine.Class4EVSGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class4EVSGame? = null
    private var botGame: Class4EVSGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class4EVSGenerator.generate(seed, 1, difficulty)
        val game = Class4EVSEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class4EVSGame? = playerGame

    fun applyPlayerAction(game: Class4EVSGame, action: (Class4EVSGame) -> Class4EVSGame): Class4EVSGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class4EVSGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            EvsStepMode.STORY -> {
                if (Class4EVSEngine.canNextStoryLine(game)) {
                    Class4EVSEngine.nextStoryLine(game)
                } else {
                    Class4EVSEngine.nextStep(game)
                }
            }
            EvsStepMode.QUIZ -> {
                val answer = Class4EVSEngine.botQuizAnswer(game) ?: return game
                val answered = Class4EVSEngine.selectQuizAnswer(game, answer)
                if (answered.lastAnswerCorrect == true) Class4EVSEngine.nextStep(answered) else answered
            }
            EvsStepMode.STICKER -> Class4EVSEngine.collectSticker(game)
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class4EVSGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = Class4EVSEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
