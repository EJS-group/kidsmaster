package com.kids.kidap

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.kids.kidap.ui.theme.*

@Composable
fun HowToPlayScreen(onGotIt: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF81C784), Color(0xFF2E7D32))))
    ) {
        ParticleBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {}) {
                    Surface(shape = CircleShape, color = Color(0xFF6C5CE7)) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White, modifier = Modifier.padding(8.dp))
                    }
                }
                
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(color = Color.White)) { append("Kids ") }
                        withStyle(style = SpanStyle(color = Color(0xFFFFB74D))) { append("Master") }
                    },
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                IconButton(onClick = {}) {
                    Surface(shape = CircleShape, color = Color(0xFF4CAF50)) {
                        Icon(Icons.AutoMirrored.Filled.VolumeUp, "Sound", tint = Color.White, modifier = Modifier.padding(8.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(32.dp),
                color = Color(0xFFFFF9F0),
                border = androidx.compose.foundation.BorderStroke(4.dp, Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        color = Color(0xFF6C5CE7),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                        ) {
                            Icon(Icons.Default.Star, null, tint = Color(0xFFFFD700), modifier = Modifier.size(20.dp))
                            Text(
                                " HOW TO PLAY ",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp
                            )
                            Icon(Icons.Default.Star, null, tint = Color(0xFFFFD700), modifier = Modifier.size(20.dp))
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            StepItem(1, Icons.Default.Search, "Look at\nthe animal.", Color(0xFF4CAF50))
                            StepItem(2, Icons.AutoMirrored.Filled.VolumeUp, "Listen to\nits sound.", Color(0xFF2196F3))
                            StepItem(3, Icons.Default.TouchApp, "Choose the\ncorrect animal.", Color(0xFFE91E63))
                            StepItem(4, Icons.Default.Star, "Get a star\nwhen you're\ncorrect!", Color(0xFFFF9800))
                        }

                        Box(modifier = Modifier.weight(0.8f).align(Alignment.CenterVertically)) {
                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data("file:///android_asset/images/animals/lion.png")
                                    .build(),
                                contentDescription = null,
                                modifier = Modifier.size(180.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Surface(
                        color = Color(0xFFFFF9C4),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Lightbulb, null, tint = Color(0xFFFFD700), modifier = Modifier.size(32.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("TIPS", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFFF39C12))
                                Text("Take your time, have fun and keep learning new things!", fontSize = 12.sp, color = Color.DarkGray)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = onGotIt,
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                        shape = RoundedCornerShape(30.dp),
                        modifier = Modifier.fillMaxWidth().height(60.dp)
                    ) {
                        Text("GOT IT!", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
        }
    }
}

@Composable
fun StepItem(num: Int, icon: androidx.compose.ui.graphics.vector.ImageVector, text: String, color: Color) {
    Row(
        modifier = Modifier.padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(shape = CircleShape, color = color, modifier = Modifier.size(36.dp)) {
            Box(contentAlignment = Alignment.Center) {
                Text(num.toString(), color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Surface(shape = CircleShape, color = Color.White, shadowElevation = 1.dp, modifier = Modifier.size(32.dp)) {
            Icon(icon, null, tint = color, modifier = Modifier.padding(6.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.DarkGray, lineHeight = 16.sp)
    }
}

@Composable
fun OnboardingPreviewScreen(onFinish: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    
    val previewItems = remember {
        listOf(
            PreviewItem(
                categoryName = "ANIMALS",
                categoryIcon = Icons.Default.Pets,
                categoryColor = Color(0xFF8D6E63),
                item = GameData.categories.find { it.title == "Animal Games" }?.items?.find { it.id == "lion" }
                    ?: GameItem("lion", "Lion", "images/animals/lion.png", "sounds/animals sound/lion.mp3"),
                translation = "शेर",
                tip = "Lions are called the \"Kings of the Jungle\"."
            ),
            PreviewItem(
                categoryName = "BIRDS",
                categoryIcon = Icons.Default.Pets, // Using Pets as a fallback if Bird icon not in default set
                categoryColor = Color(0xFF2196F3),
                item = GameData.categories.find { it.title == "Bird Games" }?.items?.find { it.id == "parrot" }
                    ?: GameItem("parrot", "Parrot", "images/birds/parrot.png", "sounds/birds sound/parrot1.mp3"),
                translation = "तोता",
                tip = "Parrots are very smart and can mimic human voices!"
            ),
            PreviewItem(
                categoryName = "FRUITS",
                categoryIcon = Icons.Default.Star,
                categoryColor = Color(0xFFE91E63),
                item = GameData.categories.find { it.title == "Fruit Games" }?.items?.find { it.id == "apple" }
                    ?: GameItem("apple", "Apple", "images/fruits/apple.png", "sounds/fruit name/apple.mp3"),
                translation = "सेब",
                tip = "An apple a day keeps the doctor away!"
            ),
            PreviewItem(
                categoryName = "VEGETABLES",
                categoryIcon = Icons.Default.Eco,
                categoryColor = Color(0xFF4CAF50),
                item = GameData.categories.find { it.title == "Vegetable Games" }?.items?.find { it.id == "carrot" }
                    ?: GameItem("carrot", "Carrot", "images/vegitables/carrot.png", "sounds/vegitables name/carrot.mp3"),
                translation = "गाजर",
                tip = "Carrots are great for your eyesight!"
            )
        )
    }
    
    var currentIndex by remember { mutableIntStateOf(0) }
    val currentItem = previewItems[currentIndex]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFEF9F0))
    ) {
        ParticleBackground()

        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    if (currentIndex > 0) currentIndex--
                }) {
                    Surface(shape = CircleShape, color = Color(0xFF6C5CE7)) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White, modifier = Modifier.padding(8.dp))
                    }
                }

                Surface(
                    color = currentItem.categoryColor,
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(2.dp, currentItem.categoryColor.copy(alpha = 0.8f))
                ) {
                    Row(modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(currentItem.categoryIcon, null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Text(" ${currentItem.categoryName} ", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Icon(currentItem.categoryIcon, null, tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }

                IconButton(onClick = onFinish) {
                    Surface(shape = CircleShape, color = Color(0xFF2196F3)) {
                        Icon(Icons.Default.Home, "Home", tint = Color.White, modifier = Modifier.padding(8.dp))
                    }
                }
            }

            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                Surface(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    shape = RoundedCornerShape(32.dp),
                    color = Color.White,
                    shadowElevation = 4.dp
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            color = Color(0xFF4CAF50),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.padding(top = 16.dp)
                        ) {
                            Text("${currentIndex + 1} / ${previewItems.size}", color = Color.White, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), fontWeight = FontWeight.Bold)
                        }

                        Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data("file:///android_asset/${currentItem.item.imagePath}")
                                    .build(),
                                contentDescription = null,
                                modifier = Modifier.fillMaxHeight(0.7f)
                            )
                            
                            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                NavigationArrow(Icons.AutoMirrored.Filled.ArrowBack) {
                                    if (currentIndex > 0) currentIndex--
                                }
                                NavigationArrow(Icons.AutoMirrored.Filled.ArrowForward) {
                                    if (currentIndex < previewItems.size - 1) currentIndex++
                                }
                            }
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom = 24.dp)) {
                            Text(currentItem.item.name, fontSize = 48.sp, fontWeight = FontWeight.Black, color = Color(0xFF1565C0))
                            Text(currentItem.translation, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6C5CE7))
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                ActionButton("SOUND", Color(0xFF4CAF50), Icons.AutoMirrored.Filled.VolumeUp, Modifier.weight(1f)) {
                                    SoundUtils.playSound(context, currentItem.item.soundPath)
                                }
                                ActionButton("SPELLING", Color(0xFFFF9800), Icons.Default.FontDownload, Modifier.weight(1f)) {
                                    scope.launch {
                                        SoundUtils.playSpelling(context, currentItem.item)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                color = Color(0xFFE3F2FD)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = CircleShape, color = Color(0xFF2196F3), modifier = Modifier.size(40.dp)) {
                        Icon(Icons.Default.Lightbulb, null, tint = Color.White, modifier = Modifier.padding(8.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Did you know?", fontWeight = FontWeight.Bold, color = Color(0xFF1565C0))
                        Text(currentItem.tip, fontSize = 12.sp, color = Color.DarkGray)
                    }
                }
            }
        }
    }
}

data class PreviewItem(
    val categoryName: String,
    val categoryIcon: ImageVector,
    val categoryColor: Color,
    val item: GameItem,
    val translation: String,
    val tip: String
)

@Composable
fun NavigationArrow(icon: ImageVector, onClick: () -> Unit) {
    Surface(
        shape = CircleShape,
        color = Color(0xFF2196F3),
        shadowElevation = 2.dp,
        modifier = Modifier.size(48.dp)
            .clickable(onClick = onClick)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(24.dp))
        }
    }
}

@Composable
fun ActionButton(label: String, color: Color, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.height(60.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(label, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}
