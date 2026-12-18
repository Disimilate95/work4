package com.example.work4.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// Exercise 5: вложенная вёрстка вынесена в отдельные composable-функции,
// экран только вызывает их
@Composable
fun Exercise5Screen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(24.dp)
    ) {
        ProfileHeader(name = "Ada Lovelace", status = "In class · Building B")

        Spacer(Modifier.height(16.dp))
        Text("Today", style = MaterialTheme.typography.titleLarge)

        ScheduleRow(time = "09:00", title = "CS101 Intro", room = "Lab 3")
        ScheduleRow(time = "11:00", title = "MATH210", room = "A-204")
        ScheduleRow(time = "14:00", title = "Soft Skills", room = "Hall 1")
    }
}

@Composable
fun ProfileHeader(name: String, status: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(MaterialTheme.colorScheme.primaryContainer)
        )
        Column {
            Text(name, style = MaterialTheme.typography.titleMedium)
            Text(status)
        }
    }
}

@Composable
fun ScheduleRow(time: String, title: String, room: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = time, modifier = Modifier.width(64.dp))
        Text(text = title, modifier = Modifier.weight(1f))
        Text(text = room)
    }
}