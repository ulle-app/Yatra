package com.yatra.templetrip.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Route
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yatra.templetrip.ui.theme.BackgroundGray
import com.yatra.templetrip.ui.theme.BlueAccent
import com.yatra.templetrip.ui.theme.BlueSurface
import com.yatra.templetrip.ui.theme.CrowdLow
import com.yatra.templetrip.ui.theme.CrowdLowSurface
import com.yatra.templetrip.ui.theme.DefaultAppShapes
import com.yatra.templetrip.ui.theme.Dimens
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.OrangeSurface
import com.yatra.templetrip.ui.theme.SurfaceWhite
import com.yatra.templetrip.ui.theme.TextPrimary
import com.yatra.templetrip.ui.theme.TextSecondary
import com.yatra.templetrip.ui.theme.AppTextStyles

/**
 * Stat card for displaying metrics.
 * Used in plan screens, profile, etc.
 *
 * @param value The stat value to display
 * @param label The label for the stat
 * @param icon The icon to display
 * @param modifier Modifier to apply
 * @param iconTint Icon color
 * @param iconBackgroundColor Icon background color
 */
@Composable
fun StatCard(
    value: String,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    iconTint: Color = OrangePrimary,
    iconBackgroundColor: Color = OrangeSurface
) {
    Card(
        modifier = modifier,
        shape = DefaultAppShapes.card,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.current.spacingLg),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Icon in circle
            Surface(
                shape = DefaultAppShapes.full,
                color = iconBackgroundColor,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(12.dp)
                        .size(24.dp),
                    tint = iconTint
                )
            }

            Spacer(modifier = Modifier.height(Dimens.current.spacingMd))

            // Value
            Text(
                text = value,
                style = AppTextStyles.statValue,
                color = TextPrimary
            )

            // Label
            Text(
                text = label,
                style = AppTextStyles.statLabel,
                color = TextSecondary
            )
        }
    }
}

/**
 * Horizontal stat card with icon on the side.
 *
 * @param value The stat value
 * @param label The stat label
 * @param icon The icon
 * @param modifier Modifier to apply
 * @param iconTint Icon color
 */
@Composable
fun StatCardHorizontal(
    value: String,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    iconTint: Color = OrangePrimary
) {
    Surface(
        modifier = modifier,
        shape = DefaultAppShapes.card,
        color = BackgroundGray
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.current.spacingLg),
            horizontalArrangement = Arrangement.spacedBy(Dimens.current.spacingMd),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(28.dp),
                tint = iconTint
            )

            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
    }
}

/**
 * Plan summary stats row.
 * Shows places, distance, and days.
 *
 * @param placesCount Number of places
 * @param distance Total distance
 * @param daysCount Number of days
 * @param modifier Modifier to apply
 */
@Composable
fun PlanStatsRow(
    placesCount: Int,
    distance: String,
    daysCount: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Dimens.current.spacingMd)
    ) {
        StatCard(
            value = placesCount.toString(),
            label = "Places",
            icon = Icons.Default.Place,
            modifier = Modifier.weight(1f),
            iconTint = OrangePrimary,
            iconBackgroundColor = OrangeSurface
        )

        StatCard(
            value = distance,
            label = "Distance",
            icon = Icons.Default.Route,
            modifier = Modifier.weight(1f),
            iconTint = BlueAccent,
            iconBackgroundColor = BlueSurface
        )

        StatCard(
            value = daysCount.toString(),
            label = "Days",
            icon = Icons.Default.Event,
            modifier = Modifier.weight(1f),
            iconTint = CrowdLow,
            iconBackgroundColor = CrowdLowSurface
        )
    }
}

/**
 * Small inline stat display.
 *
 * @param value The stat value
 * @param label The stat label
 * @param icon Optional icon
 * @param modifier Modifier to apply
 */
@Composable
fun InlineStat(
    value: String,
    label: String,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = TextSecondary
            )
        }

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )

        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
    }
}
