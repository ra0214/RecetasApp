package com.innovatech.recetas.features.recipe.data.datasources.remote.mapper

import com.innovatech.recetas.features.recipe.data.datasources.remote.model.MealDto
import com.innovatech.recetas.features.recipe.domain.entities.Receta

fun MealDto.toDomain(): Receta {
    return Receta(
        id = id,
        name = name,
        imageUrl = imageUrl,
        instructions = instructions,
        category = category,
        area = area
    )
}
