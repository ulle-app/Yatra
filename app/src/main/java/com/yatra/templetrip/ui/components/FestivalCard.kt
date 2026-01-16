package com.yatra.templetrip.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yatra.templetrip.data.model.Festival
import com.yatra.templetrip.ui.theme.CrowdHigh
import com.yatra.templetrip.ui.theme.CrowdHighSurface
import com.yatra.templetrip.ui.theme.CrowdLow
import com.yatra.templetrip.ui.theme.CrowdLowSurface
import com.yatra.templetrip.ui.theme.CrowdMedium
import com.yatra.templetrip.ui.theme.CrowdMediumSurface
import com.yatra.templetrip.ui.theme.DefaultAppShapes
import com.yatra.templetrip.ui.theme.Dimens
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.OrangeSurface
import com.yatra.templetrip.ui.theme.SurfaceWhite
import com.yatra.templetrip.ui.theme.TextPrimary
import com.yatra.templetrip.ui.theme.TextSecondary
import com.yatra.templetrip.ui.theme.White
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

/**
 * Festival impact level
 */
enum class FestivalImpact(val displayName: String, val color: Color, val surfaceColor: Color) {
    LOW("Low Impact", CrowdLow, CrowdLowSurface),
    MEDIUM("Medium Impact", CrowdMedium, CrowdMediumSurface),
    HIGH("High Impact", CrowdHigh, CrowdHighSurface);

    companion object {
        fun fromMultiplier(multiplier: Double): FestivalImpact {
            return when {
                multiplier < 1.5 -> LOW
                multiplier < 2.5 -> MEDIUM
                else -> HIGH
            }
        }
    }
}

/**
 * Festival card component matching TirthaYatra web app design.
 *
 * @param festival Festival data to display
 * @param onClick Click handler
 * @param modifier Modifier to apply
 */
@Composable
fun FestivalCard(
    festival: Festival,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val impact = FestivalImpact.fromMultiplier(festival.crowdMultiplier)
    val daysUntil = calculateDaysUntil(festival.startDate)

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = DefaultAppShapes.card,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.current.spacingLg),
            horizontalArrangement = Arrangement.spacedBy(Dimens.current.spacingLg)
        ) {
            // Date badge
            DateBadge(
                date = festival.startDate,
                modifier = Modifier.align(Alignment.Top)
            )

            // Festival info
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(Dimens.current.spacingXs)
            ) {
                // Festival name
                Text(
                    text = festival.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )

                // Festival description if available
                festival.description?.let { desc ->
                    Text(
                        text = desc,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        maxLines = 2
                    )
                }

                Spacer(modifier = Modifier.height(Dimens.current.spacingXs))

                // Impact and days badges row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(Dimens.current.spacingSm)
                ) {
                    // Impact badge
                    ImpactBadge(impact = impact)

                    // Days until badge
                    if (daysUntil >= 0) {
                        DaysUntilBadge(days = daysUntil)
                    }
                }

                // Crowd multiplier
                Row(
                    modifier = Modifier.padding(top = Dimens.current.spacingXs),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.TrendingUp,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = impact.color
                    )
                    Text(
                        text = "${festival.crowdMultiplier}x crowd expected",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

/**
 * Date badge showing day and month.
 */
@Composable
fun DateBadge(
    date: String,
    modifier: Modifier = Modifier
) {
    val parsedDate = try {
        LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE)
    } catch (e: Exception) {
        LocalDate.now()
    }

    Surface(
        modifier = modifier.size(56.dp),
        shape = RoundedCornerShape(12.dp),
        color = OrangeSurface
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = parsedDate.dayOfMonth.toString(),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = OrangePrimary
            )
            Text(
                text = parsedDate.month.name.take(3),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = OrangePrimary
            )
        }
    }
}

/**
 * Impact badge showing festival impact level.
 */
@Composable
fun ImpactBadge(
    impact: FestivalImpact,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = impact.surfaceColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Default.People,
                contentDescription = null,
                modifier = Modifier.size(12.dp),
                tint = impact.color
            )
            Text(
                text = impact.displayName,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = impact.color
            )
        }
    }
}

/**
 * Days until badge showing countdown.
 */
@Composable
fun DaysUntilBadge(
    days: Long,
    modifier: Modifier = Modifier
) {
    val text = when {
        days == 0L -> "Today"
        days == 1L -> "Tomorrow"
        days < 7 -> "$days days"
        days < 30 -> "${days / 7} weeks"
        else -> "${days / 30} months"
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = OrangeSurface
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = null,
                modifier = Modifier.size(12.dp),
                tint = OrangePrimary
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = OrangePrimary
            )
        }
    }
}

/**
 * Calculate days until a date.
 */
private fun calculateDaysUntil(dateString: String): Long {
    return try {
        val date = LocalDate.parse(dateString, DateTimeFormatter.ISO_LOCAL_DATE)
        ChronoUnit.DAYS.between(LocalDate.now(), date)
    } catch (e: Exception) {
        -1L
    }
}

/**
 * Compact festival list item.
 */
@Composable
fun FestivalListItem(
    festival: Festival,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val impact = FestivalImpact.fromMultiplier(festival.crowdMultiplier)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(Dimens.current.spacingLg),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = festival.name,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
            Text(
                text = formatDate(festival.startDate),
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }

        ImpactBadge(impact = impact)
    }
}

/**
 * Format date string for display.
 */
private fun formatDate(dateString: String): String {
    return try {
        val date = LocalDate.parse(dateString, DateTimeFormatter.ISO_LOCAL_DATE)
        date.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"))
    } catch (e: Exception) {
        dateString
    }
}
