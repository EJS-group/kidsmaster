package com.kids.kidap

import android.app.Activity
import android.media.MediaPlayer
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.kids.kidap.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(
    category: Category,
    onBack: () -> Unit
) {
    var isSpellingMode by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf<GameItem?>(null) }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        AdManager.loadRewardedAd(context.applicationContext)
    }

    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFFFEF9F0))) {
        ParticleBackground()

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                DetailHeader(onBack = onBack, onRewardClick = {
                    val activity = context.findActivity()
                    AdManager.showRewardedAd(activity) { amount ->
                        Toast.makeText(context, "Reward Earned: $amount coins!", Toast.LENGTH_SHORT).show()
                    }
                })
            },
            bottomBar = {
                Column {
                    BannerAdView()
                    GardenFooter()
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                ModeTogglePill(
                    isSpellingMode = isSpellingMode,
                    onModeChange = { isSpellingMode = it }
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(category.items) { item ->
                        GameItemCardRedesign(item) {
                            if (isSpellingMode) {
                                selectedItem = item
                            } else {
                                SoundUtils.playSound(context, item.soundPath, item.word)
                            }
                        }
                    }
                }
            }
        }

        if (selectedItem != null) {
            SpellingModal(
                item = selectedItem!!,
                onClose = { selectedItem = null }
            )
        }
    }
}

