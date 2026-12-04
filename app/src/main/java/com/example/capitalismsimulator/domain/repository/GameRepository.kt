package com.example.capitalismsimulator.domain.repository

import com.example.capitalismsimulator.domain.model.GameState

interface GameRepository {

    fun getGameState(): GameState

    fun saveGameState(gameState: GameState)
}