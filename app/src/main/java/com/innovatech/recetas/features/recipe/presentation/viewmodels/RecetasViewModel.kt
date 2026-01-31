package com.innovatech.recetas.features.recipe.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.innovatech.recetas.features.recipe.domain.usecases.GetRecetasUseCase
import com.innovatech.recetas.features.recipe.presentation.screens.RecetasUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RecetasViewModel(
    private val getRecetasUseCase: GetRecetasUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(RecetasUiState())
    val uiState = _uiState.asStateFlow()

    init {
        searchRecipes("Chicken")
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun searchRecipes(query: String) {
        _uiState.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            val result = getRecetasUseCase.search(query)
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { list ->
                        currentState.copy(isLoading = false, recipes = list)
                    },
                    onFailure = { error ->
                        currentState.copy(isLoading = false, error = error.message)
                    }
                )
            }
        }
    }
}
