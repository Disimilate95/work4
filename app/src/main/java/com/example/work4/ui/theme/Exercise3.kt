package com.example.work4.ui.theme


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// Exercise 3: две одинаковые строки расписания с крупным временем и длинным названием;
// в первой verticalAlignment = Top, во второй CenterVertically
@Composable
fun Exercise3Screen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(24.dp)
    ) {
        Text("Top", style = MaterialTheme.typography.titleLarge)
        Exercise3Row(Alignment.Top)

        Spacer(Modifier.height(24.dp))

        Text("CenterVertically", style = MaterialTheme.typography.titleLarge)
        Exercise3Row(Alignment.CenterVertically)
    }
}

@Composable
private fun Exercise3Row(alignment: Alignment.Vertical) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        verticalAlignment = alignment
    ) {
        Text(
            text = "14:00",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.width(100.dp)
        )
        Text(
            text = "Soft Skills and Professional Communication Workshop",
            modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
        )
        Text("Hall 1")
    }
}