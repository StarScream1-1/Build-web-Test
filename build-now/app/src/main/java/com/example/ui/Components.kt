package com.example.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui.theme.*

@Composable
fun BackgroundGradient(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = isSystemInDarkTheme()
    val bgColor = MaterialTheme.colorScheme.background
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
    ) {
        // Draw the gorgeous top header area gradient (from-[#2563EB] via-[#9333EA] to-[#F97316])
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .background(
                    Brush.linearGradient(
                        colors = if (isDark) {
                            listOf(
                                Color(0xFF1E3A8A), // Dark Blue
                                Color(0xFF581C87), // Dark Purple
                                Color(0xFF7C2D12)  // Dark Orange
                            )
                        } else {
                            listOf(
                                Color(0xFF2563EB), // Vibrant Blue
                                Color(0xFF9333EA), // Vibrant Purple
                                Color(0xFFF97316)  // Vibrant Orange
                            )
                        },
                        start = Offset(0f, 0f),
                        end = Offset(1000f, 1000f)
                    )
                )
        )
        
        // Inner content
        Box(
            modifier = Modifier.fillMaxSize(),
            content = content
        )
    }
}

@Composable
fun PremiumCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    borderWidth: Dp = 1.dp,
    padding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val isDark = isSystemInDarkTheme()
    val cardBg = if (isDark) Color(0xFF1E293B) else Color.White
    val borderBrush = if (isDark) {
        Brush.linearGradient(listOf(Color(0x1AFFFFFF), Color(0x05FFFFFF)))
    } else {
        SolidColor(Color(0xFFE2E8F0)) // slate-200 border
    }
    val shadowElev = if (isDark) 4.dp else 2.dp

    val cardModifier = if (onClick != null) {
        modifier
            .shadow(shadowElev, RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .background(cardBg)
            .border(borderWidth, borderBrush, RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .padding(padding)
    } else {
        modifier
            .shadow(shadowElev, RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .background(cardBg)
            .border(borderWidth, borderBrush, RoundedCornerShape(24.dp))
            .padding(padding)
    }

    Column(
        modifier = cardModifier,
        content = content
    )
}

@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true
) {
    val brush = if (enabled) {
        Brush.linearGradient(
            colors = listOf(BuildBlue, BuildPurple, BuildOrange)
        )
    } else {
        Brush.linearGradient(
            colors = listOf(Color(0xFF94A3B8), Color(0xFF64748B))
        )
    }

    Box(
        modifier = modifier
            .height(52.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(brush)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun MaterialPlaceholderImage(
    name: String,
    category: String,
    modifier: Modifier = Modifier
) {
    val hash = name.hashCode().coerceAtLeast(0)
    val color1 = when (hash % 5) {
        0 -> Color(0xFF3B82F6) // Blue
        1 -> Color(0xFF8B5CF6) // Purple
        2 -> Color(0xFFF59E0B) // Orange/Amber
        3 -> Color(0xFFEC4899) // Pink
        else -> Color(0xFF10B981) // Green
    }
    val color2 = Color(0xFF1E293B) // Slate Dark

    Canvas(modifier = modifier) {
        // Draw elegant tech diagonal gradient lines
        drawRect(
            brush = Brush.linearGradient(
                colors = listOf(color1, color2),
                start = Offset(0f, 0f),
                end = Offset(size.width, size.height)
            )
        )

        // Draw structural engineering circle grid
        val center = Offset(size.width / 2f, size.height / 2f)
        drawCircle(
            color = Color(0x1AFFFFFF),
            radius = size.width / 4f,
            style = Stroke(width = 2.dp.toPx())
        )
        drawCircle(
            color = Color(0x10FFFFFF),
            radius = size.width / 2.5f,
            style = Stroke(width = 1.dp.toPx())
        )

        drawLine(
            color = Color(0x20FFFFFF),
            start = Offset(0f, 0f),
            end = Offset(size.width, size.height),
            strokeWidth = 1.dp.toPx()
        )
        drawLine(
            color = Color(0x20FFFFFF),
            start = Offset(size.width, 0f),
            end = Offset(0f, size.height),
            strokeWidth = 1.dp.toPx()
        )
    }
}

@Composable
fun PremiumImage(
    imageUrl: String,
    name: String,
    category: String,
    modifier: Modifier = Modifier
) {
    var isError by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        if (imageUrl.isNotEmpty() && !isError) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                onError = { isError = true }
            )
        } else {
            MaterialPlaceholderImage(
                name = name,
                category = category,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun RatingStars(
    rating: Float,
    modifier: Modifier = Modifier,
    iconSize: Dp = 16.dp
) {
    Row(modifier = modifier) {
        val filledStars = rating.toInt()
        val totalStars = 5
        for (i in 1..totalStars) {
            if (i <= filledStars) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = Color(0xFFFBBF24), // Vivid gold yellow
                    modifier = Modifier.size(iconSize)
                )
            } else {
                Icon(
                    imageVector = Icons.Outlined.StarBorder,
                    contentDescription = null,
                    tint = Color(0x4DFFFFFF),
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}

@Composable
fun DynamicProgressBar(
    progress: Float,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "ProgressBarProgress"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(Color(0x22FFFFFF))
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(animatedProgress)
                .clip(RoundedCornerShape(5.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(BuildBlueLight, BuildPurpleLight, BuildOrangeLight)
                    )
                )
        )
    }
}
