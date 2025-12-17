package com.mobile.cocktailapp.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class DrinkResponse(
    val drinks: List<DrinkDto>?
)

@Serializable
data class DrinkDto(
    val idDrink: String,
    val strDrink: String,
    val strDrinkThumb: String,
    val strInstructions: String? = null,
    val strCategory: String? = null,
    val strAlcoholic: String? = null,
    val strGlass: String? = null
)