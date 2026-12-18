package com.example.work4.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// Exercise 4: у названия курса weight(1f), оно растягивается между временем и аудиторией;
// длинное название переносится или обрезается, аудитория остаётся на экране
@Composable
fun Exercise4Screen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(24.dp)
    ) {
        Text("Today", style = MaterialTheme.typography.titleLarge)

        Exercise4Row("09:00", "CS101 Intro", "Lab 3")
        Exercise4Row("11:00", "MATH210", "A-204")
        Exercise4Row("14:00", "Soft Skills and Professional Communication Workshop", "Hall 1")
    }
}

@Composable
private fun Exercise4Row(time: String, title: String, room: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = time, modifier = Modifier.width(64.dp))
        Text(
            text = title,
            modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(text = room)
    }
}