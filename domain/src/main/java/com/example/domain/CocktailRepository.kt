package com.example.domain

interface CocktailRepository {
    suspend fun getCocktailsByName(name: String) : CocktailResponse
}