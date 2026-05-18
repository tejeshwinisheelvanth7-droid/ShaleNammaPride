package com.example.shalenamma.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shalenamma.tr

@Composable
fun FeedbackScreen(modifier: Modifier = Modifier) {
    var feedbackText by remember { mutableStateOf("") }
    var isAnonymous by remember { mutableStateOf(false) }
    var submitted by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = tr("Suggestions & Feedback", "ಸಲಹೆಗಳು ಮತ್ತು ಪ್ರತಿಕ್ರಿಯೆ"),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (submitted) {
            Text(
                text = tr("Thank you! Your feedback has been submitted.", "ಧನ್ಯವಾದಗಳು! ನಿಮ್ಮ ಪ್ರತಿಕ್ರಿಯೆಯನ್ನು ಸಲ್ಲಿಸಲಾಗಿದೆ."),
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 32.dp)
            )
            Button(onClick = { submitted = false; feedbackText = "" }) {
                Text(tr("Submit Another", "ಮತ್ತೊಂದು ಸಲ್ಲಿಸಿ"))
            }
        } else {
            OutlinedTextField(
                value = feedbackText,
                onValueChange = { feedbackText = it },
                label = { Text(tr("Write your suggestion here...", "ನಿಮ್ಮ ಸಲಹೆಯನ್ನು ಇಲ್ಲಿ ಬರೆಯಿರಿ...")) },
                modifier = Modifier.fillMaxWidth().height(150.dp),
                maxLines = 5
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(tr("Submit Anonymously", "ಅನಾಮಧೇಯವಾಗಿ ಸಲ್ಲಿಸಿ"), modifier = Modifier.weight(1f))
                Switch(checked = isAnonymous, onCheckedChange = { isAnonymous = it })
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { if (feedbackText.isNotBlank()) submitted = true },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                enabled = feedbackText.isNotBlank()
            ) {
                Text(tr("Submit Feedback", "ಪ್ರತಿಕ್ರಿಯೆ ಸಲ್ಲಿಸಿ"))
            }
        }
    }
}
