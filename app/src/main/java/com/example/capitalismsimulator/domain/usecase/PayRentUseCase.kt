package com.example.capitalismsimulator.domain.usecase

import com.example.capitalismsimulator.domain.model.GameState
import com.example.capitalismsimulator.domain.repository.GameRepository

class PayRentUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(): GameState{
        val gameState = repository.getGameState()

        if (gameState.player.money < gameState.house.rent || gameState.gameOver){
            return gameState
        }

        val updatedPlayer = gameState.player.copy(
            money = gameState.player.money - gameState.house.rent
        )

        val updatedHouse = gameState.house.copy(
            daysLeft = gameState.house.daysLeft + 7
        )

        val updatedGameState = gameState.copy(
            player = updatedPlayer,
            house = updatedHouse
        )

        repository.saveGameState(updatedGameState)
        return updatedGameState
    }
}