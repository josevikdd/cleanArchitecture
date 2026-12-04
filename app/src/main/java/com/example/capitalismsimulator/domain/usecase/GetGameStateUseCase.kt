package com.example.capitalismsimulator.domain.usecase

import com.example.capitalismsimulator.domain.model.GameState
import com.example.capitalismsimulator.domain.repository.GameRepository

class GetGameStateUseCase(
    private val repository: GameRepository
) {

    operator fun invoke(): GameState {
        return repository.getGameState()
    }
}