package com.example.domain

import javax.inject.Inject

class FetchInfoUseCase@Inject constructor(private val repository: CocktailRepository) {
    suspend operator fun invoke(query: String) = repository.getCocktailsByName(query)
}