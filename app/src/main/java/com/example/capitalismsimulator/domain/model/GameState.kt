package com.example.capitalismsimulator.domain.model

data class GameState (
    val player: Player,
    val house: House,
    val actualDay: Int
)