package com.example.shalenamma.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shalenamma.R
import com.example.shalenamma.tr

@Composable
fun DailyMealScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = tr("Today's Mid-day Meal", "ಇಂದಿನ ಬಿಸಿಯೂಟ"),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Card(
            modifier = Modifier.fillMaxWidth().height(250.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Image(
                painter = painterResource(id = R.drawable.daily_meal),
                contentDescription = tr("Today's meal", "ಇಂದಿನ ಊಟ"),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = tr(
                "Menu: Rice, Sambar, Bean Curry, Greens, and Curd",
                "ಮೆನು: ಅನ್ನ, ಸಾಂಬಾರ್, ಕಾಳು ಪಲ್ಯ, ಸೊಪ್ಪು, ಮತ್ತು ಮೊಸರು"
            ),
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        // Mock status
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF4CAF50))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = tr("Update already submitted for today", "ಇಂದಿನ ಅಪ್ಡೇಟ್ ಅನ್ನು ಈಗಾಗಲೇ ಸಲ್ಲಿಸಲಾಗಿದೆ"),
                color = Color(0xFF4CAF50),
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(
            onClick = { /* Do nothing, already updated */ },
            enabled = false, // Enforce one update per day rule mock
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text(tr("Update Today's Meal", "ಇಂದಿನ ಊಟ ಅಪ್ಡೇಟ್ ಮಾಡಿ"))
        }
    }
}
