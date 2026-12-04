package com.example.capitalismsimulator.domain.usecase

import com.example.capitalismsimulator.domain.model.GameState
import com.example.capitalismsimulator.domain.repository.GameRepository
import kotlin.random.Random

class WorkUseCase (
    private val repository: GameRepository
){

    operator fun invoke(): GameState{
        val gameState = repository.getGameState()

        if (!gameState.player.canWork || gameState.gameOver){
            return gameState
        }

        val updatedPlayer = gameState.player.copy(
            money = gameState.player.money + 15,
            energy = (gameState.player.energy - Random.nextInt(10, 21)).coerceAtLeast(0)
        )

        val updatedGameState = gameState.copy(
            player = updatedPlayer
        )

        repository.saveGameState(updatedGameState)
        return updatedGameState
    }
}