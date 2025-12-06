package com.example.memoryapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController


@Composable
fun MainMenuScreen(navController: NavController) {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Juego de Memoria", Modifier.padding(bottom = 24.dp))
        Button(onClick = { navController.navigate("login") }, Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Text("Ir al Juego de Memoria")
        }
        Button(onClick = { navController.navigate("geolocation") }, Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Text("Ir a Geolocalización")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = { navController.navigate("scoreboard") }, Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Text("Tabla de Puntuaciones")
        }
    }
}
