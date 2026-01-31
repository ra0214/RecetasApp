package com.innovatech.recetas.core.di

import com.innovatech.recetas.core.network.RecipeApi
import com.innovatech.recetas.features.recipe.data.repositories.RecetasRepositoryImpl
import com.innovatech.recetas.features.recipe.domain.repositories.RecetasRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://www.themealdb.com/api/json/v1/1/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val recipeApi: RecipeApi by lazy {
        retrofit.create(RecipeApi::class.java)
    }

    val recetasRepository: RecetasRepository by lazy {
        RecetasRepositoryImpl(recipeApi)
    }
}
