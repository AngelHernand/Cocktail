package com.mobile.cocktailapp.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mobile.cocktailapp.data.local.CocktailEntity
import com.mobile.cocktailapp.data.model.SearchType
import com.mobile.cocktailapp.data.repository.CocktailRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(private val repository: CocktailRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Idle)
    val uiState = _uiState.asStateFlow()
    private val _selectedFilter = MutableStateFlow(SearchType.NAME)
    val selectedFilter = _selectedFilter.asStateFlow()

    fun updateFilter(type: SearchType) {
        _selectedFilter.value = type
        if (type == SearchType.RANDOM) {
            searchCocktails("")
        } else {
            _uiState.value = UiState.Idle
        }
    }

    fun searchCocktails(query: String) {
        val currentFilter = _selectedFilter.value
        if (currentFilter != SearchType.RANDOM && query.trim().isBlank()) {
            _uiState.value = UiState.Error("Por favor escribe algo para buscar.")
            return
        }
        if (currentFilter == SearchType.LETTER && query.trim().length != 1) {
            _uiState.value = UiState.Error("Para buscar por letra, escribe solo un caracter.")
            return
        }

        viewModelScope.launch {
            _uiState.value = UiState.Loading

            val result = repository.searchCocktails(query, currentFilter)

            result.fold(
                onSuccess = { drinks ->
                    if (drinks.isEmpty()) {
                        _uiState.value =
                            UiState.Error("No se encontraron resultados para '$query'.")
                    } else {
                        _uiState.value = UiState.Success(drinks)
                    }
                },
                onFailure = { error ->
                    _uiState.value = UiState.Error(
                        error.message ?: "Ocurrió un error desconocido."
                    )
                }
            )
        }
    }

    private val _selectedDrink = MutableStateFlow<CocktailEntity?>(null)
    val selectedDrink = _selectedDrink.asStateFlow()

    fun loadDrinkDetails(drinkId: String) {
        viewModelScope.launch {
            val drink = repository.getCocktailById(drinkId)
            _selectedDrink.value = drink
        }
    }

    fun clearSelectedDrink() {
        _selectedDrink.value = null
    }

}