package com.example.capitalismsimulator.presentation.game

data class GameUiState (
    val name: String,
    val money: Int,
    val energy: Int,
    val rent: Int,
    val daysLeft: Int,
    val actualDay: Int,
    val canWork: Boolean,
    val canPayRent: Boolean,
    val canSleep: Boolean,
    val gameOver: Boolean
)
