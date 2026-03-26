package com.example.weatherapp.presentation.ui.common.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.weatherapp.R
import com.example.weatherapp.presentation.theme.LocalThemeMaterialTokens
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.utils.IconMapper
import com.example.weatherapp.presentation.ui.common.utils.UnitConverter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityCard(
    cityName: String,
    temperature: Double?,
    weatherCondition: String?,
    iconCode: String?,
    isCurrentLocation: Boolean = false,
    onDeleteClick: (() -> Unit)? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    temperatureUnit: UnitConverter.TemperatureUnit = UnitConverter.TemperatureUnit.Celsius
) {
    val materialTokens = LocalThemeMaterialTokens.current
    val cardShape = RoundedCornerShape(24.dp)
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(
                width = 1.dp,
                color = materialTokens.cityCardBorderColor,
                shape = cardShape
            ),
        shape = cardShape,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = materialTokens.cityCardContainerColor,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isCurrentLocation) Icons.Filled.LocationOn else Icons.Filled.Place,
                    contentDescription = if (isCurrentLocation) {
                        stringResource(R.string.current_city)
                    } else {
                        stringResource(R.string.city)
                    },
                    modifier = Modifier.size(24.dp),
                    tint = if (isCurrentLocation) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = cityName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = weatherCondition ?: stringResource(R.string.tap_to_view_weather),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (temperature != null) {
                    Text(
                        text = UnitConverter.formatTemperature(temperature, temperatureUnit, 0),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }

                if (iconCode != null) {
                    Icon(
                        imageVector = IconMapper.getWeatherIcon(iconCode),
                        contentDescription = weatherCondition ?: stringResource(R.string.nav_current_weather),
                        modifier = Modifier.size(32.dp),
                        tint = Color(IconMapper.getWeatherIconTint(iconCode))
                    )
                }

                if (onDeleteClick != null) {
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(onClick = onDeleteClick, modifier = Modifier.size(24.dp)) {
                        Icon(
                            imageVector = Icons.Filled.Delete,
                            contentDescription = stringResource(R.string.delete_city),
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityCardPlaceholder(
    cityName: String,
    isCurrentLocation: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val materialTokens = LocalThemeMaterialTokens.current
    val cardShape = RoundedCornerShape(24.dp)
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(
                width = 1.dp,
                color = materialTokens.cityCardBorderColor,
                shape = cardShape
            ),
        shape = cardShape,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = materialTokens.cityCardContainerColor,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isCurrentLocation) Icons.Filled.LocationOn else Icons.Filled.Place,
                    contentDescription = if (isCurrentLocation) {
                        stringResource(R.string.current_city)
                    } else {
                        stringResource(R.string.city)
                    },
                    modifier = Modifier.size(24.dp),
                    tint = if (isCurrentLocation) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = cityName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = stringResource(R.string.loading),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                strokeWidth = 2.dp
            )
        }
    }
}

@Preview
@Composable
private fun CityCardPreview() {
    WeatherAppTheme {
        Column {
            CityCard(
                cityName = "Beijing",
                temperature = 22.5,
                weatherCondition = "Sunny",
                iconCode = "100",
                isCurrentLocation = true,
                onClick = {}
            )
            Spacer(modifier = Modifier.height(8.dp))
            CityCardPlaceholder(
                cityName = "Shanghai",
                onClick = {}
            )
        }
    }
}
