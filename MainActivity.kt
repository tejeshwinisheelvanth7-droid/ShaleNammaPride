package com.example.shalenamma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.shalenamma.ui.screens.*
import com.example.shalenamma.ui.theme.shalenammaTheme

val LocalLanguage = staticCompositionLocalOf { false }

@Composable
fun tr(english: String, kannada: String): String {
    return if (LocalLanguage.current) kannada else english
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            shalenammaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ShaleNammaApp()
                }
            }
        }
    }
}

sealed class BottomNavItem(val titleEn: String, val titleKn: String, val icon: ImageVector) {
    data object Meal : BottomNavItem("Meals", "ಊಟ", Icons.Filled.Restaurant)
    data object Tour : BottomNavItem("Facilities", "ಸೌಲಭ್ಯಗಳು", Icons.Filled.Home)
    data object Stars : BottomNavItem("Stars", "ತಾರೆಗಳು", Icons.Filled.Star)
    data object Feedback : BottomNavItem("Feedback", "ಪ್ರತಿಕ್ರಿಯೆ", Icons.Filled.Email)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShaleNammaApp() {
    var isKannada by rememberSaveable { mutableStateOf(false) }
    val items = remember { listOf(BottomNavItem.Meal, BottomNavItem.Tour, BottomNavItem.Stars, BottomNavItem.Feedback) }
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    val currentScreen = items[selectedIndex]

    CompositionLocalProvider(LocalLanguage provides isKannada) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Card(
                                shape = CircleShape,
                                modifier = Modifier.size(40.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.app_logo),
                                    contentDescription = "App Logo",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.fillMaxSize().padding(4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(tr("Shale-Namma Pride", "ಶಾಲೆ-ನಮ್ಮ ಹೆಮ್ಮೆ"))
                        }
                    },
                    actions = {
                        Text(
                            text = if (isKannada) "ಕನ್ನಡ" else "ENG",
                            modifier = Modifier.padding(end = 8.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Switch(
                            checked = isKannada,
                            onCheckedChange = { isKannada = it }
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            },
            bottomBar = {
                NavigationBar {
                    items.forEachIndexed { index, item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = tr(item.titleEn, item.titleKn)) },
                            label = { Text(tr(item.titleEn, item.titleKn)) },
                            selected = selectedIndex == index,
                            onClick = { selectedIndex = index }
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (currentScreen) {
                    BottomNavItem.Meal -> DailyMealScreen()
                    BottomNavItem.Tour -> FacilityTourScreen()
                    BottomNavItem.Stars -> StudentStarsScreen()
                    BottomNavItem.Feedback -> FeedbackScreen()
                }
            }
        }
    }
}
