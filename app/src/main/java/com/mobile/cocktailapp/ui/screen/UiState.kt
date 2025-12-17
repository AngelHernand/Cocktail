package com.mobile.cocktailapp.ui.screen

import com.mobile.cocktailapp.data.local.CocktailEntity

sealed interface UiState {
    data object Idle : UiState
    data object Loading : UiState
    data class Success(val drinks: List<CocktailEntity>) : UiState
    data class Error(val message: String) : UiState
}