package com.innovatech.recetas.features.recipe.di

import com.innovatech.recetas.core.di.AppContainer
import com.innovatech.recetas.features.recipe.domain.usecases.GetRecetasUseCase
import com.innovatech.recetas.features.recipe.presentation.viewmodels.RecetasViewModelFactory

class RecetasModule(
    private val appContainer: AppContainer
) {
    private fun provideGetRecetasUseCase(): GetRecetasUseCase {
        return GetRecetasUseCase(appContainer.recetasRepository)
    }

    fun provideRecetasViewModelFactory(): RecetasViewModelFactory {
        return RecetasViewModelFactory(
            getRecetasUseCase = provideGetRecetasUseCase()
        )
    }
}
