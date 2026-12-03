package com.example.capitalismsimulator.domain.model

data class Player (
    val name: String,
    val money: Int,
    val energy: Int
) {
    val canWork: Boolean
        get() = energy > 0
}