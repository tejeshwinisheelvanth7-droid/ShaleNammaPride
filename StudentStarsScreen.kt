package com.example.shalenamma.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shalenamma.tr

@Composable
fun StudentStarsScreen(modifier: Modifier = Modifier) {
    val stars = listOf(
        Pair(tr("Ramesh (7th Grade)", "ರಮೇಶ್ (7ನೇ ತರಗತಿ)"), tr("Student of the Week - 100% Attendance", "ವಾರದ ವಿದ್ಯಾರ್ಥಿ - 100% ಹಾಜರಾತಿ")),
        Pair(tr("Priya (8th Grade)", "ಪ್ರಿಯಾ (8ನೇ ತರಗತಿ)"), tr("Won 1st Prize in District Running Race", "ಜಿಲ್ಲಾ ಓಟದ ಸ್ಪರ್ಧೆಯಲ್ಲಿ 1ನೇ ಬಹುಮಾನ")),
        Pair(tr("Kiran (5th Grade)", "ಕಿರಣ್ (5ನೇ ತರಗತಿ)"), tr("Best Science Project", "ಅತ್ಯುತ್ತಮ ವಿಜ್ಞಾನ ಯೋಜನೆ")),
    )

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = tr("Student Stars", "ನಮ್ಮ ತಾರೆಗಳು"),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(stars.size) { index ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(40.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(stars[index].first, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(stars[index].second, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}
