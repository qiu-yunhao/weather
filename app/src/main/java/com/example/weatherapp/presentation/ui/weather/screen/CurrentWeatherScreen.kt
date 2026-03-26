package com.example.weatherapp.presentation.ui.weather.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocation
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.R
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.components.ErrorScreen
import com.example.weatherapp.presentation.ui.common.components.LoadingIndicator
import com.example.weatherapp.presentation.ui.common.components.WeatherCard
import com.example.weatherapp.presentation.ui.common.utils.DateFormatter
import com.example.weatherapp.presentation.ui.common.utils.UnitConverter
import com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherViewModel

@Composable
fun CurrentWeatherScreen(
    viewModel: CurrentWeatherViewModel = hiltViewModel(),
    onNavigateToCitySearch: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val state by viewModel.state.collectAsState()
    val background = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f),
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f)
        )
    )

    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->
        CurrentWeatherPageContent(
            modifier = Modifier.padding(paddingValues),
            cityName = state.currentCity?.headlineName ?: "",
            uiState = uiState,
            isLoading = state.isLoading,
            onRefresh = viewModel::refreshWeather,
            onNavigateToCitySearch = onNavigateToCitySearch,
            background = background
        )
    }
}

@Composable
private fun CurrentWeatherPageContent(
    cityName: String,
    uiState: UiState<Weather.CurrentWeather>,
    isLoading: Boolean,
    onRefresh: () -> Unit,
    onNavigateToCitySearch: () -> Unit,
    background: Brush,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(background)
    ) {
        when (val currentState = uiState) {
            is UiState.Loading -> LoadingIndicator()
            is UiState.Success -> {
                WeatherContent(
                    cityName = cityName,
                    weather = currentState.data,
                    modifier = Modifier.fillMaxSize(),
                    onRefresh = onRefresh,
                    onNavigateToCitySearch = onNavigateToCitySearch
                )
            }

            is UiState.Error -> {
                ErrorScreen(
                    message = currentState.message,
                    retryAction = currentState.retryAction,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
fun WeatherContent(
    cityName: String,
    weather: Weather.CurrentWeather,
    modifier: Modifier = Modifier,
    onRefresh: () -> Unit = {},
    onNavigateToCitySearch: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        HomeHero(
            cityName = cityName,
            weather = weather,
            onRefresh = onRefresh,
            onNavigateToCitySearch = onNavigateToCitySearch
        )

        WeatherCard(
            cityName = cityName,
            temperature = weather.temperature,
            feelsLike = weather.feelsLike,
            weatherCondition = weather.weatherCondition,
            iconCode = weather.iconCode,
            humidity = weather.humidity,
            windSpeed = weather.windSpeed,
            windDirection = weather.windDirection,
            pressure = weather.pressure,
            updateTime = DateFormatter.formatUpdateTime(weather.timestamp),
            modifier = Modifier.fillMaxWidth()
        )

        TodayHighlights(weather = weather)
        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Composable
private fun HomeHero(
    cityName: String,
    weather: Weather.CurrentWeather,
    onRefresh: () -> Unit,
    onNavigateToCitySearch: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = cityName.ifBlank { stringResource(R.string.current_weather_fallback_city) },
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = stringResource(R.string.current_weather_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                HeroActionButton(
                    icon = Icons.Filled.Refresh,
                    contentDescription = stringResource(R.string.refresh),
                    onClick = onRefresh
                )
                HeroActionButton(
                    icon = Icons.Filled.AddLocation,
                    contentDescription = stringResource(R.string.add_city),
                    onClick = onNavigateToCitySearch
                )
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(36.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.42f),
            tonalElevation = 0.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp, vertical = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = UnitConverter.formatTemperature(weather.temperature, decimals = 0),
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = weather.weatherCondition,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(
                            R.string.weather_summary_line,
                            weather.humidity,
                            UnitConverter.formatWindSpeed(weather.windSpeed, decimals = 0)
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.10f))
                        .padding(18.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.WbSunny,
                        contentDescription = weather.weatherCondition,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.height(42.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.clip(CircleShape),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
        tonalElevation = 0.dp
    ) {
        IconButton(onClick = onClick) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun TodayHighlights(weather: Weather.CurrentWeather) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.today_highlights),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HighlightCard(
                modifier = Modifier.weight(1f),
                title = stringResource(R.string.highlight_uv_index),
                value = weather.uvIndex?.toString() ?: "--",
                caption = stringResource(R.string.highlight_uv_caption)
            )
            HighlightCard(
                modifier = Modifier.weight(1f),
                title = stringResource(R.string.highlight_air_quality),
                value = weather.airQualityIndex?.toString() ?: "--",
                caption = stringResource(R.string.highlight_air_caption)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HighlightCard(
                modifier = Modifier.weight(1f),
                title = stringResource(R.string.highlight_cloud_cover),
                value = weather.cloudCover?.let { "$it%" } ?: "--",
                caption = stringResource(R.string.highlight_cloud_caption)
            )
            HighlightCard(
                modifier = Modifier.weight(1f),
                title = stringResource(R.string.highlight_rain_1h),
                value = weather.precipitation1h?.let {
                    stringResource(R.string.millimeter_value, it.toString())
                } ?: "--",
                caption = stringResource(R.string.highlight_rain_caption)
            )
        }
    }
}

@Composable
private fun HighlightCard(
    title: String,
    value: String,
    caption: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.55f),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = caption,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview
@Composable
private fun WeatherContentPreview() {
    WeatherAppTheme {
        CurrentWeatherPageContent(
            cityName = "Beijing",
            uiState = UiState.Success(previewCurrentWeather()),
            isLoading = false,
            onRefresh = {},
            onNavigateToCitySearch = {},
            background = Brush.verticalGradient(
                colors = listOf(
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f),
                    MaterialTheme.colorScheme.background,
                    MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f)
                )
            )
        )
    }
}

private fun previewCurrentWeather() = Weather.CurrentWeather(
    cityId = "101010100",
    temperature = 22.5,
    feelsLike = 23.0,
    humidity = 65,
    windSpeed = 3.5,
    windDirection = 90,
    windScale = "",
    pressure = 1013.0,
    visibility = 10000,
    cloudCover = 20,
    weatherCondition = "Sunny",
    iconCode = "100",
    sunrise = System.currentTimeMillis() - 3_600_000,
    sunset = System.currentTimeMillis() + 3_600_000,
    moonrise = null,
    moonset = null,
    uvIndex = 5,
    airQualityIndex = 35,
    precipitation1h = 0.0,
    precipitation24h = 0.0,
    updateTime = "2026-03-25 14:30:00"
)
