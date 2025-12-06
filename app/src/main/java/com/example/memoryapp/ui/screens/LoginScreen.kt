package com.example.memoryapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.memoryapp.data.AppDatabase
import com.example.memoryapp.data.Player
import com.example.memoryapp.data.Repository
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(navController: NavController, db: AppDatabase) {
    val repo = remember { Repository(db) }
    val scope = rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var selectedAvatar by remember { mutableStateOf<String?>(null) }

    val avatars = listOf(
        "android.resource://com.example.memoryapp/drawable/avatar1",
        "android.resource://com.example.memoryapp/drawable/avatar2",
        "android.resource://com.example.memoryapp/drawable/avatar3",
        "android.resource://com.example.memoryapp/drawable/avatar4"
    )

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Login - Elige nombre y avatar", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre o Apodo") })
        Spacer(Modifier.height(12.dp))
        Text("Selecciona un avatar:")
        LazyRow {
            items(avatars.size) { idx ->
                val resName = "avatar${idx + 1}"
                val resId = navController.context.resources.getIdentifier(resName, "drawable", navController.context.packageName)
                Box(Modifier.padding(8.dp)) {
                    if (resId != 0) {
                        Image(
                            painter = painterResource(id = resId),
                            contentDescription = null,
                            modifier = Modifier.size(72.dp).clickable { selectedAvatar = avatars[idx] }
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        Button(onClick = {
            if (name.isNotBlank()) {
                scope.launch {
                    // 1) intentar recuperar por nombre
                    val existing = repo.getPlayerByName(name)
                    val playerId: Int = if (existing != null) {
                        // actualizar avatar si es nuevo
                        if (selectedAvatar != null && existing.avatarUri != selectedAvatar) {
                            repo.updatePlayer(existing.copy(avatarUri = selectedAvatar))
                        }
                        existing.id
                    } else {
                        // insertar nuevo jugador
                        val rowId = repo.insertPlayer(Player(name = name, avatarUri = selectedAvatar))
                        // insert devuelve Long (rowId). Convertimos a Int (si es -1, asumimos error; aquí devolvemos 1 como fallback)
                        if (rowId > 0) rowId.toInt() else 1
                    }

                    // navegar a tutorial pasando playerId
                    navController.navigate("tutorial/$playerId") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            }
        }) {
            Text("Guardar y continuar")
        }

        Spacer(Modifier.height(12.dp))
        Button(onClick = { navController.navigate("main_menu") }) {
            Text("Volver al menú")
        }
    }
}


