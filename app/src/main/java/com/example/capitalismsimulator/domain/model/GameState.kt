package com.example.capitalismsimulator.domain.model

data class GameState (
    val player: Player,
    val house: House,
    val actualDay: Int
) {
    val gameOver: Boolean
        get() = house.daysLeft == 0 && house.rent > player.money

    val canSleep: Boolean
        get() = house.daysLeft > 0 && !gameOver
}