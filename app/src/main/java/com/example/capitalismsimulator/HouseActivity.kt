package com.example.capitalismsimulator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.capitalismsimulator.databinding.ActivityHouseBinding
import com.example.capitalismsimulator.presentation.GameViewModelFactory
import com.example.capitalismsimulator.presentation.game.GameUiState
import com.example.capitalismsimulator.presentation.game.GameViewModel

class HouseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHouseBinding
    private lateinit var viewModel: GameViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHouseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(
            this,
            GameViewModelFactory()
        )[GameViewModel::class.java]

        binding.btnPayRent.setOnClickListener {
            viewModel.onPayRent()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        viewModel.uiState.observe(this) { state ->
            render(state)
        }
    }

    private fun render(state: GameUiState) {
        binding.tvMoney.text = "Dinero: ${state.money} €"
        binding.tvRent.text = "Alquiler: ${state.rent} €"
        binding.tvDaysLeft.text = "Días restantes: ${state.daysLeft}"

        binding.btnPayRent.isEnabled = state.canPayRent
    }
}