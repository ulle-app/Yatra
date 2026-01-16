package com.yatra.templetrip.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.yatra.templetrip.ui.theme.CrowdHigh
import com.yatra.templetrip.ui.theme.CrowdHighSurface
import com.yatra.templetrip.ui.theme.CrowdLow
import com.yatra.templetrip.ui.theme.CrowdLowSurface
import com.yatra.templetrip.ui.theme.CrowdMedium
import com.yatra.templetrip.ui.theme.CrowdMediumSurface
import com.yatra.templetrip.ui.theme.TextPrimary
import com.yatra.templetrip.ui.theme.getCrowdLevelColor
import com.yatra.templetrip.ui.theme.getCrowdLevelSurface

/**
 * Crowd level enum for type-safe crowd level handling
 */
enum class CrowdLevel(val displayName: String) {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High");

    companion object {
        fun fromString(value: String): CrowdLevel {
            return when (value.lowercase()) {
                "low" -> LOW
                "medium" -> MEDIUM
                "high" -> HIGH
                else -> MEDIUM
            }
        }
    }
}

/**
 * Get the color for a crowd level
 */
@Composable
fun CrowdLevel.color(): Color {
    return when (this) {
        CrowdLevel.LOW -> CrowdLow
        CrowdLevel.MEDIUM -> CrowdMedium
        CrowdLevel.HIGH -> CrowdHigh
    }
}

/**
 * Get the surface color for a crowd level
 */
@Composable
fun CrowdLevel.surfaceColor(): Color {
    return when (this) {
        CrowdLevel.LOW -> CrowdLowSurface
        CrowdLevel.MEDIUM -> CrowdMediumSurface
        CrowdLevel.HIGH -> CrowdHighSurface
    }
}

/**
 * Crowd indicator dot with optional pulse animation for high crowd.
 *
 * @param level The crowd level
 * @param modifier Modifier to apply
 * @param size Size of the dot
 * @param animated Whether to animate (pulses only for HIGH level)
 */
@Composable
fun CrowdDot(
    level: CrowdLevel,
    modifier: Modifier = Modifier,
    size: Dp = 10.dp,
    animated: Boolean = true
) {
    val color by animateColorAsState(
        targetValue = level.color(),
        animationSpec = tween(300),
        label = "crowd_color"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "crowd_pulse")

    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (level == CrowdLevel.HIGH && animated) 1.3f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "crowd_pulse_scale"
    )

    Box(
        modifier = modifier
            .size(size)
            .scale(pulseScale)
            .clip(CircleShape)
            .background(color)
    )
}

/**
 * Crowd badge with colored background and text.
 * Shows the crowd level with appropriate coloring.
 *
 * @param level The crowd level (LOW, MEDIUM, HIGH)
 * @param modifier Modifier to apply
 * @param showIcon Whether to show the people icon
 * @param showDot Whether to show the colored dot
 */
@Composable
fun CrowdBadge(
    level: CrowdLevel,
    modifier: Modifier = Modifier,
    showIcon: Boolean = false,
    showDot: Boolean = true
) {
    val crowdColor = level.color()
    val surfaceColor = level.surfaceColor()

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = surfaceColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (showIcon) {
                Icon(
                    imageVector = Icons.Default.People,
                    contentDescription = null,
                    modifier = Modifier.size(14.dp),
                    tint = crowdColor
                )
            }

            if (showDot) {
                CrowdDot(
                    level = level,
                    size = 8.dp,
                    animated = level == CrowdLevel.HIGH
                )
            }

            Text(
                text = level.displayName.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = crowdColor
            )
        }
    }
}

/**
 * Crowd badge using string level value.
 * Convenience wrapper for string-based crowd levels.
 *
 * @param level The crowd level as a string
 * @param modifier Modifier to apply
 * @param showIcon Whether to show the people icon
 * @param showDot Whether to show the colored dot
 */
@Composable
fun CrowdBadge(
    level: String,
    modifier: Modifier = Modifier,
    showIcon: Boolean = false,
    showDot: Boolean = true
) {
    CrowdBadge(
        level = CrowdLevel.fromString(level),
        modifier = modifier,
        showIcon = showIcon,
        showDot = showDot
    )
}

/**
 * Compact crowd level display with just dot and text.
 * Used in temple cards and lists where space is limited.
 *
 * @param level The crowd level
 * @param modifier Modifier to apply
 */
@Composable
fun CrowdLevelCompact(
    level: CrowdLevel,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        CrowdDot(
            level = level,
            size = 10.dp
        )
        Text(
            text = level.displayName.uppercase(),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
    }
}

/**
 * Full crowd info card showing level and additional info.
 * Used in detail screens.
 *
 * @param level The crowd level
 * @param waitTime Optional wait time text
 * @param modifier Modifier to apply
 */
@Composable
fun CrowdInfoCard(
    level: CrowdLevel,
    waitTime: String? = null,
    modifier: Modifier = Modifier
) {
    GlassStatBox(modifier = modifier) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "CROWD",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            CrowdLevelCompact(level = level)

            if (waitTime != null) {
                Text(
                    text = "Est. wait: $waitTime",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
