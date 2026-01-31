package com.innovatech.recetas.core.network

import com.innovatech.recetas.features.recipe.data.datasources.remote.model.RecetasResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RecipeApi {
    @GET("search.php")
    suspend fun searchRecipes(@Query("s") query: String): RecetasResponse

    @GET("filter.php")
    suspend fun filterByCategory(@Query("c") category: String): RecetasResponse

    @GET("lookup.php")
    suspend fun getRecipeById(@Query("i") id: String): RecetasResponse
}
