package com.innovatech.recetas.features.recipe.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

data class RecetasResponse(
    @SerializedName("meals")
    val meals: List<MealDto>?
)

data class MealDto(
    @SerializedName("idMeal")
    val id: String,
    @SerializedName("strMeal")
    val name: String,
    @SerializedName("strMealThumb")
    val imageUrl: String,
    @SerializedName("strInstructions")
    val instructions: String? = null,
    @SerializedName("strCategory")
    val category: String? = null,
    @SerializedName("strArea")
    val area: String? = null
)
