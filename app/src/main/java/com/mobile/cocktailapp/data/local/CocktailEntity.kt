package com.mobile.cocktailapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cocktails")
data class CocktailEntity(
    @PrimaryKey val id: String,
    val name: String,
    val thumbnail: String,
    val instructions: String,
    val category: String,
    val glass: String,
    val isOffline: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)