package com.example.data

import com.example.data.api.CocktailAPI
import com.example.domain.CocktailRepository
import com.example.domain.CocktailResponse
import javax.inject.Inject

class CocktailRepositoryImpl @Inject constructor(private val cocktailAPI : CocktailAPI) :
    CocktailRepository {

    override suspend fun getCocktailsByName(name: String): CocktailResponse {
        val response = cocktailAPI.searchCocktail(name)
        return CocktailResponse.Success(response)

    }

}