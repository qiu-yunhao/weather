package com.example.weatherapp.presentation.ui.weather.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocation
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrentWeatherScreen(
    viewModel: CurrentWeatherViewModel = hiltViewModel(),
    onNavigateToCitySearch: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val state by viewModel.state.collectAsState()
    
    LaunchedEffect(Unit) {
        // 如果还没有加载数据，尝试刷新
        if (state.currentCity != null && state.currentWeather == null && !state.isLoading) {
            viewModel.refreshWeather()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = state.currentCity?.name ?: "天气",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                actions = {
                    IconButton(onClick = { viewModel.refreshWeather() }) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = "刷新天气"
                        )
                    }
                    IconButton(onClick = onNavigateToCitySearch) {
                        Icon(
                            imageVector = Icons.Filled.AddLocation,
                            contentDescription = "添加城市"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.refreshWeather() },
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Refresh,
                    contentDescription = "刷新"
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (uiState) {
                is UiState.Loading -> {
                    LoadingIndicator()
                }
                
                is UiState.Success -> {
                    val weather = (uiState as UiState.Success).data
                    WeatherContent(
                        cityName = state.currentCity?.name ?: "",
                        weather = weather,
                        modifier = Modifier.fillMaxSize(),
                        onRefresh = { viewModel.refreshWeather() }
                    )
                }
                
                is UiState.Error -> {
                    val errorState = uiState as UiState.Error
                    ErrorScreen(
                        message = errorState.message,
                        retryAction = errorState.retryAction,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
            
            // 显示加载指示器（如果正在加载）
            if (state.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

@Composable
fun WeatherContent(
    cityName: String,
    weather: Weather.CurrentWeather,
    modifier: Modifier = Modifier,
    onRefresh: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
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
            modifier = Modifier.fillMaxWidth(),
            temperatureUnit = UnitConverter.TemperatureUnit.Celsius,
            onRefresh = onRefresh
        )
        
        // 未来可以添加更多天气信息，如预报、空气质量等
        // 目前先显示占位符
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "更多天气信息",
                style = MaterialTheme.typography.titleMedium
            )
            
            Text(
                text = "7天预报、空气质量、生活指数等功能将在后续版本中添加",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
            )
        }
    }
}

// @Preview
@Composable
fun CurrentWeatherScreenPreview() {
    WeatherAppTheme {
        CurrentWeatherScreen()
    }
}

// @Preview
@Composable
fun WeatherContentPreview() {
    WeatherAppTheme {
        WeatherContent(
            cityName = "北京市",
            weather = Weather.CurrentWeather(
                cityId = "101010100",
                temperature = 22.5,
                feelsLike = 23.0,
                humidity = 65,
                windSpeed = 3.5,
                windDirection = 90,
                pressure = 1013.0,
                visibility = 10000,
                cloudCover = 20,
                weatherCondition = "晴朗",
                iconCode = "100",
                sunrise = System.currentTimeMillis() - 3600000,
                sunset = System.currentTimeMillis() + 3600000,
                moonrise = null,
                moonset = null,
                uvIndex = 5,
                airQualityIndex = 35,
                precipitation1h = 0.0,
                precipitation24h = 0.0,
                updateTime = "2025-03-25 14:30:00",
                windScale = ""
            )
        )
    }
}