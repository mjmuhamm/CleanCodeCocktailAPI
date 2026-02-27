package com.example.data.api

import com.example.domain.CocktailResponse
import com.example.domain.model.Drink
import retrofit2.http.GET
import retrofit2.http.Query

interface CocktailAPI {

    @GET("search.php")
    suspend fun searchCocktail(@Query("s") query: String): Drink


}