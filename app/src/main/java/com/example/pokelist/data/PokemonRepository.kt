package com.example.pokelist.data

class PokemonRepository {
    private val api = Service.api

    suspend fun getPokemonList(limit: Int = 20, offset: Int = 0): List<PokemonEntry> {
        return api.getPokemons(limit, offset).results
    }
}
