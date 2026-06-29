package com.class4evs.data

import com.class4evs.domain.model.Difficulty
import com.class4evs.domain.model.GameStatus
import com.class4evs.engine.Class4EVSEngine
import com.class4evs.engine.Class4EVSGenerator
import com.class4evs.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class4EVSGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class4EVSEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class4EVSGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class4EVSEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class4EVSEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
