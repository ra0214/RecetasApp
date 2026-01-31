package com.innovatech.recetas.features.recipe.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.innovatech.recetas.features.recipe.domain.usecases.GetRecetasUseCase

class RecetasViewModelFactory(
    private val getRecetasUseCase: GetRecetasUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RecetasViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RecetasViewModel(getRecetasUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
