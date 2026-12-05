package com.example.capitalismsimulator.presentation.game

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.capitalismsimulator.di.AppContainer.payRentUseCase
import com.example.capitalismsimulator.di.AppContainer.sleepUseCase
import com.example.capitalismsimulator.di.AppContainer.workUseCase
import com.example.capitalismsimulator.domain.model.GameState
import com.example.capitalismsimulator.domain.usecase.GetGameStateUseCase
import com.example.capitalismsimulator.domain.usecase.PayRentUseCase
import com.example.capitalismsimulator.domain.usecase.SleepUseCase
import com.example.capitalismsimulator.domain.usecase.WorkUseCase

class GameViewModel(
    val getGameStateUseCase: GetGameStateUseCase,
    val getPayRentUseCase: PayRentUseCase,
    val getSleepUseCase: SleepUseCase,
    val getWorkUseCase: WorkUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData<GameUiState>()

    val uiState: LiveData<GameUiState>
        get() = _uiState

    init {
        updateUi(getGameStateUseCase())
    }

    fun onWork(){
        updateUi(workUseCase())
    }

    fun onSleep(){
        updateUi(sleepUseCase())
    }

    fun onPayRent(){
        updateUi(payRentUseCase())
    }

    fun refresh(){
        updateUi(getGameStateUseCase())
    }

    private fun updateUi(gameState: GameState) {
        _uiState.value = GameUiState(
            name = gameState.player.name,
            money = gameState.player.money,
            energy = gameState.player.energy,
            rent = gameState.house.rent,
            daysLeft = gameState.house.daysLeft,
            actualDay = gameState.actualDay,
            canWork = gameState.player.canWork && !gameState.gameOver,
            canPayRent = gameState.player.money > gameState.house.rent && !gameState.gameOver,
            canSleep = gameState.house.daysLeft > 0 && !gameState.gameOver,
            gameOver = gameState.gameOver
        )
    }
}