package com.example.capitalismsimulator.domain.usecase

import com.example.capitalismsimulator.domain.model.GameState
import com.example.capitalismsimulator.domain.repository.GameRepository
import kotlin.random.Random

class SleepUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState{
        val gameState = repository.getGameState()

        if (gameState.gameOver || !gameState.canSleep){
            return gameState
        }

        val updatedPlayer = gameState.player.copy(
            energy = (gameState.player.energy + Random.nextInt(40, 71)).coerceAtMost(100)
        )

        val updatedHouse = gameState.house.copy(
            daysLeft = (gameState.house.daysLeft - 1).coerceAtLeast(0)
        )

        val updatedGameState = gameState.copy(
            player = updatedPlayer,
            house = updatedHouse,
            actualDay = gameState.actualDay + 1
        )

        repository.saveGameState(updatedGameState)
        return updatedGameState
    }
}