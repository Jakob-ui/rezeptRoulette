package com.example.mylistapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import kotlinx.coroutines.delay
import com.example.mylistapp.ui.screens.WelcomeScreen
import com.example.mylistapp.ui.screens.InputScreen


@Composable
fun App() {
    var currentScreen by remember { mutableStateOf(WelcomeScreen())

    LaunchedEffect(Unit){
        delay(5000)
        currentScreen = InputScreen()

    }
        MaterialTheme {
            when (currentScreen) {
                Screen.Welcome -> WelcomeScreen()
                Screen.Input -> InputScreen()
            }
        }
    })

}