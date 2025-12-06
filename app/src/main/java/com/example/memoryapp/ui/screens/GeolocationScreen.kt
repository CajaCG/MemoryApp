package com.example.memoryapp.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.location.Location
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

@SuppressLint("MissingPermission")
@Composable
fun GeolocationScreen(navController: NavController) {
    val context = LocalContext.current
    var lat by remember { mutableStateOf<Double?>(null) }
    var lon by remember { mutableStateOf<Double?>(null) }

    val fusedClient = LocationServices.getFusedLocationProviderClient(context)

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted ->
            if (granted) {
                // obtener última ubicación
                kotlinx.coroutines.GlobalScope.launch {
                    try {
                        val loc: Location? = fusedClient.lastLocation.await()
                        lat = loc?.latitude
                        lon = loc?.longitude
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            } else {
                Toast.makeText(context, "Permiso de ubicación denegado", Toast.LENGTH_SHORT).show()
            }
        }
    )

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "App de Geolocalización",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))
        Button(onClick = { permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION) }) {
            Text("Pedir ubicación")
        }
        Spacer(Modifier.height(16.dp))
        Text("Latitud: ${lat ?: "---"}")
        Text("Longitud: ${lon ?: "---"}")
        Spacer(Modifier.height(16.dp))
        Button(onClick = { navController.navigate("main_menu") }) { Text("Volver al menú") }
    }
}
