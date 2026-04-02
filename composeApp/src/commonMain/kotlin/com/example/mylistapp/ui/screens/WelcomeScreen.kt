package com.example.mylistapp.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun WelcomeScreen(onFinished: (String) -> Unit) {
    var showWelcome by remember { mutableStateOf(true) }
    var nameInput by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        delay(3000)
        showWelcome = false
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        AnimatedContent(
            targetState = showWelcome,
            transitionSpec = {
                fadeIn(animationSpec = tween(1000)) togetherWith
                        fadeOut(animationSpec = tween(1000))
            },
            label = "SetupTransition"
        ) { isWelcomeActive ->
            if (isWelcomeActive) {
                Text(
                    text = "Welcome",
                    style = MaterialTheme.typography.displayMedium
                )
            } else {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        label = { Text("Enter your name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { if (nameInput.isNotBlank()) onFinished(nameInput) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Start App")
                    }

                }

            }
        }
    }
}