package com.example.di

import com.example.data.CocktailRepositoryImpl
import com.example.data.api.CocktailAPI
import com.example.domain.CocktailRepository
import com.example.domain.FetchInfoUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.create
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object CocktailModule {

    @Provides
    @Singleton
    fun provideCocktailApi(retrofit : Retrofit) : CocktailAPI {
        return retrofit.create(CocktailAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideFetchUseCase(cocktailRepository: CocktailRepository) : FetchInfoUseCase {
        return FetchInfoUseCase(cocktailRepository)
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class TodoRepoModule{
    @Binds
    @Singleton
    abstract fun bindCocktailRepository(impl: CocktailRepositoryImpl): CocktailRepository


}