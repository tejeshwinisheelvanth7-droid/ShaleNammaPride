package com.example.shalenamma.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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

data class Facility(
    val name: String,
    val color: Color,
    val imageRes: Int? = null
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FacilityTourScreen(modifier: Modifier = Modifier) {
    val facilities = listOf(
        Facility(tr("Smart Classroom", "ಸ್ಮಾರ್ಟ್ ತರಗತಿ"), Color(0xFFE3F2FD), R.drawable.smart_classroom),
        Facility(tr("Science Lab", "ವಿಜ್ಞಾನ ಪ್ರಯೋಗಾಲಯ"), Color(0xFFF3E5F5), R.drawable.science_lab),
        Facility(tr("Clean Toilets", "ಸ್ವಚ್ಛ ಶೌಚಾಲಯಗಳು"), Color(0xFFE8F5E9), R.drawable.clean_toilets),
        Facility(tr("Library", "ಗ್ರಂಥಾಲಯ"), Color(0xFFFFF3E0), R.drawable.library),
    )
    val pagerState = rememberPagerState { facilities.size }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = tr("School Facilities Tour", "ಶಾಲಾ ಸೌಲಭ್ಯಗಳ ಪ್ರವಾಸ"),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth().weight(1f)
        ) { page ->
            val facility = facilities[page]
            Card(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = facility.color)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (facility.imageRes != null) {
                        Image(
                            painter = painterResource(id = facility.imageRes),
                            contentDescription = facility.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        // Gradient overlay for text readability
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)),
                                        startY = 300f
                                    )
                                )
                        )
                    }
                    
                    Text(
                        text = facility.name,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (facility.imageRes != null) Color.White else Color.Black,
                        modifier = Modifier
                            .align(if (facility.imageRes != null) Alignment.BottomStart else Alignment.Center)
                            .padding(24.dp)
                    )
                }
            }
        }
        
        // Pager Indicators
        Row(
            Modifier.wrapContentHeight().fillMaxWidth().padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pagerState.pageCount) { iteration ->
                val color = if (pagerState.currentPage == iteration) MaterialTheme.colorScheme.primary else Color.LightGray
                Box(
                    modifier = Modifier.padding(4.dp).size(12.dp).background(color, CircleShape)
                )
            }
        }
    }
}
