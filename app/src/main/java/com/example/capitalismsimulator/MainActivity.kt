package com.example.capitalismsimulator

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.capitalismsimulator.databinding.ActivityMainBinding
import com.example.capitalismsimulator.presentation.game.GameUiState
import com.example.capitalismsimulator.presentation.GameViewModelFactory
import com.example.capitalismsimulator.presentation.game.GameViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: GameViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(
            this,
            GameViewModelFactory()
        )[GameViewModel::class.java]

        binding.btnWork.setOnClickListener {
            viewModel.onWork()
        }

        binding.btnSleep.setOnClickListener {
            viewModel.onSleep()
        }

        binding.btnHouse.setOnClickListener {
            val intent = Intent(this, HouseActivity::class.java)
            startActivity(intent)
        }

        viewModel.uiState.observe(this) { state ->
            render(state)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.refresh()
    }

    private fun render(state: GameUiState) {

        binding.tvName.text = "Ciudadano: ${state.name}"
        binding.tvMoney.text = "Dinero: ${state.money} €"
        binding.tvEnergy.text = "Energía: ${state.energy}"
        binding.tvDay.text = "Día: ${state.actualDay}"
        binding.tvRent.text = "Alquiler: ${state.rent} €"
        binding.tvDaysLeft.text = "Días restantes: ${state.daysLeft}"

        binding.btnWork.isEnabled = state.canWork
        binding.btnSleep.isEnabled = state.canSleep && !state.gameOver

        binding.tvGameOver.visibility =
            if (state.gameOver) View.VISIBLE else View.GONE
    }
}