package com.mobile.cocktailapp.data.repository

import com.mobile.cocktailapp.data.local.CocktailDao
import com.mobile.cocktailapp.data.local.CocktailEntity
import com.mobile.cocktailapp.data.model.SearchType
import com.mobile.cocktailapp.data.remote.DrinkDto
import com.mobile.cocktailapp.data.remote.DrinkResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class CocktailRepository(
    private val client: HttpClient,
    private val dao: CocktailDao
) {
    private val baseUrl = "https://www.thecocktaildb.com/api/json/v1/1"

    suspend fun searchCocktails(query: String, type: SearchType): Result<List<CocktailEntity>> {
        return try {
            val endpoint = if (type == SearchType.RANDOM) "random.php"
            else if (type.isFilter) "filter.php"
            else "search.php"
            val response: DrinkResponse = client.get("$baseUrl/$endpoint") {
                if (type != SearchType.RANDOM) {
                    parameter(type.queryParam, query)
                }
            }.body()

            val dtoResponse = response.drinks ?: emptyList()
            val entities = dtoResponse.map { dto -> dto.toEntity() }
            dao.insertAll(entities)
            Result.success(entities)
        } catch (e: Exception) {
            e.printStackTrace()
            if (type == SearchType.NAME || query.isEmpty()) {
                val localData = dao.searchCocktails(query)
                if (localData.isNotEmpty()) {
                    val offlineData = localData.map { it.copy(isOffline = true) }
                    Result.success(offlineData)
                } else {
                    Result.failure(e)
                }
            } else {
                Result.failure(e)
            }
        }
    }

    suspend fun getCocktailById(id: String): CocktailEntity? {
        return dao.getCocktailById(id)?.copy(isOffline = true)
    }

    private fun DrinkDto.toEntity(): CocktailEntity {
        return CocktailEntity(
            id = idDrink,
            name = strDrink,
            thumbnail = strDrinkThumb,
            instructions = strInstructions ?: "Detalles no disponibles en vista rápida.",
            category = strCategory ?: "General",
            glass = strGlass ?: "Vaso estándar",
            isOffline = false
        )
    }
}