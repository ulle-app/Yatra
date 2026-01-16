package com.yatra.templetrip.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.sp
import com.yatra.templetrip.ui.theme.CrowdLow
import com.yatra.templetrip.ui.theme.White

/**
 * Live indicator component with pulsing animation.
 * Shows a green dot with "LIVE" text to indicate real-time data.
 *
 * Matches the live indicator style from TirthaYatra web app.
 *
 * @param modifier Modifier to apply to the component
 * @param showLabel Whether to show the "LIVE" text label
 * @param dotSize Size of the indicator dot
 * @param dotColor Color of the indicator dot
 * @param labelColor Color of the label text
 * @param animated Whether to show pulse animation
 */
@Composable
fun LiveIndicator(
    modifier: Modifier = Modifier,
    showLabel: Boolean = true,
    dotSize: Dp = 8.dp,
    dotColor: Color = CrowdLow,
    labelColor: Color = White,
    animated: Boolean = true
) {
    val infiniteTransition = rememberInfiniteTransition(label = "live_pulse")

    // Pulse animation for the outer ring
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_scale"
    )

    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_alpha"
    )

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // Pulsing dot container
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(dotSize * 2)
        ) {
            // Outer pulse ring (animated)
            if (animated) {
                Box(
                    modifier = Modifier
                        .size(dotSize)
                        .scale(pulseScale)
                        .alpha(pulseAlpha)
                        .clip(CircleShape)
                        .background(dotColor)
                )
            }

            // Inner solid dot
            Box(
                modifier = Modifier
                    .size(dotSize)
                    .clip(CircleShape)
                    .background(dotColor)
            )
        }

        // LIVE label
        if (showLabel) {
            Text(
                text = "LIVE",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = labelColor,
                letterSpacing = 1.sp
            )
        }
    }
}

/**
 * Compact live indicator without label.
 * Used when space is limited.
 *
 * @param modifier Modifier to apply to the component
 * @param size Size of the indicator dot
 * @param color Color of the indicator
 * @param animated Whether to show pulse animation
 */
@Composable
fun LiveDot(
    modifier: Modifier = Modifier,
    size: Dp = 8.dp,
    color: Color = CrowdLow,
    animated: Boolean = true
) {
    LiveIndicator(
        modifier = modifier,
        showLabel = false,
        dotSize = size,
        dotColor = color,
        animated = animated
    )
}

/**
 * Live indicator with badge styling.
 * Shows a glassmorphic badge with live indicator.
 *
 * @param modifier Modifier to apply to the component
 * @param animated Whether to show pulse animation
 */
@Composable
fun LiveBadge(
    modifier: Modifier = Modifier,
    animated: Boolean = true
) {
    GlassBadge(
        modifier = modifier,
        style = GlassStyle.Light
    ) {
        LiveIndicator(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            showLabel = true,
            animated = animated
        )
    }
}
