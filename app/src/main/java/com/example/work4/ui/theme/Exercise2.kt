package com.example.work4.ui.theme


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// Exercise 2: нижняя панель с двумя вариантами расположения кнопок:
// SpaceBetween (по краям) и Center с промежутком 16dp (по центру).
// Вариант переключается нажатием на текстовую кнопку
@Composable
fun Exercise2Screen() {
    var useSpaceBetween by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(24.dp)
    ) {
        Text("Campus Card", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = if (useSpaceBetween) {
                Arrangement.SpaceBetween
            } else {
                Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
            }
        ) {
            Button(onClick = { }) { Text("Map") }
            Button(onClick = { }) { Text("Show QR") }
        }

        TextButton(onClick = { useSpaceBetween = !useSpaceBetween }) {
            Text(if (useSpaceBetween) "SpaceBetween" else "Center")
        }
    }
}