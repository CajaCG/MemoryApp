package com.example.memoryapp.ui.screens

import android.os.CountDownTimer
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.memoryapp.data.AppDatabase
import com.example.memoryapp.data.Score
import com.example.memoryapp.data.Repository
import kotlinx.coroutines.launch
import androidx.compose.ui.res.painterResource
import kotlin.random.Random

data class MemoryCard(
    val id: Int,
    val imageResName: String,
    val isFaceUp: Boolean = false,
    val isMatched: Boolean = false
)

@Composable
fun GameScreen(navController: NavController, db: AppDatabase, playerId: Int) {
    val repo = remember { Repository(db) }
    val scope = rememberCoroutineScope()

    // tablero 6 pares (ajusta a tus drawables)
    val imageNames = listOf("card_1","card_2","card_3","card_4","card_5","card_6")
    val initialCards = remember {
        val pairList = mutableListOf<MemoryCard>()
        var id = 0
        for (name in imageNames) {
            pairList.add(MemoryCard(id++, name))
            pairList.add(MemoryCard(id++, name))
        }
        pairList.shuffle(Random(System.currentTimeMillis()))
        pairList
    }
    var cards by remember { mutableStateOf(initialCards.toMutableList()) }
    var firstIndex by remember { mutableStateOf<Int?>(null) }
    var secondIndex by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableStateOf(0) }
    var timeLeft by remember { mutableStateOf(90_000L) }
    var running by remember { mutableStateOf(true) }
    var finished by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        val timer = object : CountDownTimer(timeLeft, 1000) {
            override fun onTick(millisUntilFinished: Long) { timeLeft = millisUntilFinished }
            override fun onFinish() { timeLeft = 0L; running = false; finished = true }
        }
        timer.start()
        onDispose { timer.cancel() }
    }

    Column(Modifier.fillMaxSize().padding(8.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Tiempo: ${timeLeft / 1000}s")
            Text("Puntos: $score")
        }
        Spacer(Modifier.height(8.dp))

        // grid 3x4 (ajusta tamaño)
        val cols = 3
        for (row in 0 until 4) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                for (col in 0 until cols) {
                    val idx = row * cols + col
                    if (idx < cards.size) {
                        val card = cards[idx]
                        Card(
                            modifier = Modifier.size(100.dp).padding(4.dp).clickable(enabled = !card.isFaceUp && !card.isMatched && running) {
                                if (firstIndex == null) {
                                    cards = cards.toMutableList().also { it[idx] = it[idx].copy(isFaceUp = true) }
                                    firstIndex = idx
                                } else if (firstIndex != null && secondIndex == null && firstIndex != idx) {
                                    cards = cards.toMutableList().also { it[idx] = it[idx].copy(isFaceUp = true) }
                                    secondIndex = idx
                                    scope.launch {
                                        kotlinx.coroutines.delay(600)
                                        val first = cards[firstIndex!!]
                                        val second = cards[secondIndex!!]
                                        if (first.imageResName == second.imageResName) {
                                            score += 10
                                            cards = cards.toMutableList().also {
                                                it[firstIndex!!] = it[firstIndex!!].copy(isMatched = true)
                                                it[secondIndex!!] = it[secondIndex!!].copy(isMatched = true)
                                            }
                                        } else {
                                            cards = cards.toMutableList().also {
                                                it[firstIndex!!] = it[firstIndex!!].copy(isFaceUp = false)
                                                it[secondIndex!!] = it[secondIndex!!].copy(isFaceUp = false)
                                            }
                                        }
                                        firstIndex = null
                                        secondIndex = null
                                    }
                                }
                            },
                            shape = RoundedCornerShape(8.dp),
                        ) {
                            Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                                if (card.isFaceUp || card.isMatched) {
                                    val resId = navController.context.resources.getIdentifier(card.imageResName, "drawable", navController.context.packageName)
                                    if (resId != 0) Image(painter = painterResource(id = resId), contentDescription = null, modifier = Modifier.fillMaxSize())
                                    else Text("Img")
                                } else {
                                    val backId = navController.context.resources.getIdentifier("card_back", "drawable", navController.context.packageName)
                                    if (backId != 0) Image(painter = painterResource(id = backId), contentDescription = null, modifier = Modifier.fillMaxSize())
                                    else Text("B")
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = {
                cards = initialCards.shuffled().map { it.copy(isFaceUp = false, isMatched = false) }.toMutableList()
                score = 0
                timeLeft = 90_000L
                finished = false
            }) { Text("Reiniciar") }
            Button(onClick = { running = false; finished = true }) { Text("Terminar") }
            Button(onClick = { navController.navigate("main_menu") }) { Text("Salir") }
        }

        if (finished) {
            Spacer(Modifier.height(12.dp))
            Text("Juego terminado! Puntuación final: $score")
            Button(onClick = {
                scope.launch {
                    // Guardar puntuación usando el playerId que recibimos
                    repo.insertScore(Score(playerId = playerId, points = score))
                    // navegar a la tabla de puntuaciones
                    navController.navigate("scoreboard") {
                        popUpTo("main_menu") { inclusive = false }
                    }
                }
            }) {
                Text("Guardar y ver tabla")
            }
        }
    }
}

