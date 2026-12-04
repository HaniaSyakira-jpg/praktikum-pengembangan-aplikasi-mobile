package com.jetbrains.kmpapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

expect fun namaPlatform(): String

@Composable
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Halo, Hania!")
            Spacer(Modifier.height(12.dp))
            Text("NIM:124140114")
            Spacer(Modifier.height(12.dp))
            Text("Platform: ${namaPlatform()}")
        }
    }
}