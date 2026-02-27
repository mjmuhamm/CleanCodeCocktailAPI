package com.example.cocktailapi.states

// loading, error, success states
sealed class DrinksResult<out T> {
    object Loading : DrinksResult<Nothing>()
    data class Success<T>(val data: T): DrinksResult<T>()
    data class Error(val message: String) : DrinksResult<Nothing>()


}