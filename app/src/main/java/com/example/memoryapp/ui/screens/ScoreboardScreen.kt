package com.example.memoryapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.memoryapp.data.AppDatabase
import kotlinx.coroutines.launch

@Composable
fun ScoreboardScreen(navController: NavController, db: AppDatabase) {
    val repo = remember { com.example.memoryapp.data.Repository(db) }
    val scope = rememberCoroutineScope()
    var scores by remember { mutableStateOf<List<com.example.memoryapp.data.ScoreWithPlayer>>(emptyList()) }

    LaunchedEffect(Unit) {
        scope.launch {
            scores = repo.getAllScoresDesc()
        }
    }

    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text(
            text = "Tabla de Puntuaciones",
            style = androidx.compose.material3.MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(8.dp))
        LazyColumn {
            items(scores.size) { idx ->
                val sp = scores[idx]
                Row(Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Row {
                        val avatarUri = sp.avatarUri
                        val imageRes = if (avatarUri != null) {
                            // parse resource name - assumes it was saved as android.resource .../drawable/avatarX
                            val name = avatarUri.substringAfterLast("/")
                            navController.context.resources.getIdentifier(name, "drawable", navController.context.packageName)
                        } else 0
                        if (imageRes != 0) {
                            Image(painterResource(id = imageRes), contentDescription = null, modifier = Modifier.size(48.dp).padding(end=8.dp))
                        }
                        Column {
                            Text(sp.playerName ?: "Jugador")
                            Text("Puntos: ${sp.score.points}")
                        }
                    }
                    Text( java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(java.util.Date(sp.score.timestamp)) )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { navController.navigate("main_menu") }) { Text("Volver al menú") }
    }
}
