package com.example.pokelist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.pokelist.ui.PokemonListScreen
import com.example.pokelist.ui.PokemonViewModel
import com.example.pokelist.ui.theme.PokeListTheme

class MainActivity : ComponentActivity() {

    private val viewModel: PokemonViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PokeListTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    PokemonListScreen(viewModel)
                }
            }
        }
    }
}
