package com.example.work4.ui.theme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// Exercise 6: внешний Column с SpaceBetween и fillMaxSize:
// шапка уходит наверх, расписание оказывается посередине, панель действий прижата к низу
@Composable
fun Exercise6Screen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Ada Lovelace · In class", style = MaterialTheme.typography.titleMedium)

        Column {
            Text("Today", style = MaterialTheme.typography.titleLarge)
            Text("09:00   CS101 Intro   Lab 3")
            Text("11:00   MATH210   A-204")
            Text("14:00   Soft Skills   Hall 1")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { }) { Text("Map") }
            Button(onClick = { }) { Text("Show QR") }
        }
    }
}