@Composable
fun DetailHeader(onBack: () -> Unit, onRewardClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable(onClick = onBack)
                    .border(1.dp, Color(0xFFFFCC80), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = TitleOrange,
                    modifier = Modifier.size(24.dp)
                )
            }
            
            Spacer(modifier = Modifier.weight(0.1f))
            
            IconButton(onClick = onRewardClick) {
                Icon(
                    Icons.Default.CardGiftcard,
                    contentDescription = "Reward",
                    tint = TitleOrange
                )
            }

            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(14.dp).offset(y = (-12).dp))

            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = TitleBlue)) {
                        append("Sound ")
                    }
                    withStyle(style = SpanStyle(color = TitleOrange)) {
                        append("Games")
                    }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            
            Icon(Icons.Default.MusicNote, contentDescription = null, tint = Color(0xFFFF6B6B), modifier = Modifier.size(22.dp).offset(y = (-8).dp))
            Icon(Icons.Default.MusicNote, contentDescription = null, tint = Color(0xFF6C5CE7), modifier = Modifier.size(22.dp).offset(y = 2.dp))

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun ModeTogglePill(
    isSpellingMode: Boolean,
    onModeChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .padding(vertical = 8.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Surface(
            modifier = Modifier
                .clip(RoundedCornerShape(30.dp))
                .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(30.dp)),
            color = Color.White,
            shadowElevation = 2.dp
        ) {
            Row(modifier = Modifier.padding(4.dp)) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(if (!isSpellingMode) TogglePurple else Color.Transparent)
                        .clickable { onModeChange(false) }
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = null,
                            tint = if (!isSpellingMode) Color.White else Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Sound",
                            color = if (!isSpellingMode) Color.White else Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
                
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(if (isSpellingMode) TogglePurple else Color.Transparent)
                        .clickable { onModeChange(true) }
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(if (isSpellingMode) Color.White.copy(alpha = 0.3f) else Color.LightGray.copy(alpha = 0.5f))
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text(
                                "ABC",
                                color = if (isSpellingMode) Color.White else Color.Gray,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 10.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Spelling",
                            color = if (isSpellingMode) Color.White else Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GameItemCardRedesign(item: GameItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.85f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(25.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(85.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(Color(0xFFFFF9C4).copy(alpha = 0.6f), Color.Transparent)
                            )
                        )
                )
                
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/${item.imagePath}")
                        .build(),
                    contentDescription = item.name,
                    modifier = Modifier.size(75.dp),
                    contentScale = ContentScale.Fit
                )
            }
            
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 4.dp, bottom = 12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(BadgeOrange),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.id.uppercase().take(1),
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = item.name,
                    color = TitleBlue,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 16.sp,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SpellingModal(item: GameItem, onClose: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var highlightedIndex by remember { mutableIntStateOf(-1) }

    BasicAlertDialog(
        onDismissRequest = onClose,
        modifier = Modifier.fillMaxWidth(0.95f),
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(40.dp),
            color = Color(0xFFFFF9F0) // Soft cream background
        ) {
            Box(modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)) {
                
                // Decorative Stars and Notes
                DecorativeElements()

                // Close Button
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(36.dp)
                        .clickable { onClose() },
                    shape = CircleShape,
                    color = Color.White,
                    shadowElevation = 2.dp
                ) {
                    Icon(
                        Icons.Default.Close, 
                        contentDescription = "Close",
                        modifier = Modifier.padding(8.dp),
                        tint = Color.Gray
                    )
                }
                
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Large Circular Image with Border and Glow
                    Box(
                        modifier = Modifier
                            .size(180.dp)
                            .padding(10.dp)
                            .clickable {
                                SoundUtils.playSound(context, item.soundPath, item.word)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        // Glow
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(Color(0xFFF39C12).copy(alpha = 0.2f), Color.Transparent)
                                    )
                                )
                        )
                        // Border
                        Surface(
                            modifier = Modifier
                                .fillMaxSize()
                                .border(8.dp, Color(0xFFF39C12), CircleShape),
                            shape = CircleShape,
                            color = Color.White
                        ) {
                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data("file:///android_asset/${item.imagePath}")
                                    .build(),
                                contentDescription = item.name,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(20.dp),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Character Grid for Interactive Spelling
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        maxItemsInEachRow = 8
                    ) {
                        item.word.replace(" ", "").forEachIndexed { index, char ->
                            val isHighlighted = highlightedIndex == index
                            Surface(
                                modifier = Modifier
                                    .padding(4.dp)
                                    .size(45.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        SoundUtils.playLetter(context, char)
                                    }
                                    .border(
                                        width = 2.dp,
                                        color = if (isHighlighted) BadgeOrange else Color.LightGray.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(12.dp)
                                    ),
                                color = if (isHighlighted) BadgeOrange.copy(alpha = 0.1f) else Color.White,
                                shadowElevation = if (isHighlighted) 4.dp else 1.dp
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = char.uppercase(),
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isHighlighted) BadgeOrange else TitleBlue
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Word Title
                    Text(
                        text = item.word.uppercase(),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1565C0),
                        letterSpacing = 2.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Dotted line with Star
                    DottedDividerWithStar()

                    Spacer(modifier = Modifier.height(16.dp))

                    // Description Box
                    if (item.description != null) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp)),
                            color = Color(0xFFFFF9C4).copy(alpha = 0.4f)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White,
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = null,
                                        tint = Color(0xFF1565C0),
                                        modifier = Modifier.padding(8.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Text(
                                    text = item.description,
                                    fontSize = 14.sp,
                                    color = Color.DarkGray,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Bottom Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        OutlinedButton(
                            onClick = { 
                                SoundUtils.playSound(context, item.soundPath, item.word)
                            },
                            modifier = Modifier.weight(1f).height(50.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF1565C0)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Pronounce", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Button(
                            onClick = {
                                scope.launch {
                                    SoundUtils.playSpelling(context, item) { index ->
                                        highlightedIndex = index
                                    }
                                }
                            },
                            modifier = Modifier.weight(1f).height(50.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Color.White.copy(alpha = 0.3f))
                                        .padding(horizontal = 4.dp, vertical = 2.dp)
                                ) {
                                    Text("ABC", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Spell Word", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DecorativeElements() {
    Box(modifier = Modifier.fillMaxWidth().height(200.dp)) {
        Icon(Icons.Default.Star, null, tint = Color(0xFFFFD700), modifier = Modifier.offset(x = 10.dp, y = 20.dp).size(24.dp))
        Icon(Icons.Default.MusicNote, null, tint = Color(0xFF64B5F6), modifier = Modifier.offset(x = 220.dp, y = 30.dp).size(20.dp))
        Icon(Icons.Default.Star, null, tint = Color(0xFFFFD700), modifier = Modifier.offset(x = 40.dp, y = 140.dp).size(16.dp))
        Icon(Icons.Default.MusicNote, null, tint = Color(0xFFFF6B6B), modifier = Modifier.offset(x = 240.dp, y = 110.dp).size(18.dp))
    }
}

@Composable
fun DottedDividerWithStar() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        androidx.compose.foundation.Canvas(modifier = Modifier.weight(1f).height(1.dp)) {
            drawLine(
                color = Color.LightGray,
                start = androidx.compose.ui.geometry.Offset(0f, 0f),
                end = androidx.compose.ui.geometry.Offset(size.width, 0f),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
            )
        }
        Icon(
            Icons.Default.Star, 
            contentDescription = null, 
            tint = Color(0xFFF39C12), 
            modifier = Modifier.size(14.dp).padding(horizontal = 4.dp)
        )
        androidx.compose.foundation.Canvas(modifier = Modifier.weight(1f).height(1.dp)) {
            drawLine(
                color = Color.LightGray,
                start = androidx.compose.ui.geometry.Offset(0f, 0f),
                end = androidx.compose.ui.geometry.Offset(size.width, 0f),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
            )
        }
    }
}

