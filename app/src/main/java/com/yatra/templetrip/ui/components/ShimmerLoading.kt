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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.yatra.templetrip.ui.theme.BackgroundGray

/**
 * Shimmer effect colors
 */
private val ShimmerColorShades = listOf(
    Color(0xFFE2E8F0),
    Color(0xFFF1F5F9),
    Color(0xFFE2E8F0)
)

/**
 * Creates a shimmer brush with animated gradient.
 *
 * @param showShimmer Whether to animate the shimmer
 * @param targetValue The target translation value
 */
@Composable
fun shimmerBrush(showShimmer: Boolean = true, targetValue: Float = 1000f): Brush {
    return if (showShimmer) {
        val shimmerColors = ShimmerColorShades

        val transition = rememberInfiniteTransition(label = "shimmer")
        val translateAnimation by transition.animateFloat(
            initialValue = 0f,
            targetValue = targetValue,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "shimmer_translate"
        )

        Brush.linearGradient(
            colors = shimmerColors,
            start = Offset.Zero,
            end = Offset(x = translateAnimation, y = translateAnimation)
        )
    } else {
        Brush.linearGradient(
            colors = listOf(BackgroundGray, BackgroundGray),
            start = Offset.Zero,
            end = Offset.Zero
        )
    }
}

/**
 * Generic shimmer placeholder box.
 *
 * @param modifier Modifier to apply
 * @param shape Shape of the shimmer box
 * @param width Width of the box (null for fillMaxWidth)
 * @param height Height of the box
 */
@Composable
fun ShimmerBox(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(8.dp),
    width: Dp? = null,
    height: Dp = 16.dp
) {
    Box(
        modifier = modifier
            .then(if (width != null) Modifier.width(width) else Modifier.fillMaxWidth())
            .height(height)
            .clip(shape)
            .background(shimmerBrush())
    )
}

/**
 * Shimmer placeholder for temple card.
 * Matches the temple card layout for skeleton loading.
 *
 * @param modifier Modifier to apply
 */
@Composable
fun TempleCardShimmer(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(shimmerBrush())
    ) {
        // Top badges
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Live indicator placeholder
            ShimmerBox(
                width = 60.dp,
                height = 24.dp,
                shape = RoundedCornerShape(12.dp)
            )

            // Temperature badge placeholder
            ShimmerBox(
                width = 50.dp,
                height = 24.dp,
                shape = RoundedCornerShape(12.dp)
            )
        }

        // Bottom content
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Title placeholder
            ShimmerBox(
                width = 180.dp,
                height = 24.dp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Location placeholder
            ShimmerBox(
                width = 120.dp,
                height = 16.dp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Stats row
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ShimmerBox(
                    modifier = Modifier.weight(1f),
                    height = 56.dp,
                    shape = RoundedCornerShape(12.dp)
                )
                ShimmerBox(
                    modifier = Modifier.weight(1f),
                    height = 56.dp,
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }
    }

    // Footer row placeholder
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        ShimmerBox(width = 80.dp, height = 16.dp)
        ShimmerBox(width = 70.dp, height = 16.dp)
    }
}

/**
 * Shimmer placeholder for list items.
 *
 * @param modifier Modifier to apply
 * @param imageSize Size of the image placeholder
 * @param lines Number of text lines to show
 */
@Composable
fun ListItemShimmer(
    modifier: Modifier = Modifier,
    imageSize: Dp = 56.dp,
    lines: Int = 2
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Image placeholder
        ShimmerBox(
            width = imageSize,
            height = imageSize,
            shape = RoundedCornerShape(12.dp)
        )

        // Text placeholders
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ShimmerBox(height = 18.dp)

            repeat(lines - 1) {
                ShimmerBox(
                    height = 14.dp,
                    modifier = Modifier.fillMaxWidth(0.7f)
                )
            }
        }
    }
}

/**
 * Shimmer placeholder for avatar.
 *
 * @param modifier Modifier to apply
 * @param size Size of the avatar
 */
@Composable
fun AvatarShimmer(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp
) {
    ShimmerBox(
        modifier = modifier,
        width = size,
        height = size,
        shape = CircleShape
    )
}

/**
 * Shimmer placeholder for text paragraph.
 *
 * @param modifier Modifier to apply
 * @param lines Number of lines
 */
@Composable
fun TextShimmer(
    modifier: Modifier = Modifier,
    lines: Int = 3
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(lines) { index ->
            ShimmerBox(
                height = 14.dp,
                modifier = Modifier.fillMaxWidth(
                    if (index == lines - 1) 0.6f else 1f
                )
            )
        }
    }
}

/**
 * Grid of shimmer temple cards.
 *
 * @param count Number of shimmer cards to show
 * @param modifier Modifier to apply
 */
@Composable
fun TempleGridShimmer(
    count: Int = 4,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        repeat(count) {
            TempleCardShimmer()
        }
    }
}
