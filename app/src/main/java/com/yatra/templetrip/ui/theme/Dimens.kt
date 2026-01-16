package com.yatra.templetrip.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Dimensions system for TempleTrip app.
 * Provides consistent spacing, sizing, and layout values throughout the app.
 */
data class Dimensions(
    // Spacing Scale (based on 4dp grid)
    val spacingXxs: Dp = 2.dp,
    val spacingXs: Dp = 4.dp,
    val spacingSm: Dp = 8.dp,
    val spacingMd: Dp = 12.dp,
    val spacingLg: Dp = 16.dp,
    val spacingXl: Dp = 24.dp,
    val spacingXxl: Dp = 32.dp,
    val spacingXxxl: Dp = 48.dp,

    // Corner Radius
    val cornerRadiusXs: Dp = 4.dp,
    val cornerRadiusSm: Dp = 8.dp,
    val cornerRadiusMd: Dp = 12.dp,
    val cornerRadiusLg: Dp = 16.dp,
    val cornerRadiusXl: Dp = 20.dp,
    val cornerRadiusFull: Dp = 50.dp,

    // Icon Sizes
    val iconSizeXs: Dp = 12.dp,
    val iconSizeSm: Dp = 16.dp,
    val iconSizeMd: Dp = 24.dp,
    val iconSizeLg: Dp = 32.dp,
    val iconSizeXl: Dp = 48.dp,

    // Touch Targets (minimum 48dp for accessibility)
    val touchTargetMin: Dp = 48.dp,
    val touchTargetMd: Dp = 56.dp,
    val touchTargetLg: Dp = 64.dp,

    // Card Dimensions
    val cardImageHeight: Dp = 200.dp,
    val cardElevation: Dp = 4.dp,
    val cardElevationPressed: Dp = 8.dp,
    val cardPadding: Dp = 16.dp,

    // Temple Card Specific
    val templeCardHeight: Dp = 220.dp,
    val templeCardImageHeight: Dp = 200.dp,

    // Badge Sizes
    val badgeHeight: Dp = 24.dp,
    val badgePaddingHorizontal: Dp = 10.dp,
    val badgePaddingVertical: Dp = 6.dp,

    // Live Indicator
    val liveIndicatorSize: Dp = 8.dp,
    val liveIndicatorRippleSize: Dp = 16.dp,

    // Bottom Navigation
    val bottomNavHeight: Dp = 80.dp,
    val bottomNavIconSize: Dp = 24.dp,
    val bottomNavIndicatorHeight: Dp = 32.dp,

    // Top App Bar
    val topAppBarHeight: Dp = 64.dp,
    val topAppBarElevated: Dp = 4.dp,

    // Search Bar
    val searchBarHeight: Dp = 56.dp,
    val searchBarCornerRadius: Dp = 28.dp,

    // Button Heights
    val buttonHeightSm: Dp = 36.dp,
    val buttonHeightMd: Dp = 44.dp,
    val buttonHeightLg: Dp = 52.dp,

    // FAB
    val fabSize: Dp = 56.dp,
    val fabSizeSmall: Dp = 40.dp,
    val fabSizeLarge: Dp = 96.dp,

    // Divider
    val dividerThickness: Dp = 1.dp,

    // Avatar Sizes
    val avatarSizeSm: Dp = 32.dp,
    val avatarSizeMd: Dp = 48.dp,
    val avatarSizeLg: Dp = 64.dp,
    val avatarSizeXl: Dp = 96.dp,

    // Shimmer
    val shimmerCornerRadius: Dp = 8.dp,

    // Modal/Sheet
    val bottomSheetCornerRadius: Dp = 24.dp,
    val dialogCornerRadius: Dp = 28.dp,

    // Screen Padding
    val screenPaddingHorizontal: Dp = 16.dp,
    val screenPaddingVertical: Dp = 16.dp,

    // Content Max Width (for tablets)
    val contentMaxWidth: Dp = 600.dp,

    // Animation Durations (in ms, stored as Int)
    val animDurationFast: Int = 150,
    val animDurationMedium: Int = 300,
    val animDurationSlow: Int = 450,
    val animDurationEnter: Int = 400,
    val animDurationExit: Int = 200
)

/**
 * Default dimensions for standard screen sizes
 */
val DefaultDimensions = Dimensions()

/**
 * Compact dimensions for smaller screens
 */
val CompactDimensions = Dimensions(
    spacingLg = 12.dp,
    spacingXl = 20.dp,
    spacingXxl = 28.dp,
    cardImageHeight = 180.dp,
    templeCardHeight = 200.dp,
    screenPaddingHorizontal = 12.dp
)

/**
 * Composition local for accessing dimensions
 */
val LocalDimensions = staticCompositionLocalOf { DefaultDimensions }

/**
 * Access dimensions from current composition
 */
object Dimens {
    val current: Dimensions
        @Composable
        @ReadOnlyComposable
        get() = LocalDimensions.current

    // Quick access properties
    val spacingXxs: Dp @Composable @ReadOnlyComposable get() = current.spacingXxs
    val spacingXs: Dp @Composable @ReadOnlyComposable get() = current.spacingXs
    val spacingSm: Dp @Composable @ReadOnlyComposable get() = current.spacingSm
    val spacingMd: Dp @Composable @ReadOnlyComposable get() = current.spacingMd
    val spacingLg: Dp @Composable @ReadOnlyComposable get() = current.spacingLg
    val spacingXl: Dp @Composable @ReadOnlyComposable get() = current.spacingXl
    val spacingXxl: Dp @Composable @ReadOnlyComposable get() = current.spacingXxl
    val spacingXxxl: Dp @Composable @ReadOnlyComposable get() = current.spacingXxxl

    val cornerRadiusXs: Dp @Composable @ReadOnlyComposable get() = current.cornerRadiusXs
    val cornerRadiusSm: Dp @Composable @ReadOnlyComposable get() = current.cornerRadiusSm
    val cornerRadiusMd: Dp @Composable @ReadOnlyComposable get() = current.cornerRadiusMd
    val cornerRadiusLg: Dp @Composable @ReadOnlyComposable get() = current.cornerRadiusLg
    val cornerRadiusXl: Dp @Composable @ReadOnlyComposable get() = current.cornerRadiusXl
    val cornerRadiusFull: Dp @Composable @ReadOnlyComposable get() = current.cornerRadiusFull

    val iconSizeXs: Dp @Composable @ReadOnlyComposable get() = current.iconSizeXs
    val iconSizeSm: Dp @Composable @ReadOnlyComposable get() = current.iconSizeSm
    val iconSizeMd: Dp @Composable @ReadOnlyComposable get() = current.iconSizeMd
    val iconSizeLg: Dp @Composable @ReadOnlyComposable get() = current.iconSizeLg
    val iconSizeXl: Dp @Composable @ReadOnlyComposable get() = current.iconSizeXl
}
