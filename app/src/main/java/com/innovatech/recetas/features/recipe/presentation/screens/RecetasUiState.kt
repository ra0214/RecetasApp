package com.innovatech.recetas.features.recipe.presentation.screens

import com.innovatech.recetas.features.recipe.domain.entities.Receta

data class RecetasUiState(
    val isLoading: Boolean = false,
    val recipes: List<Receta> = emptyList(),
    val error: String? = null,
    val searchQuery: String = ""
)
