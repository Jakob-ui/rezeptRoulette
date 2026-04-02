package com.example.mylistapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.coroutines.delay
import kotlinx.serialization.Serializable
import com.example.mylistapp.ui.screens.WelcomeScreen
import com.example.mylistapp.ui.screens.MainScreen


@Serializable object WelcomeRoute
@Serializable data class MainRoute(val name: String)

@Composable
fun App() {
    // 2. NavController erstellen
    val navController = rememberNavController()

    MaterialTheme {
        // 3. NavHost definieren
        NavHost(
            navController = navController,
            startDestination = WelcomeRoute
        ) {
            composable<WelcomeRoute> {WelcomeScreen(onFinished = { name ->
                navController.navigate(MainRoute(name = name)) {
                    popUpTo(WelcomeRoute) { inclusive = true }
                }
            })}
            composable<MainRoute> { backStackEntry ->
                val route: MainRoute = backStackEntry.toRoute()
                MainScreen(userName = route.name)
            }
        }
    }
}