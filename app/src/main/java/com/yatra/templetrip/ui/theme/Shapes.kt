package com.yatra.templetrip.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * App-wide shape definitions for consistent corner radius across the app.
 * Matches TirthaYatra web app design system.
 */
data class AppShapes(
    // Basic corner radius shapes
    val extraSmall: Shape = RoundedCornerShape(4.dp),
    val small: Shape = RoundedCornerShape(8.dp),
    val medium: Shape = RoundedCornerShape(12.dp),
    val large: Shape = RoundedCornerShape(16.dp),
    val extraLarge: Shape = RoundedCornerShape(20.dp),
    val full: Shape = CircleShape,

    // Component-specific shapes
    val card: Shape = RoundedCornerShape(16.dp),
    val cardSmall: Shape = RoundedCornerShape(12.dp),
    val cardLarge: Shape = RoundedCornerShape(20.dp),

    val button: Shape = RoundedCornerShape(8.dp),
    val buttonSmall: Shape = RoundedCornerShape(6.dp),
    val buttonLarge: Shape = RoundedCornerShape(12.dp),
    val buttonPill: Shape = RoundedCornerShape(50),

    val chip: Shape = RoundedCornerShape(16.dp),
    val badge: Shape = RoundedCornerShape(12.dp),

    val textField: Shape = RoundedCornerShape(12.dp),
    val searchBar: Shape = RoundedCornerShape(28.dp),

    val dialog: Shape = RoundedCornerShape(28.dp),
    val bottomSheet: Shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),

    val image: Shape = RoundedCornerShape(16.dp),
    val imageSmall: Shape = RoundedCornerShape(12.dp),
    val imageLarge: Shape = RoundedCornerShape(20.dp),

    val avatar: Shape = CircleShape,
    val avatarSquare: Shape = RoundedCornerShape(12.dp),

    // Glassmorphism shapes
    val glassSurface: Shape = RoundedCornerShape(16.dp),
    val glassBadge: Shape = RoundedCornerShape(20.dp),

    // Asymmetric shapes (for special cards)
    val cardTopRounded: Shape = RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomStart = 0.dp,
        bottomEnd = 0.dp
    ),
    val cardBottomRounded: Shape = RoundedCornerShape(
        topStart = 0.dp,
        topEnd = 0.dp,
        bottomStart = 16.dp,
        bottomEnd = 16.dp
    ),

    // Navigation shapes
    val navIndicator: Shape = RoundedCornerShape(16.dp),
    val tabIndicator: Shape = RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp)
)

/**
 * Default app shapes
 */
val DefaultAppShapes = AppShapes()

/**
 * Composition local for accessing app shapes
 */
val LocalAppShapes = staticCompositionLocalOf { DefaultAppShapes }

/**
 * Access shapes from current composition
 */
object AppShape {
    val current: AppShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalAppShapes.current
}

/**
 * Material 3 Shapes configuration using app shapes
 */
val Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

/**
 * Utility functions for creating custom shapes
 */
object ShapeUtils {
    /**
     * Create a rounded corner shape with custom corner radii
     */
    fun customRounded(
        topStart: Int = 0,
        topEnd: Int = 0,
        bottomEnd: Int = 0,
        bottomStart: Int = 0
    ): Shape = RoundedCornerShape(
        topStart = topStart.dp,
        topEnd = topEnd.dp,
        bottomEnd = bottomEnd.dp,
        bottomStart = bottomStart.dp
    )

    /**
     * Create a pill shape (fully rounded on sides)
     */
    fun pill(): Shape = RoundedCornerShape(50)

    /**
     * Create a squircle-like shape (rounded square)
     */
    fun squircle(radius: Int = 24): Shape = RoundedCornerShape(radius.dp)
}
