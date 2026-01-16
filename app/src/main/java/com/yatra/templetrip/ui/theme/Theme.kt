package com.yatra.templetrip.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// =====================================================
// COLOR SCHEMES
// =====================================================

/**
 * Light theme color scheme matching TirthaYatra web app
 */
private val LightColorScheme = lightColorScheme(
    // Primary colors
    primary = OrangePrimary,
    onPrimary = White,
    primaryContainer = OrangeSurface,
    onPrimaryContainer = OrangeDark,

    // Secondary colors
    secondary = BlueAccent,
    onSecondary = White,
    secondaryContainer = BlueSurface,
    onSecondaryContainer = BlueAccent,

    // Tertiary colors (success/green)
    tertiary = CrowdLow,
    onTertiary = White,
    tertiaryContainer = CrowdLowSurface,
    onTertiaryContainer = CrowdLow,

    // Background & Surface
    background = BackgroundWhite,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = BackgroundGray,
    onSurfaceVariant = TextSecondary,
    surfaceTint = OrangePrimary,

    // Error colors
    error = Error,
    onError = White,
    errorContainer = ErrorSurface,
    onErrorContainer = Error,

    // Outline & Dividers
    outline = BorderMedium,
    outlineVariant = BorderLight,

    // Inverse colors
    inverseSurface = BackgroundDark,
    inverseOnSurface = TextPrimaryDark,
    inversePrimary = OrangeLight,

    // Scrim
    scrim = Black.copy(alpha = 0.32f)
)

/**
 * Dark theme color scheme
 */
private val DarkColorScheme = darkColorScheme(
    // Primary colors
    primary = OrangeSecondary,
    onPrimary = White,
    primaryContainer = OrangeDark,
    onPrimaryContainer = OrangeLight,

    // Secondary colors
    secondary = BlueLight,
    onSecondary = White,
    secondaryContainer = BlueAccent.copy(alpha = 0.2f),
    onSecondaryContainer = BlueLight,

    // Tertiary colors
    tertiary = SuccessLight,
    onTertiary = White,
    tertiaryContainer = CrowdLow.copy(alpha = 0.2f),
    onTertiaryContainer = SuccessLight,

    // Background & Surface
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = SurfaceDarkElevated,
    onSurfaceVariant = TextSecondaryDark,
    surfaceTint = OrangeSecondary,

    // Error colors
    error = ErrorLight,
    onError = White,
    errorContainer = Error.copy(alpha = 0.2f),
    onErrorContainer = ErrorLight,

    // Outline & Dividers
    outline = BorderDark,
    outlineVariant = GrayDark,

    // Inverse colors
    inverseSurface = BackgroundWhite,
    inverseOnSurface = TextPrimary,
    inversePrimary = OrangeDark,

    // Scrim
    scrim = Black.copy(alpha = 0.5f)
)

// =====================================================
// THEME COMPOSABLE
// =====================================================

/**
 * TempleTrip app theme with Material 3 design.
 * Provides consistent theming across the app including:
 * - Color scheme (light/dark)
 * - Typography (Inter font family)
 * - Shapes
 * - Custom dimensions
 *
 * @param darkTheme Whether to use dark theme, defaults to system preference
 * @param dynamicColor Whether to use dynamic colors (Android 12+), defaults to false
 * @param content The composable content to theme
 */
@Composable
fun TempleTripTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    // Determine color scheme
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Configure status bar appearance
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? android.app.Activity)?.window
            window?.let {
                // Status bar color matches theme
                val statusBarColor = if (darkTheme) BackgroundDark else BackgroundWhite
                it.statusBarColor = statusBarColor.toArgb()

                // Navigation bar color
                it.navigationBarColor = if (darkTheme) {
                    BackgroundDark.toArgb()
                } else {
                    BackgroundWhite.toArgb()
                }

                // Status bar icons (light/dark)
                val insetsController = WindowCompat.getInsetsController(it, view)
                insetsController.isAppearanceLightStatusBars = !darkTheme
                insetsController.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    // Provide custom composition locals
    CompositionLocalProvider(
        LocalDimensions provides DefaultDimensions,
        LocalAppShapes provides DefaultAppShapes
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content
        )
    }
}

// =====================================================
// THEME UTILITIES
// =====================================================

/**
 * Check if current theme is dark
 */
val MaterialTheme.isDark: Boolean
    @Composable
    @androidx.compose.runtime.ReadOnlyComposable
    get() = colorScheme.background == BackgroundDark

/**
 * Access app dimensions from theme
 */
val MaterialTheme.dimens: Dimensions
    @Composable
    @androidx.compose.runtime.ReadOnlyComposable
    get() = LocalDimensions.current

/**
 * Access app shapes from theme
 */
val MaterialTheme.appShapes: AppShapes
    @Composable
    @androidx.compose.runtime.ReadOnlyComposable
    get() = LocalAppShapes.current
