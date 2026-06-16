package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }

        Column(
            // fillMaxSize() membuat kolom selebar dan setinggi layar HP
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            // Arrangement.Center menengahkan semua elemen secara vertikal
            verticalArrangement = Arrangement.Center
        ) {
            Text("Halo, Cikal Galih Nur Arifin!")
            Text("NIM: 123140109")

            Button(
                onClick = { showContent = !showContent },
                // Memberikan jarak atas sebesar 16dp
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text("Click me!")
            }

            AnimatedVisibility(showContent) {
                Text(
                    text = "Platform: ${getPlatform().name}",
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}