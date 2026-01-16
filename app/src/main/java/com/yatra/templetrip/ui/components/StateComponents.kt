package com.yatra.templetrip.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.SignalWifiOff
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.yatra.templetrip.ui.theme.Error
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.TextSecondary
import com.yatra.templetrip.ui.theme.Warning

/**
 * Empty state type for predefined styles
 */
enum class EmptyStateType {
    NO_DATA,
    NO_SEARCH_RESULTS,
    NO_FAVORITES,
    NO_PLANS,
    NO_VISITS,
    CUSTOM
}

/**
 * Get default icon for empty state type
 */
private fun EmptyStateType.defaultIcon(): ImageVector {
    return when (this) {
        EmptyStateType.NO_DATA -> Icons.Default.Inbox
        EmptyStateType.NO_SEARCH_RESULTS -> Icons.Default.SearchOff
        EmptyStateType.NO_FAVORITES -> Icons.Default.Inbox
        EmptyStateType.NO_PLANS -> Icons.Default.Inbox
        EmptyStateType.NO_VISITS -> Icons.Default.Inbox
        EmptyStateType.CUSTOM -> Icons.Default.Inbox
    }
}

/**
 * Get default title for empty state type
 */
private fun EmptyStateType.defaultTitle(): String {
    return when (this) {
        EmptyStateType.NO_DATA -> "No data available"
        EmptyStateType.NO_SEARCH_RESULTS -> "No results found"
        EmptyStateType.NO_FAVORITES -> "No favorites yet"
        EmptyStateType.NO_PLANS -> "No plans created"
        EmptyStateType.NO_VISITS -> "No visits recorded"
        EmptyStateType.CUSTOM -> "Nothing here"
    }
}

/**
 * Get default message for empty state type
 */
private fun EmptyStateType.defaultMessage(): String {
    return when (this) {
        EmptyStateType.NO_DATA -> "Check back later for updates"
        EmptyStateType.NO_SEARCH_RESULTS -> "Try adjusting your search terms"
        EmptyStateType.NO_FAVORITES -> "Start adding temples to your favorites"
        EmptyStateType.NO_PLANS -> "Create a plan to start your pilgrimage"
        EmptyStateType.NO_VISITS -> "Your temple visits will appear here"
        EmptyStateType.CUSTOM -> ""
    }
}

/**
 * Empty state component for when there's no data to display.
 * Provides consistent empty state styling across the app.
 *
 * @param type The type of empty state (provides default icon/title/message)
 * @param modifier Modifier to apply
 * @param icon Optional custom icon
 * @param title Optional custom title (overrides type default)
 * @param message Optional custom message (overrides type default)
 * @param iconSize Size of the icon
 * @param iconTint Color of the icon
 * @param actionLabel Optional action button label
 * @param onAction Optional action callback
 */
@Composable
fun EmptyState(
    type: EmptyStateType = EmptyStateType.NO_DATA,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    title: String? = null,
    message: String? = null,
    iconSize: Dp = 64.dp,
    iconTint: Color = TextSecondary,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    val displayIcon = icon ?: type.defaultIcon()
    val displayTitle = title ?: type.defaultTitle()
    val displayMessage = message ?: type.defaultMessage()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = displayIcon,
                contentDescription = null,
                modifier = Modifier.size(iconSize),
                tint = iconTint
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = displayTitle,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            if (displayMessage.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = displayMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
            }

            if (actionLabel != null && onAction != null) {
                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onAction,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OrangePrimary
                    )
                ) {
                    Text(text = actionLabel)
                }
            }
        }
    }
}

/**
 * Error state type for predefined styles
 */
enum class ErrorStateType {
    NETWORK,
    SERVER,
    GENERIC,
    PERMISSION,
    CUSTOM
}

/**
 * Get default icon for error state type
 */
