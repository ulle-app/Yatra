package com.yatra.templetrip.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// =====================================================
// COLORS MATCHED FROM TIRTHAYATRA WEB APP
// =====================================================

// Primary Orange (from web: #EA580C / #F97316)
val OrangePrimary = Color(0xFFEA580C)
val OrangeSecondary = Color(0xFFF97316)
val OrangeDark = Color(0xFFD44E0A)
val OrangeLight = Color(0xFFF3B18C)  // Soft peach for buttons
val OrangeSurface = Color(0xFFFFF7ED)  // Very light orange for surfaces

// Text Colors (from web: #020817)
val TextPrimary = Color(0xFF020817)
val TextSecondary = Color(0xFF64748B)
val TextTertiary = Color(0xFF94A3B8)
val TextOnDark = Color(0xFFFFFFFF)
val TextOnPrimary = Color(0xFFFFFFFF)

// Background Colors (from web)
val BackgroundWhite = Color(0xFFFFFFFF)
val BackgroundGray = Color(0xFFF1F5F9)
val BackgroundMuted = Color(0xFFF8FAFC)
val SurfaceWhite = Color(0xFFFFFFFF)

// Blue accent (from web: #2563EB)
val BlueAccent = Color(0xFF2563EB)
val BlueLight = Color(0xFF3B82F6)
val BlueSurface = Color(0xFFEFF6FF)

// Crowd Level Colors (exact web colors)
val CrowdHigh = Color(0xFFEF4444)      // Red
val CrowdMedium = Color(0xFFEAB308)    // Yellow/Gold
val CrowdLow = Color(0xFF22C55E)       // Green

// Crowd Level Surfaces (for badges and backgrounds)
val CrowdHighSurface = Color(0xFFFEE2E2)
val CrowdMediumSurface = Color(0xFFFEF3C7)
val CrowdLowSurface = Color(0xFFDCFCE7)

// Status Colors
val Success = Color(0xFF22C55E)
val SuccessLight = Color(0xFF4ADE80)
val SuccessSurface = Color(0xFFDCFCE7)

val Warning = Color(0xFFEAB308)
val WarningLight = Color(0xFFFACC15)
val WarningSurface = Color(0xFFFEF3C7)

val Error = Color(0xFFEF4444)
val ErrorLight = Color(0xFFF87171)
val ErrorSurface = Color(0xFFFEE2E2)

val Info = Color(0xFF2563EB)
val InfoLight = Color(0xFF3B82F6)
val InfoSurface = Color(0xFFDBEAFE)

// Card Overlay Gradients
val CardOverlay = Color(0x99000000)  // 60% black for image overlay
val CardOverlayLight = Color(0x4D000000)  // 30% black
val CardOverlayDark = Color(0xB3000000)  // 70% black

// Glassmorphism Colors
val GlassWhite = Color(0xCCFFFFFF)   // 80% white
val GlassWhiteLight = Color(0x99FFFFFF)  // 60% white
val GlassWhiteDark = Color(0xE6FFFFFF)  // 90% white
val GlassBorder = Color(0x33FFFFFF)  // 20% white border
val GlassBorderLight = Color(0x1AFFFFFF)  // 10% white border

// Dark Glass (for dark mode)
val GlassDark = Color(0xCC1E293B)
val GlassDarkBorder = Color(0x33FFFFFF)

// Shadows
val ShadowColor = Color(0x1A000000)  // 10% black
val ShadowColorDark = Color(0x33000000)  // 20% black

// Dark Mode Support
val BackgroundDark = Color(0xFF0F172A)
val BackgroundDarkElevated = Color(0xFF1E293B)
val SurfaceDark = Color(0xFF1E293B)
val SurfaceDarkElevated = Color(0xFF334155)
val TextPrimaryDark = Color(0xFFFFFFFF)
val TextSecondaryDark = Color(0xFF94A3B8)
val TextTertiaryDark = Color(0xFF64748B)

// Border Colors
val BorderLight = Color(0xFFE2E8F0)
val BorderMedium = Color(0xFFCBD5E1)
val BorderDark = Color(0xFF334155)

// Divider
val DividerLight = Color(0xFFE2E8F0)
val DividerDark = Color(0xFF334155)

// Legacy colors for compatibility
val White = Color(0xFFFFFFFF)
val Black = Color(0xFF000000)
val GrayLight = Color(0xFFF1F5F9)
val GrayMedium = Color(0xFF94A3B8)
val GrayDark = Color(0xFF334155)

// =====================================================
// GRADIENT DEFINITIONS
// =====================================================

/**
 * Standard card overlay gradient (transparent to dark at bottom)
 */
val CardOverlayGradient = Brush.verticalGradient(
    colors = listOf(
        Color.Transparent,
        Color.Black.copy(alpha = 0.3f),
        Color.Black.copy(alpha = 0.7f)
    )
)

/**
 * Hero image overlay gradient for detail screens
 */
val HeroOverlayGradient = Brush.verticalGradient(
    colors = listOf(
        Color.Transparent,
        Color.Black.copy(alpha = 0.2f),
        Color.Black.copy(alpha = 0.6f)
    )
)

/**
 * Primary orange gradient for buttons and accents
 */
val PrimaryGradient = Brush.horizontalGradient(
    colors = listOf(OrangePrimary, OrangeSecondary)
)

/**
 * Sunset gradient for decorative elements
 */
val SunsetGradient = Brush.horizontalGradient(
    colors = listOf(
        Color(0xFFF97316),
        Color(0xFFEA580C),
        Color(0xFFDC2626)
    )
)

/**
 * Success gradient
 */
val SuccessGradient = Brush.horizontalGradient(
    colors = listOf(CrowdLow, Color(0xFF16A34A))
)

/**
 * Glassmorphism shimmer gradient
 */
val ShimmerGradient = Brush.horizontalGradient(
    colors = listOf(
        Color(0xFFE2E8F0),
        Color(0xFFF1F5F9),
        Color(0xFFE2E8F0)
    )
)

// =====================================================
// SEMANTIC COLOR HELPERS
// =====================================================

/**
 * Get crowd level color based on level string
 */
fun getCrowdLevelColor(level: String): Color {
    return when (level.lowercase()) {
        "low" -> CrowdLow
        "medium" -> CrowdMedium
        "high" -> CrowdHigh
        else -> CrowdMedium
    }
}

/**
 * Get crowd level surface color based on level string
 */
fun getCrowdLevelSurface(level: String): Color {
    return when (level.lowercase()) {
        "low" -> CrowdLowSurface
        "medium" -> CrowdMediumSurface
        "high" -> CrowdHighSurface
        else -> CrowdMediumSurface
    }
}
