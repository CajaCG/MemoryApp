package com.example.memoryapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TutorialScreen(navController: NavController, playerId: Int) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(text = "Tutorial - Cómo jugar", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(12.dp))
        Text("1. Al iniciar el juego verás un conjunto de cartas boca abajo.")
        Spacer(modifier = Modifier.height(4.dp))
        Text("2. Pulsa en dos cartas para voltearlas. Si coinciden, ganas puntos.")
        Spacer(modifier = Modifier.height(4.dp))
        Text("3. Tienes 1 minuto 30 segundos (90s) para conseguir la mayor puntuación posible.")
        Spacer(modifier = Modifier.height(4.dp))
        Text("4. Al terminar el tiempo se mostrará tu puntuación y se guardará en la tabla de puntuaciones.")
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { navController.navigate("game/$playerId") }) {
            Text("Comenzar Juego")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { navController.navigate("main_menu") }) {
            Text("Volver al menú")
        }
    }
}


