package com.kids.kidap

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.kids.kidap.ui.theme.TitleBlue
import kotlin.random.Random

@Composable
fun ParticleBackground(modifier: Modifier = Modifier) {
    val configuration = LocalConfiguration.current
    val particles = remember {
        List(30) {
            Particle(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                size = Random.nextFloat() * 10f + 5f,
                speed = Random.nextFloat() * 0.002f + 0.001f,
                opacity = Random.nextFloat() * 0.4f + 0.1f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition()
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(15000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        particles.forEach { particle ->
            val currentY = (particle.y - progress * 1.5f) % 1.0f
            val yPos = if (currentY < 0) currentY + 1.0f else currentY
            
            drawCircle(
                color = Color.White.copy(alpha = particle.opacity),
                radius = particle.size,
                center = Offset(
                    x = particle.x * size.width,
                    y = yPos * size.height
                )
            )
        }
    }
}

data class Particle(
    val x: Float,
    val y: Float,
    val size: Float,
    val speed: Float,
    val opacity: Float
)

@Composable
fun FeatureRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 24.dp)
            .background(Color.White, RoundedCornerShape(30.dp))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        FeatureItem(Icons.Default.Star, "Fun & Easy", "Kids Friendly", Color(0xFF9B59B6))
        FeatureItem(Icons.Default.Security, "Safe & Secure", "Ad Free", Color(0xFF2ECC71))
        FeatureItem(Icons.Default.Star, "Learn & Play", "Grow Every Day", Color(0xFFF1C40F))
        FeatureItem(Icons.Default.Favorite, "Loved by Kids", "Ages 3-10", Color(0xFFE91E63))
    }
}

@Composable
fun FeatureItem(icon: ImageVector, title: String, subtitle: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(title, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TitleBlue)
        Text(subtitle, fontSize = 8.sp, color = Color.Gray)
    }
}

@Composable
fun GardenFooter() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        // Rainbow
        Canvas(modifier = Modifier.size(200.dp, 100.dp)) {
            val strokeWidth = 8f
            drawArc(
                brush = Brush.verticalGradient(listOf(Color(0xFFFF0000), Color(0xFFFFA500), Color(0xFFFFFF00), Color(0xFF008000), Color(0xFF0000FF), Color(0xFF4B0082))),
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                style = Stroke(width = strokeWidth)
            )
        }
    }
}
