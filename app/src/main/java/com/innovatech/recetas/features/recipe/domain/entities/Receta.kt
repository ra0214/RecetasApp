package com.innovatech.recetas.features.recipe.domain.entities

data class Receta(
    val id: String,
    val name: String,
    val imageUrl: String,
    val instructions: String? = null,
    val category: String? = null,
    val area: String? = null
)
