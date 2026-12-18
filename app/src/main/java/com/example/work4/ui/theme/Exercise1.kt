package com.example.work4.ui.theme

    import androidx.compose.foundation.layout.*
    import androidx.compose.material3.*
    import androidx.compose.runtime.*
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.text.style.TextOverflow
    import androidx.compose.ui.unit.dp

    // Exercise 1: заголовок выровнен по центру через horizontalAlignment, расписание остаётся слева
    @Composable
    fun Exercise1Screen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Campus Card", style = MaterialTheme.typography.headlineMedium)
                Text("Ada Lovelace")
                Text("Student ID: 2026001")
            }

            Spacer(Modifier.height(16.dp))
            Text("Today", style = MaterialTheme.typography.titleLarge)

            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("09:00"); Text("CS101 Intro"); Text("Lab 3")
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("11:00"); Text("MATH210"); Text("A-204")
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("14:00"); Text("Soft Skills"); Text("Hall 1")
            }
        }
    }
