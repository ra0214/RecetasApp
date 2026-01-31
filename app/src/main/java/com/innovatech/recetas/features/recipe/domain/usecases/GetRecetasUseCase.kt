package com.innovatech.recetas.features.recipe.domain.usecases

import com.innovatech.recetas.features.recipe.domain.entities.Receta
import com.innovatech.recetas.features.recipe.domain.repositories.RecetasRepository

class GetRecetasUseCase(
    private val repository: RecetasRepository
) {
    suspend fun search(query: String): Result<List<Receta>> {
        return try {
            val recipes = repository.searchRecipes(query)
            Result.success(recipes)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getById(id: String): Result<Receta?> {
        return try {
            val recipe = repository.getRecipeById(id)
            Result.success(recipe)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
