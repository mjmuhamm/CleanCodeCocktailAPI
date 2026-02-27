package com.example.domain

import com.example.domain.model.Drink

sealed class CocktailResponse {
    object Loading : CocktailResponse()
    data class Error(val msg : String) : CocktailResponse()
    data class Success(val info: Drink) : CocktailResponse()
}