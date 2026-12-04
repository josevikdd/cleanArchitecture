package com.example.capitalismsimulator.data.repository

import com.example.capitalismsimulator.domain.model.GameState
import com.example.capitalismsimulator.domain.model.Player
import com.example.capitalismsimulator.domain.model.House
import com.example.capitalismsimulator.domain.repository.GameRepository

class FakeGameRepository: GameRepository {

    private var gameState = GameState(
        player = Player(
            name = "Citizen17",
            money = 300,
            energy = 100
        ),

        house = House(
            rent = 500,
            daysLeft = 7
        ),
        actualDay = 1
    )

    override fun getGameState(): GameState {
        return gameState
    }

    override fun saveGameState(gameState: GameState) {
        this.gameState = gameState
    }
}