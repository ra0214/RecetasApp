package com.innovatech.recetas.features.recipe.data.repositories

import com.innovatech.recetas.core.network.RecipeApi
import com.innovatech.recetas.features.recipe.data.datasources.remote.mapper.toDomain
import com.innovatech.recetas.features.recipe.domain.entities.Receta
import com.innovatech.recetas.features.recipe.domain.repositories.RecetasRepository

class RecetasRepositoryImpl(
    private val api: RecipeApi
) : RecetasRepository {

    override suspend fun searchRecipes(query: String): List<Receta> {
        val response = api.searchRecipes(query)
        return response.meals?.map { it.toDomain() } ?: emptyList()
    }

    override suspend fun getRecipeById(id: String): Receta? {
        val response = api.getRecipeById(id)
        return response.meals?.firstOrNull()?.toDomain()
    }
}
