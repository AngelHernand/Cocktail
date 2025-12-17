package com.mobile.cocktailapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mobile.cocktailapp.ui.screen.DetailScreen
import com.mobile.cocktailapp.ui.screen.MainScreen
import com.mobile.cocktailapp.ui.theme.CocktailAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CocktailAppTheme {
                CocktailNavHost()
            }
        }
    }
}

@Composable
fun CocktailNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            MainScreen(
                onCocktailClick = { cocktailId ->
                    navController.navigate("detail/$cocktailId")
                }
            )
        }
        composable(
            route = "detail/{drinkId}",
            arguments = listOf(navArgument("drinkId") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("drinkId") ?: ""
            DetailScreen(
                drinkId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}