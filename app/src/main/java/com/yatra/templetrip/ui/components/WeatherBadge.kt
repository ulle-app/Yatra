package com.yatra.templetrip.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yatra.templetrip.ui.theme.BlueAccent
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.TextPrimary

/**
 * Weather condition types with associated icons
 */
enum class WeatherCondition(val icon: ImageVector, val iconColor: Color) {
    SUNNY(Icons.Default.WbSunny, Color(0xFFFFA726)),
    CLOUDY(Icons.Default.Cloud, Color(0xFF78909C)),
    RAINY(Icons.Default.WaterDrop, Color(0xFF42A5F5)),
    HOT(Icons.Default.Thermostat, Color(0xFFEF5350)),
    COLD(Icons.Default.Thermostat, Color(0xFF42A5F5))
}

/**
 * Temperature unit for display
 */
enum class TemperatureUnit(val symbol: String) {
    CELSIUS("C"),
    FAHRENHEIT("F")
}

/**
 * Weather badge showing temperature with glassmorphic styling.
 * Matches the weather badge style from TirthaYatra web app.
 *
 * @param temperature The temperature value
 * @param unit The temperature unit (default Celsius)
 * @param condition Optional weather condition for icon
 * @param modifier Modifier to apply
 */
@Composable
fun WeatherBadge(
    temperature: Int,
    unit: TemperatureUnit = TemperatureUnit.CELSIUS,
    condition: WeatherCondition? = null,
    modifier: Modifier = Modifier
) {
    GlassBadge(
        modifier = modifier,
        style = GlassStyle.Standard
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Weather icon (thermostat or condition-based)
            val iconToShow = condition?.icon ?: Icons.Default.Thermostat
            val iconColor = condition?.iconColor ?: OrangePrimary

            Icon(
                imageVector = iconToShow,
                contentDescription = "Temperature",
                modifier = Modifier.size(14.dp),
                tint = iconColor
            )

            // Temperature text
            Text(
                text = "$temperature°${unit.symbol}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
        }
    }
}

/**
 * Compact temperature display without glassmorphism.
 * Used in lists or when badge styling is not needed.
 *
 * @param temperature The temperature value
 * @param unit The temperature unit
 * @param modifier Modifier to apply
 */
@Composable
fun TemperatureText(
    temperature: Int,
    unit: TemperatureUnit = TemperatureUnit.CELSIUS,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Thermostat,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = OrangePrimary
        )
        Text(
            text = "$temperature°${unit.symbol}",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = TextPrimary
        )
    }
}

/**
 * Weather info card showing temperature and condition.
 * Used in detail screens for expanded weather information.
 *
 * @param temperature The temperature value
 * @param unit The temperature unit
 * @param condition The weather condition
 * @param humidity Optional humidity percentage
 * @param modifier Modifier to apply
 */
@Composable
fun WeatherInfoCard(
    temperature: Int,
    unit: TemperatureUnit = TemperatureUnit.CELSIUS,
    condition: WeatherCondition = WeatherCondition.SUNNY,
    humidity: Int? = null,
    modifier: Modifier = Modifier
) {
    GlassStatBox(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = condition.icon,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = condition.iconColor
            )

            androidx.compose.foundation.layout.Column {
                Text(
                    text = "$temperature°${unit.symbol}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                if (humidity != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.WaterDrop,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = BlueAccent
                        )
                        Text(
                            text = "$humidity%",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
