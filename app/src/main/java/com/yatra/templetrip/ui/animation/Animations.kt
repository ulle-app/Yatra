package com.yatra.templetrip.ui.animation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.navigation.NavBackStackEntry

/**
 * Animation duration constants matching the design system
 */
object AnimationDurations {
    const val FAST = 150
    const val MEDIUM = 300
    const val SLOW = 450
    const val ENTER = 400
    const val EXIT = 200
}

/**
 * Standard spring animation specs
 */
object AnimationSpecs {
    val standardSpring = spring<Float>(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessMedium
    )

    val gentleSpring = spring<Float>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessLow
    )

    val bouncySpring = spring<Float>(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness = Spring.StiffnessLow
    )
}

// =====================================================
// SCREEN TRANSITIONS
// =====================================================

/**
 * Fade in transition for screens
 */
fun fadeInScreen(): EnterTransition {
    return fadeIn(
        animationSpec = tween(
            durationMillis = AnimationDurations.MEDIUM,
            easing = FastOutSlowInEasing
        )
    )
}

/**
 * Fade out transition for screens
 */
fun fadeOutScreen(): ExitTransition {
    return fadeOut(
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT,
            easing = FastOutSlowInEasing
        )
    )
}

/**
 * Slide in from right transition
 */
fun slideInFromRight(): EnterTransition {
    return slideInHorizontally(
        initialOffsetX = { fullWidth -> fullWidth },
        animationSpec = tween(
            durationMillis = AnimationDurations.ENTER,
            easing = FastOutSlowInEasing
        )
    ) + fadeIn(
        animationSpec = tween(
            durationMillis = AnimationDurations.MEDIUM,
            easing = FastOutSlowInEasing
        )
    )
}

/**
 * Slide out to left transition
 */
fun slideOutToLeft(): ExitTransition {
    return slideOutHorizontally(
        targetOffsetX = { fullWidth -> -fullWidth / 4 },
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT,
            easing = FastOutSlowInEasing
        )
    ) + fadeOut(
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT,
            easing = FastOutSlowInEasing
        )
    )
}

/**
 * Slide in from left transition (for back navigation)
 */
fun slideInFromLeft(): EnterTransition {
    return slideInHorizontally(
        initialOffsetX = { fullWidth -> -fullWidth / 4 },
        animationSpec = tween(
            durationMillis = AnimationDurations.ENTER,
            easing = FastOutSlowInEasing
        )
    ) + fadeIn(
        animationSpec = tween(
            durationMillis = AnimationDurations.MEDIUM,
            easing = FastOutSlowInEasing
        )
    )
}

/**
 * Slide out to right transition (for back navigation)
 */
fun slideOutToRight(): ExitTransition {
    return slideOutHorizontally(
        targetOffsetX = { fullWidth -> fullWidth },
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT,
            easing = FastOutSlowInEasing
        )
    ) + fadeOut(
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT,
            easing = FastOutSlowInEasing
        )
    )
}

/**
 * Slide up from bottom (for modals/sheets)
 */
fun slideInFromBottom(): EnterTransition {
    return slideInVertically(
        initialOffsetY = { fullHeight -> fullHeight },
        animationSpec = tween(
            durationMillis = AnimationDurations.ENTER,
            easing = LinearOutSlowInEasing
        )
    ) + fadeIn(
        animationSpec = tween(
            durationMillis = AnimationDurations.MEDIUM
        )
    )
}

/**
 * Slide down to bottom (for modals/sheets)
 */
fun slideOutToBottom(): ExitTransition {
    return slideOutVertically(
        targetOffsetY = { fullHeight -> fullHeight },
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT,
            easing = FastOutSlowInEasing
        )
    ) + fadeOut(
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT
        )
    )
}

/**
 * Scale in transition (for dialogs)
 */
fun scaleInDialog(): EnterTransition {
    return scaleIn(
        initialScale = 0.9f,
        animationSpec = tween(
            durationMillis = AnimationDurations.MEDIUM,
            easing = FastOutSlowInEasing
        )
    ) + fadeIn(
        animationSpec = tween(
            durationMillis = AnimationDurations.MEDIUM
        )
    )
}

