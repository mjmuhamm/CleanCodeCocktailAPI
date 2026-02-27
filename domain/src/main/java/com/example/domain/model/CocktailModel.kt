package com.example.domain.model

import com.example.domain.CocktailResponse

data class CocktailModel(
    val drinks: List<Drink>?
)

sealed class CocktailResponseScreenState {
    object Nothing : CocktailResponseScreenState()
    data object Loading : CocktailResponseScreenState()
    data object Error : CocktailResponseScreenState()
    data class Success(val info: CocktailResponse) : CocktailResponseScreenState()
}