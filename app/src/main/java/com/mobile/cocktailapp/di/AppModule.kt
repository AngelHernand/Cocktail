package com.mobile.cocktailapp.di

import androidx.room.Room
import com.mobile.cocktailapp.data.local.CocktailDatabase
import com.mobile.cocktailapp.data.repository.CocktailRepository
import com.mobile.cocktailapp.ui.screen.MainViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            CocktailDatabase::class.java,
            "cocktail_db"
        ).fallbackToDestructiveMigration(false)
            .build()
    }

    single { get<CocktailDatabase>().dao() }

    single {
        HttpClient(Android) {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
            engine {
                connectTimeout = 10_000
                socketTimeout = 10_000
            }
        }
    }

    single {
        CocktailRepository(client = get(), dao = get())
    }

    viewModel { MainViewModel(repository = get()) }

}