/**
 * Scale out transition (for dialogs)
 */
fun scaleOutDialog(): ExitTransition {
    return scaleOut(
        targetScale = 0.9f,
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT,
            easing = FastOutSlowInEasing
        )
    ) + fadeOut(
        animationSpec = tween(
            durationMillis = AnimationDurations.EXIT
        )
    )
}

// =====================================================
// MODIFIER EXTENSIONS
// =====================================================

/**
 * Adds press scale effect to a composable.
 * When pressed, the element scales down slightly.
 *
 * @param pressScale The scale factor when pressed (default 0.95f)
 * @param enabled Whether the effect is enabled
 * @param onClick The click handler
 */
fun Modifier.pressScale(
    pressScale: Float = 0.95f,
    enabled: Boolean = true,
    onClick: () -> Unit
): Modifier = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) pressScale else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessHigh
        ),
        label = "press_scale"
    )

    this
        .scale(scale)
        .clickable(
            interactionSource = interactionSource,
            indication = null,
            enabled = enabled,
            onClick = onClick
        )
}

/**
 * Adds elevation effect to a composable when pressed.
 *
 * @param defaultElevation Default elevation
 * @param pressedElevation Elevation when pressed
 * @param onClick The click handler
 */
fun Modifier.pressElevation(
    defaultElevation: Float = 4f,
    pressedElevation: Float = 8f,
    onClick: () -> Unit
): Modifier = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val elevation by animateFloatAsState(
        targetValue = if (isPressed) pressedElevation else defaultElevation,
        animationSpec = tween(durationMillis = AnimationDurations.FAST),
        label = "press_elevation"
    )

    this
        .graphicsLayer(shadowElevation = elevation)
        .clickable(
            interactionSource = interactionSource,
            indication = null,
            onClick = onClick
        )
}

/**
 * Animates visibility with fade effect.
 *
 * @param visible Whether the content is visible
 */
@Composable
fun Modifier.animatedVisibility(visible: Boolean): Modifier {
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = AnimationDurations.MEDIUM),
        label = "visibility_alpha"
    )

    return this.graphicsLayer(alpha = alpha)
}

// =====================================================
// NAVIGATION TRANSITION HELPERS
// =====================================================

/**
 * Standard enter transition for forward navigation
 */
fun AnimatedContentTransitionScope<NavBackStackEntry>.standardEnterTransition(): EnterTransition {
    return slideInFromRight()
}

/**
 * Standard exit transition for forward navigation
 */
fun AnimatedContentTransitionScope<NavBackStackEntry>.standardExitTransition(): ExitTransition {
    return slideOutToLeft()
}

/**
 * Standard pop enter transition (back navigation)
 */
fun AnimatedContentTransitionScope<NavBackStackEntry>.standardPopEnterTransition(): EnterTransition {
    return slideInFromLeft()
}

/**
 * Standard pop exit transition (back navigation)
 */
fun AnimatedContentTransitionScope<NavBackStackEntry>.standardPopExitTransition(): ExitTransition {
    return slideOutToRight()
}

/**
 * Bottom sheet style enter transition
 */
fun AnimatedContentTransitionScope<NavBackStackEntry>.bottomSheetEnterTransition(): EnterTransition {
    return slideInFromBottom()
}

/**
 * Bottom sheet style exit transition
 */
fun AnimatedContentTransitionScope<NavBackStackEntry>.bottomSheetExitTransition(): ExitTransition {
    return slideOutToBottom()
}

// =====================================================
// ITEM ANIMATIONS
// =====================================================

/**
 * Staggered animation delay calculator.
 * For animating lists of items with staggered delays.
 *
 * @param index Item index
 * @param baseDelay Base delay between items
 * @param maxDelay Maximum total delay
 */
fun staggeredDelay(
    index: Int,
    baseDelay: Int = 50,
    maxDelay: Int = 500
): Int {
    return minOf(index * baseDelay, maxDelay)
}
