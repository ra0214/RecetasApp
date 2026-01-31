package com.innovatech.recetas.features.recipe.domain.repositories

import com.innovatech.recetas.features.recipe.domain.entities.Receta

interface RecetasRepository {
    suspend fun searchRecipes(query: String): List<Receta>
    suspend fun getRecipeById(id: String): Receta?
}
