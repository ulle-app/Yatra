package com.yatra.templetrip.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.yatra.templetrip.ui.theme.DefaultAppShapes
import com.yatra.templetrip.ui.theme.GlassBorder
import com.yatra.templetrip.ui.theme.GlassWhite
import com.yatra.templetrip.ui.theme.GlassWhiteDark
import com.yatra.templetrip.ui.theme.GlassWhiteLight

/**
 * Glassmorphism surface variants for different use cases
 */
enum class GlassStyle {
    /**
     * Standard glass effect (80% white)
     */
    Standard,

    /**
     * Light glass effect (60% white) - more transparent
     */
    Light,

    /**
     * Dark glass effect (90% white) - more opaque
     */
    Dark,

    /**
     * Subtle glass effect - minimal transparency
     */
    Subtle
}

/**
 * A glassmorphic surface component that creates a frosted glass effect.
 * Used for badges, overlays, and cards that need to show content beneath them.
 *
 * Matches the glassmorphism style used in TirthaYatra web app.
 *
 * @param modifier Modifier to apply to the surface
 * @param style The glass style variant (Standard, Light, Dark, Subtle)
 * @param shape The shape of the surface
 * @param borderWidth Width of the glass border
 * @param blurRadius Blur radius for the frosted effect (requires API 31+)
 * @param contentAlignment Alignment of content within the surface
 * @param content The composable content to display
 */
@Composable
fun GlassmorphicSurface(
    modifier: Modifier = Modifier,
    style: GlassStyle = GlassStyle.Standard,
    shape: Shape = DefaultAppShapes.glassSurface,
    borderWidth: Dp = 1.dp,
    blurRadius: Dp = 0.dp,
    contentAlignment: Alignment = Alignment.Center,
    content: @Composable BoxScope.() -> Unit
) {
    val backgroundColor = when (style) {
        GlassStyle.Standard -> GlassWhite
        GlassStyle.Light -> GlassWhiteLight
        GlassStyle.Dark -> GlassWhiteDark
        GlassStyle.Subtle -> Color.White.copy(alpha = 0.95f)
    }

    val borderColor = when (style) {
        GlassStyle.Standard -> GlassBorder
        GlassStyle.Light -> GlassBorder.copy(alpha = 0.1f)
        GlassStyle.Dark -> GlassBorder.copy(alpha = 0.3f)
        GlassStyle.Subtle -> GlassBorder.copy(alpha = 0.05f)
    }

    Box(
        modifier = modifier
            .then(
                if (blurRadius > 0.dp) Modifier.blur(blurRadius) else Modifier
            )
            .clip(shape)
            .background(backgroundColor)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = shape
            ),
        contentAlignment = contentAlignment,
        content = content
    )
}

/**
 * A compact glassmorphic badge surface for small indicators.
 * Pre-configured with badge-appropriate styling.
 *
 * @param modifier Modifier to apply to the badge
 * @param style The glass style variant
 * @param content The composable content to display
 */
@Composable
fun GlassBadge(
    modifier: Modifier = Modifier,
    style: GlassStyle = GlassStyle.Standard,
    content: @Composable BoxScope.() -> Unit
) {
    GlassmorphicSurface(
        modifier = modifier,
        style = style,
        shape = DefaultAppShapes.glassBadge,
        borderWidth = 0.5.dp,
        contentAlignment = Alignment.Center,
        content = content
    )
}

/**
 * A glassmorphic card surface for larger content areas.
 * Pre-configured with card-appropriate styling and padding.
 *
 * @param modifier Modifier to apply to the card
 * @param style The glass style variant
 * @param content The composable content to display
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    style: GlassStyle = GlassStyle.Standard,
    content: @Composable BoxScope.() -> Unit
) {
    GlassmorphicSurface(
        modifier = modifier,
        style = style,
        shape = DefaultAppShapes.card,
        borderWidth = 1.dp,
        contentAlignment = Alignment.TopStart,
        content = {
            Box(modifier = Modifier.padding(16.dp)) {
                content()
            }
        }
    )
}

/**
 * A glassmorphic stat box for displaying metrics.
 * Used in temple cards for wait time and crowd level displays.
 *
 * @param modifier Modifier to apply to the stat box
 * @param content The composable content to display
 */
@Composable
fun GlassStatBox(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    GlassmorphicSurface(
        modifier = modifier,
        style = GlassStyle.Standard,
        shape = DefaultAppShapes.cardSmall,
        borderWidth = 0.dp,
        contentAlignment = Alignment.TopStart,
        content = {
            Box(modifier = Modifier.padding(12.dp)) {
                content()
            }
        }
    )
}
