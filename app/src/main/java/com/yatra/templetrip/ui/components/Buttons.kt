package com.yatra.templetrip.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.yatra.templetrip.ui.theme.DefaultAppShapes
import com.yatra.templetrip.ui.theme.OrangeDark
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.OrangeSecondary
import com.yatra.templetrip.ui.theme.PrimaryGradient
import com.yatra.templetrip.ui.theme.TextPrimary
import com.yatra.templetrip.ui.theme.TextSecondary
import com.yatra.templetrip.ui.theme.White

/**
 * Button size variants
 */
enum class ButtonSize {
    Small,
    Medium,
    Large
}

/**
 * Get height for button size
 */
private fun ButtonSize.height(): Dp {
    return when (this) {
        ButtonSize.Small -> 36.dp
        ButtonSize.Medium -> 44.dp
        ButtonSize.Large -> 52.dp
    }
}

/**
 * Get horizontal padding for button size
 */
private fun ButtonSize.horizontalPadding(): Dp {
    return when (this) {
        ButtonSize.Small -> 16.dp
        ButtonSize.Medium -> 24.dp
        ButtonSize.Large -> 32.dp
    }
}

/**
 * Primary filled button with orange background.
 * Main action button for the app.
 *
 * @param text Button text
 * @param onClick Click handler
 * @param modifier Modifier to apply
 * @param size Button size variant
 * @param enabled Whether the button is enabled
 * @param loading Whether to show loading state
 * @param icon Optional leading icon
 */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: ButtonSize = ButtonSize.Medium,
    enabled: Boolean = true,
    loading: Boolean = false,
    icon: ImageVector? = null
) {
    Button(
        onClick = { if (!loading) onClick() },
        modifier = modifier.height(size.height()),
        enabled = enabled && !loading,
        shape = DefaultAppShapes.button,
        colors = ButtonDefaults.buttonColors(
            containerColor = OrangePrimary,
            contentColor = White,
            disabledContainerColor = OrangePrimary.copy(alpha = 0.5f),
            disabledContentColor = White.copy(alpha = 0.7f)
        ),
        contentPadding = PaddingValues(horizontal = size.horizontalPadding())
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = White,
                strokeWidth = 2.dp
            )
        } else {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

/**
 * Gradient button with primary gradient background.
 * For special emphasis actions.
 *
 * @param text Button text
 * @param onClick Click handler
 * @param modifier Modifier to apply
 * @param enabled Whether the button is enabled
 * @param loading Whether to show loading state
 */
@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        label = "button_scale"
    )

    Box(
        modifier = modifier
            .scale(scale)
            .height(44.dp)
            .clip(DefaultAppShapes.button)
            .background(
                if (enabled) PrimaryGradient
                else Brush.horizontalGradient(
                    listOf(OrangePrimary.copy(alpha = 0.5f), OrangeSecondary.copy(alpha = 0.5f))
                )
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled && !loading,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = White,
                strokeWidth = 2.dp
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = White
            )
        }
    }
}

/**
 * Secondary outlined button.
 * For secondary actions.
 *
 * @param text Button text
 * @param onClick Click handler
 * @param modifier Modifier to apply
 * @param size Button size variant
 * @param enabled Whether the button is enabled
 * @param icon Optional leading icon
 */
@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: ButtonSize = ButtonSize.Medium,
    enabled: Boolean = true,
    icon: ImageVector? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(size.height()),
        enabled = enabled,
        shape = DefaultAppShapes.button,
        border = BorderStroke(
            width = 1.5.dp,
            color = if (enabled) OrangePrimary else OrangePrimary.copy(alpha = 0.5f)
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = OrangePrimary,
            disabledContentColor = OrangePrimary.copy(alpha = 0.5f)
        ),
        contentPadding = PaddingValues(horizontal = size.horizontalPadding())
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

/**
 * Ghost/text button for tertiary actions.
 *
 * @param text Button text
 * @param onClick Click handler
 * @param modifier Modifier to apply
 * @param enabled Whether the button is enabled
 * @param icon Optional leading icon
 * @param trailingIcon Optional trailing icon
 */
@Composable
fun GhostButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: ImageVector? = null,
    trailingIcon: ImageVector? = null
) {
    TextButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        colors = ButtonDefaults.textButtonColors(
            contentColor = OrangePrimary,
            disabledContentColor = OrangePrimary.copy(alpha = 0.5f)
        )
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium
        )
        if (trailingIcon != null) {
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = trailingIcon,
                contentDescription = null,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

/**
 * "Know More" button matching web app style.
 *
 * @param onClick Click handler
 * @param modifier Modifier to apply
 */
@Composable
fun KnowMoreButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GhostButton(
        text = "Know More",
        onClick = onClick,
        modifier = modifier,
        trailingIcon = Icons.Default.ArrowForward
    )
}

/**
 * Icon button with custom styling.
 *
 * @param icon The icon to display
 * @param onClick Click handler
 * @param modifier Modifier to apply
 * @param contentDescription Accessibility description
 * @param size Button size
 * @param containerColor Background color
 * @param contentColor Icon color
 * @param enabled Whether the button is enabled
 */
@Composable
fun AppIconButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    size: Dp = 48.dp,
    containerColor: Color = Color.Transparent,
    contentColor: Color = TextPrimary,
    enabled: Boolean = true
) {
    IconButton(
        onClick = onClick,
        modifier = modifier.size(size),
        enabled = enabled,
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContentColor = contentColor.copy(alpha = 0.5f)
        )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(24.dp)
        )
    }
}

/**
 * Filled icon button (like FAB but smaller).
 *
 * @param icon The icon to display
 * @param onClick Click handler
 * @param modifier Modifier to apply
 * @param contentDescription Accessibility description
 * @param size Button size
 */
@Composable
fun FilledIconButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    size: Dp = 40.dp
) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = OrangePrimary,
        onClick = onClick
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                modifier = Modifier.size(20.dp),
                tint = White
            )
        }
    }
}

/**
 * Extended FAB for chatbot.
 *
 * @param onClick Click handler
 * @param modifier Modifier to apply
 * @param expanded Whether to show text
 */
@Composable
fun ChatbotFab(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    expanded: Boolean = false
) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier,
        shape = if (expanded) RoundedCornerShape(16.dp) else CircleShape,
        containerColor = OrangePrimary,
        contentColor = White,
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 6.dp,
            pressedElevation = 8.dp
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = if (expanded) 16.dp else 0.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Chat,
                contentDescription = "Chat with Nandi"
            )
            if (expanded) {
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Ask Nandi",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

/**
 * Full width button for bottom actions.
 *
 * @param text Button text
 * @param onClick Click handler
 * @param modifier Modifier to apply
 * @param enabled Whether the button is enabled
 * @param loading Whether to show loading state
 */
@Composable
fun FullWidthButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false
) {
    PrimaryButton(
        text = text,
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        size = ButtonSize.Large,
        enabled = enabled,
        loading = loading
    )
}
