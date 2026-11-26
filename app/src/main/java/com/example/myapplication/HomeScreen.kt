package com.kids.kidap

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.kids.kidap.ui.theme.TitleBlue
import com.kids.kidap.ui.theme.TitleOrange

@Composable
fun HomeScreen(
    onCategoryClick: (Category) -> Unit
) {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFFFEF9F0))) {
        ParticleBackground()
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            HomeHeader()
            
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                GameData.categories.forEach { category ->
                    LargeCategoryCard(category) { onCategoryClick(category) }
                }
            }
            
            FeatureRow()
            
            BannerAdView()

            GardenFooter()
        }
    }
}

@Composable
fun HomeHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Replaced Menu Icon with Spacer to maintain centered title
            Spacer(modifier = Modifier.size(48.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(16.dp).offset(y = (-10).dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(color = TitleBlue)) { append("Kids ") }
                        withStyle(style = SpanStyle(color = TitleOrange)) { append("Master") }
                    },
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                Icon(Icons.Default.MusicNote, contentDescription = null, tint = Color(0xFF64B5F6), modifier = Modifier.size(20.dp).offset(y = 5.dp))
            }

            IconButton(onClick = { /* Music */ }) {
                Surface(shape = CircleShape, color = Color.White, shadowElevation = 2.dp) {
                    Icon(Icons.Default.MusicNote, contentDescription = "Music", tint = Color.Red, modifier = Modifier.padding(8.dp))
                }
            }
        }
        
        Text(
            text = "★ Fun Games, Bright Future ★",
            color = TitleOrange,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun LargeCategoryCard(category: Category, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(category.gradientColors[0], category.gradientColors[1].copy(alpha = 0.5f), Color.White),
                        start = Alignment.TopStart.let { Offset(0f, 0f) },
                        end = Alignment.BottomEnd.let { Offset(1000f, 1000f) }
                    )
                )
        ) {
            // Background decoration icons
            Icon(
                Icons.Default.MusicNote, 
                contentDescription = null, 
                tint = category.gradientColors[2].copy(alpha = 0.2f),
                modifier = Modifier.align(Alignment.TopCenter).size(60.dp).padding(top = 10.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Large circular image
                Surface(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(25.dp)),
                    color = Color.White,
                    shadowElevation = 2.dp
                ) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data("file:///android_asset/${category.iconRes}")
                            .build(),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize().padding(12.dp),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = category.title,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TitleBlue
                    )
                    Text(
                        text = category.description,
                        fontSize = 12.sp,
                        color = Color.Gray,
                        lineHeight = 16.sp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    
                    Button(
                        onClick = onClick,
                        colors = ButtonDefaults.buttonColors(containerColor = category.gradientColors[2]),
                        shape = RoundedCornerShape(20.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Play Now", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(shape = CircleShape, color = Color.White.copy(alpha = 0.3f)) {
                                Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                }
            }
            
            if (category.badge != null) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 16.dp, end = 16.dp),
                    color = Color(0xFFF39C12),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = category.badge,
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}
