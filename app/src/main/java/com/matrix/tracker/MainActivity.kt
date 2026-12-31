package com.matrix.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

data class TrackItem(
    val id: String,
    val title: String,
    val goalMinutes: Int?,
    val minutes: Int = 0,
    val done: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val bg = Color(0xFF070B08)
            val card = Color(0xFF0E1611)
            val neon = Color(0xFF2EE59D)
            val text = Color(0xFFD8E6DC)

            var items by remember {
                mutableStateOf(
                    listOf(
                        TrackItem("eng", "Английский", 60),
                        TrackItem("book", "Аудиокнига", 60),
                        TrackItem("typing", "Monkeytype", 20),
                        TrackItem("fin", "Finance1", 60),
                        TrackItem("contest", "Работа по конкурсам", null)
                    )
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(bg)
                    .padding(16.dp)
            ) {
                Text(
                    text = "MATRIX OS // 365 (2027)",
                    color = neon,
                    fontFamily = FontFamily.Monospace,
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(Modifier.height(12.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(items, key = { it.id }) { item ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = card),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(item.title, color = text, fontFamily = FontFamily.Monospace)
                                    val goalText = item.goalMinutes?.let { "Цель: ${it}м" } ?: "Без цели"
                                    Text(
                                        text = "${item.minutes}м • $goalText",
                                        color = neon.copy(alpha = 0.8f),
                                        fontFamily = FontFamily.Monospace,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Button(
                                        onClick = {
                                            items = items.map {
                                                if (it.id == item.id) it.copy(minutes = it.minutes + 15) else it
                                            }
                                        }
                                    ) { Text("+15м") }
                                    Checkbox(
                                        checked = item.done,
                                        onCheckedChange = { checked ->
                                            items = items.map {
                                                if (it.id == item.id) it.copy(done = checked) else it
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