private fun ErrorStateType.defaultIcon(): ImageVector {
    return when (this) {
        ErrorStateType.NETWORK -> Icons.Default.SignalWifiOff
        ErrorStateType.SERVER -> Icons.Default.Error
        ErrorStateType.GENERIC -> Icons.Default.Warning
        ErrorStateType.PERMISSION -> Icons.Default.Warning
        ErrorStateType.CUSTOM -> Icons.Default.Error
    }
}

/**
 * Get default title for error state type
 */
private fun ErrorStateType.defaultTitle(): String {
    return when (this) {
        ErrorStateType.NETWORK -> "No connection"
        ErrorStateType.SERVER -> "Server error"
        ErrorStateType.GENERIC -> "Something went wrong"
        ErrorStateType.PERMISSION -> "Permission required"
        ErrorStateType.CUSTOM -> "Error"
    }
}

/**
 * Get default message for error state type
 */
private fun ErrorStateType.defaultMessage(): String {
    return when (this) {
        ErrorStateType.NETWORK -> "Please check your internet connection and try again"
        ErrorStateType.SERVER -> "We're having trouble connecting to our servers. Please try again later"
        ErrorStateType.GENERIC -> "An unexpected error occurred. Please try again"
        ErrorStateType.PERMISSION -> "This feature requires additional permissions"
        ErrorStateType.CUSTOM -> ""
    }
}

/**
 * Get default icon color for error state type
 */
private fun ErrorStateType.iconColor(): Color {
    return when (this) {
        ErrorStateType.NETWORK -> TextSecondary
        ErrorStateType.SERVER -> Error
        ErrorStateType.GENERIC -> Warning
        ErrorStateType.PERMISSION -> Warning
        ErrorStateType.CUSTOM -> Error
    }
}

/**
 * Error state component for when something goes wrong.
 * Provides consistent error styling across the app.
 *
 * @param type The type of error (provides default icon/title/message)
 * @param modifier Modifier to apply
 * @param icon Optional custom icon
 * @param title Optional custom title (overrides type default)
 * @param message Optional custom message (overrides type default)
 * @param iconSize Size of the icon
 * @param iconTint Color of the icon
 * @param retryLabel Label for retry button
 * @param onRetry Callback when retry is pressed
 * @param secondaryActionLabel Optional secondary action label
 * @param onSecondaryAction Optional secondary action callback
 */
@Composable
fun ErrorState(
    type: ErrorStateType = ErrorStateType.GENERIC,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    title: String? = null,
    message: String? = null,
    iconSize: Dp = 64.dp,
    iconTint: Color? = null,
    retryLabel: String = "Try Again",
    onRetry: (() -> Unit)? = null,
    secondaryActionLabel: String? = null,
    onSecondaryAction: (() -> Unit)? = null
) {
    val displayIcon = icon ?: type.defaultIcon()
    val displayTitle = title ?: type.defaultTitle()
    val displayMessage = message ?: type.defaultMessage()
    val displayIconTint = iconTint ?: type.iconColor()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = displayIcon,
                contentDescription = null,
                modifier = Modifier.size(iconSize),
                tint = displayIconTint
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = displayTitle,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            if (displayMessage.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = displayMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
            }

            if (onRetry != null) {
                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onRetry,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OrangePrimary
                    )
                ) {
                    Text(text = retryLabel)
                }
            }

            if (secondaryActionLabel != null && onSecondaryAction != null) {
                Spacer(modifier = Modifier.height(8.dp))

                TextButton(onClick = onSecondaryAction) {
                    Text(
                        text = secondaryActionLabel,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

/**
 * Inline error message component.
 * For smaller error displays within content areas.
 *
 * @param message Error message to display
 * @param modifier Modifier to apply
 * @param onRetry Optional retry callback
 */
@Composable
fun InlineError(
    message: String,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = Error,
            textAlign = TextAlign.Center
        )

        if (onRetry != null) {
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onRetry,
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = OrangePrimary
                )
            ) {
                Text("Retry")
            }
        }
    }
}
