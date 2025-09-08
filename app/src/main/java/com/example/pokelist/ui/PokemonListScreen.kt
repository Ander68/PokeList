package com.example.pokelist.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.pokelist.data.PokemonEntry

@Composable
fun PokemonListScreen(viewModel: PokemonViewModel) {
    val pokemons by viewModel.pokemonList.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn {
            items(pokemons) { pokemon ->
                PokemonItem(pokemon)
            }
        }
    }
}

@Composable
fun PokemonItem(pokemon: PokemonEntry) {
    Column {
        Text(text = "Nombre: ${pokemon.name}")
        Text(text = "URL: ${pokemon.url}")
    }
}
