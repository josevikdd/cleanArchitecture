package com.example.capitalismsimulator.di

import com.example.capitalismsimulator.data.repository.FakeGameRepository
import com.example.capitalismsimulator.domain.usecase.GetGameStateUseCase
import com.example.capitalismsimulator.domain.usecase.PayRentUseCase
import com.example.capitalismsimulator.domain.usecase.SleepUseCase
import com.example.capitalismsimulator.domain.usecase.WorkUseCase

object AppContainer {

    val gameRepository = FakeGameRepository()

    val getGameStateUseCase = GetGameStateUseCase(gameRepository)
    val payRentUseCase = PayRentUseCase(gameRepository)
    val sleepUseCase = SleepUseCase(gameRepository)
    val workUseCase = WorkUseCase(gameRepository)
}