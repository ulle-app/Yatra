package com.yatra.templetrip.ui.components

import com.yatra.templetrip.util.ImageUtils

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.yatra.templetrip.data.model.Temple
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.SurfaceWhite
import com.yatra.templetrip.ui.theme.TextPrimary
import com.yatra.templetrip.ui.theme.TextSecondary
import com.yatra.templetrip.ui.theme.White
import com.yatra.templetrip.ui.theme.getCrowdLevelColor

/**
 * Premium Temple Card:
 * - High-contrast design for better visibility
 * - Reliable image loading with fallback
 * - Elegant stats display matching the "TirthaYatra" aesthetic
 */
@Composable
fun TempleCard(
    temple: Temple,
    onClick: () -> Unit,
    onAddToPlan: () -> Unit,
    modifier: Modifier = Modifier,
    temperature: Int = 28,
    confidence: Int = 55
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.98f else 1f,
        animationSpec = spring(dampingRatio = 0.8f, stiffness = 400f),
        label = "card_scale"
    )

    Column(modifier = modifier.scale(scale)) {
        Card(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .semantics { contentDescription = "Temple card for ${temple.name}" },
            shape = MaterialTheme.shapes.extraLarge,
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            interactionSource = interactionSource
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Image with enhanced loading feedback
                SubcomposeAsyncImage(
                    model = ImageUtils.getFullImageUrl(temple.imageUrl) ?: "https://images.unsplash.com/photo-1548013146-72479768bada",
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    loading = {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(modifier = Modifier.size(30.dp), color = OrangePrimary, strokeWidth = 2.dp)
                        }
                    },
                    error = {
                        Box(Modifier.fillMaxSize().background(Color(0xFFF5F5F5)), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Warning, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(32.dp))
                                Text("Image Unavailable", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                            }
                        }
                    }
                )

                // Multi-layer Gradient for depth and text legibility
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.4f),
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.85f)
                                ),
                                startY = 0f,
                                endY = Float.POSITIVE_INFINITY
                            )
                        )
                )

                // Top Content (Status & Weather)
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    LiveIndicator(showLabel = true, animated = true, labelColor = White)
                    WeatherBadge(temperature = temperature)
                }

                // Bottom Content (Info & Stats)
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = temple.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(12.dp), tint = White.copy(alpha = 0.7f))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "${temple.location}, ${temple.state}",
                            style = MaterialTheme.typography.bodySmall,
                            color = White.copy(alpha = 0.7f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Stats Boxes (Redesigned for clarity)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatBox(
                            label = "EST. WAIT",
                            value = temple.crowd?.waitTime ?: "1 hr 30 min",
                            icon = Icons.Default.AccessTime,
                            color = getCrowdLevelColor(temple.crowd?.crowdLevel ?: "medium"),
                            modifier = Modifier.weight(1f)
                        )
                        StatBox(
                            label = "CROWD",
                            value = (temple.crowd?.crowdLevel ?: "Medium").uppercase(),
                            color = getCrowdLevelColor(temple.crowd?.crowdLevel ?: "medium"),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Action Footer
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp, start = 4.dp, end = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Confidence: $confidence%",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                fontWeight = FontWeight.Medium
            )
            KnowMoreButton(onClick = onClick)
        }
    }
}

@Composable
private fun StatBox(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    color: Color = White
) {
    Box(
        modifier = modifier
            .background(White.copy(alpha = 0.9f), MaterialTheme.shapes.medium)
            .padding(10.dp)
    ) {
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                if (icon != null) {
                    Icon(icon, contentDescription = null, modifier = Modifier.size(14.dp), tint = color)
                } else {
                    Box(Modifier.size(8.dp).background(color, androidx.compose.foundation.shape.CircleShape))
                }
                Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = TextPrimary)
            }
        }
    }
}
