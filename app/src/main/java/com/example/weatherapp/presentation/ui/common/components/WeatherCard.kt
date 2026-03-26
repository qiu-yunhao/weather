package com.example.weatherapp.presentation.ui.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.theme.LocalThemeMaterialTokens
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.utils.IconMapper
import com.example.weatherapp.presentation.ui.common.utils.UnitConverter

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WeatherCard(
    cityName: String,
    temperature: Double,
    feelsLike: Double,
    weatherCondition: String,
    iconCode: String,
    humidity: Int,
    windSpeed: Double,
    windDirection: Int?,
    pressure: Double,
    updateTime: String,
    modifier: Modifier = Modifier,
    temperatureUnit: UnitConverter.TemperatureUnit = UnitConverter.TemperatureUnit.Celsius,
    onRefresh: (() -> Unit)? = null
) {
    val materialTokens = LocalThemeMaterialTokens.current
    val glassShape = RoundedCornerShape(32.dp)
    val gradient = Brush.linearGradient(
        colors = listOf(
            materialTokens.cardGradientStart,
            materialTokens.cardGradientMiddle,
            materialTokens.cardGradientEnd
        )
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = glassShape,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(gradient)
                .border(
                    width = 1.dp,
                    color = materialTokens.cardBorderColor,
                    shape = glassShape
                )
                .padding(22.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = cityName,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    GlassChip(label = updateTime)
                }

                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(materialTokens.chipColor)
                        .padding(14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = IconMapper.getWeatherIcon(iconCode),
                        contentDescription = weatherCondition,
                        modifier = Modifier.size(42.dp),
                        tint = Color(IconMapper.getWeatherIconTint(iconCode))
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = UnitConverter.formatTemperature(temperature, temperatureUnit, 0),
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = UnitConverter.formatFeelsLikeTemperature(feelsLike, temperatureUnit),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                GlassChip(label = weatherCondition, emphasized = true)
            }

            Spacer(modifier = Modifier.height(20.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                WeatherMetricPill(
                    label = stringResource(R.string.weather_metric_humidity),
                    value = UnitConverter.formatHumidity(humidity),
                    icon = Icons.Filled.WaterDrop
                )
                WeatherMetricPill(
                    label = stringResource(R.string.weather_metric_wind),
                    value = stringResource(
                        R.string.weather_metric_wind_value,
                        UnitConverter.formatWindSpeed(windSpeed),
                        UnitConverter.formatWindDirection(windDirection)
                    ),
                    icon = Icons.Filled.Air
                )
                WeatherMetricPill(
                    label = stringResource(R.string.weather_metric_pressure),
                    value = UnitConverter.formatPressure(pressure),
                    icon = Icons.Filled.Waves
                )
            }
        }
    }
}

@Composable
private fun GlassChip(
    label: String,
    emphasized: Boolean = false
) {
    val materialTokens = LocalThemeMaterialTokens.current
    val backgroundColor = if (emphasized) {
        materialTokens.chipEmphasisColor
    } else {
        materialTokens.chipColor
    }

    Text(
        text = label,
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(backgroundColor)
            .border(
                width = 1.dp,
                color = materialTokens.cardBorderColor.copy(alpha = 0.8f),
                shape = RoundedCornerShape(999.dp)
            )
            .padding(horizontal = 12.dp, vertical = 7.dp),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
private fun WeatherMetricPill(
    label: String,
    value: String,
    icon: ImageVector
) {
    val materialTokens = LocalThemeMaterialTokens.current
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(22.dp))
            .background(materialTokens.metricSurfaceColor)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(18.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Preview
@Composable
private fun WeatherCardPreview() {
    WeatherAppTheme {
        WeatherCard(
            cityName = "Beijing",
            temperature = 22.5,
            feelsLike = 23.0,
            weatherCondition = "Sunny",
            iconCode = "100",
            humidity = 65,
            windSpeed = 3.5,
            windDirection = 90,
            pressure = 1013.0,
            updateTime = "Updated just now"
        )
    }
}
