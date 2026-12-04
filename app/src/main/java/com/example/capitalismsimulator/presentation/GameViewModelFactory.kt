package com.example.capitalismsimulator.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.capitalismsimulator.di.AppContainer
import com.example.capitalismsimulator.presentation.game.GameViewModel

class GameViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        @Suppress("UNCHECKED_CAST")
        return GameViewModel(
            AppContainer.getGameStateUseCase,
            AppContainer.payRentUseCase,
            AppContainer.sleepUseCase,
            AppContainer.workUseCase
        ) as T
    }
}