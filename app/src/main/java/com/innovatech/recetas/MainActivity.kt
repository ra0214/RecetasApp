package com.innovatech.recetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.innovatech.recetas.core.di.AppContainer
import com.innovatech.recetas.features.recipe.di.RecetasModule
import com.innovatech.recetas.features.recipe.presentation.screens.RecetasScreen
import com.innovatech.recetas.ui.theme.RecetasTheme

class MainActivity : ComponentActivity() {
    private lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContainer = AppContainer()
        val recetasModule = RecetasModule(appContainer)
        
        enableEdgeToEdge()
        setContent {
            RecetasTheme {
                RecetasScreen(recetasModule.provideRecetasViewModelFactory())
            }
        }
    }
}
