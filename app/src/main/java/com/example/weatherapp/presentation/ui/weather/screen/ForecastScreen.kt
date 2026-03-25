package com.example.weatherapp.presentation.ui.weather.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.components.ErrorScreen
import com.example.weatherapp.presentation.ui.common.components.LoadingIndicator
import com.example.weatherapp.presentation.ui.common.utils.DateFormatter
import com.example.weatherapp.presentation.ui.common.utils.UnitConverter
import com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForecastScreen(
    viewModel: ForecastViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    val state by viewModel.state.collectAsState()
    
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabTitles = listOf("每日预报", "小时预报", "空气质量", "生活指数")
    
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        text = state.currentCity?.name?.let { "$it 预报" } ?: "天气预报",
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "返回"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.refreshData() }) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = "刷新"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            TabRow(selectedTabIndex = selectedTabIndex) {
                tabTitles.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = { Text(title) }
                    )
                }
            }
            
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                when (selectedTabIndex) {
                    0 -> DailyForecastTab(
                        uiState = state.dailyForecast,
                        modifier = Modifier.fillMaxSize()
                    )
                    1 -> HourlyForecastTab(
                        uiState = state.hourlyForecast,
                        modifier = Modifier.fillMaxSize()
                    )
                    2 -> AirQualityTab(
                        uiState = state.airQuality,
                        modifier = Modifier.fillMaxSize()
                    )
                    3 -> LifeIndicesTab(
                        uiState = state.lifeIndices,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                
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
}

@Composable
fun DailyForecastTab(
    uiState: UiState<List<Weather.DailyForecast>>,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is UiState.Loading -> {
            LoadingIndicator(modifier = modifier)
        }
        
        is UiState.Success -> {
            val forecasts = uiState.data
            if (forecasts.isEmpty()) {
                EmptyDataMessage(
                    message = "暂无预报数据",
                    modifier = modifier
                )
            } else {
                LazyColumn(
                    modifier = modifier,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(forecasts, key = { it.date }) { forecast ->
                        DailyForecastItem(
                            forecast = forecast,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
        
        is UiState.Error -> {
            ErrorScreen(
                message = uiState.message,
                retryAction = uiState.retryAction,
                modifier = modifier
            )
        }
    }
}

@Composable
fun DailyForecastItem(
    forecast: Weather.DailyForecast,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = DateFormatter.formatDailyDate(forecast.date),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            RowWithSpacing {
                Text(
                    text = "${forecast.dayCondition}",
                    style = MaterialTheme.typography.bodyMedium
                )
                
                Text(
                    text = "${forecast.minTemp.toInt()}°/${forecast.maxTemp.toInt()}°",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            
            RowWithSpacing {
                Text(
                    text = "湿度: ${forecast.humidity ?: 0}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Text(
                    text = "风力: ${forecast.windSpeed ?: 0.0} ${forecast.windDirection ?: ""}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun HourlyForecastTab(
    uiState: UiState<List<Weather.HourlyForecast>>,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is UiState.Loading -> {
            LoadingIndicator(modifier = modifier)
        }
        
        is UiState.Success -> {
            val forecasts = uiState.data
            if (forecasts.isEmpty()) {
                EmptyDataMessage(
                    message = "暂无小时预报数据",
                    modifier = modifier
                )
            } else {
                LazyColumn(
                    modifier = modifier,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(forecasts, key = { it.time }) { forecast ->
                        HourlyForecastItem(
                            forecast = forecast,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
        
        is UiState.Error -> {
            ErrorScreen(
                message = uiState.message,
                retryAction = uiState.retryAction,
                modifier = modifier
            )
        }
    }
}

@Composable
fun HourlyForecastItem(
    forecast: Weather.HourlyForecast,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = DateFormatter.formatHourlyTime(forecast.time),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            RowWithSpacing {
                Text(
                    text = "${forecast.weatherCondition}",
                    style = MaterialTheme.typography.bodyMedium
                )
                
                Text(
                    text = "${forecast.temperature.toInt()}°",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Text(
                text = "降水概率: ${forecast.precipitationProb ?: 0}%",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AirQualityTab(
    uiState: UiState<Weather.AirQuality?>,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is UiState.Loading -> {
            LoadingIndicator(modifier = modifier)
        }
        
        is UiState.Success -> {
            val airQuality = uiState.data
            if (airQuality == null) {
                EmptyDataMessage(
                    message = "暂无空气质量数据",
                    modifier = modifier
                )
            } else {
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "空气质量指数",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                            
                            Text(
                                text = "${airQuality.aqi}",
                                style = MaterialTheme.typography.displayMedium,
                                color = getAqiColor(airQuality.aqi)
                            )
                            
                            Text(
                                text = airQuality.category,
                                style = MaterialTheme.typography.titleLarge,
                                color = getAqiColor(airQuality.aqi)
                            )
                            
                            Text(
                                text = airQuality.primaryPollutant?.let { "主要污染物: $it" } ?: "空气质量良好",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                    
                    // 污染物详情
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "污染物浓度",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            
                            // PM2.5
                            if (airQuality.pm2p5 != null) {
                                RowWithSpacing {
                                    Text(
                                        text = "PM2.5",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    
                                    Text(
                                        text = "${airQuality.pm2p5} μg/m³",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            
                            // PM10
                            if (airQuality.pm10 != null) {
                                RowWithSpacing {
                                    Text(
                                        text = "PM10",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    
                                    Text(
                                        text = "${airQuality.pm10} μg/m³",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            
                            // NO2
                            if (airQuality.no2 != null) {
                                RowWithSpacing {
                                    Text(
                                        text = "NO₂",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    
                                    Text(
                                        text = "${airQuality.no2} μg/m³",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            
                            // SO2
                            if (airQuality.so2 != null) {
                                RowWithSpacing {
                                    Text(
                                        text = "SO₂",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    
                                    Text(
                                        text = "${airQuality.so2} μg/m³",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            
                            // CO
                            if (airQuality.co != null) {
                                RowWithSpacing {
                                    Text(
                                        text = "CO",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    
                                    Text(
                                        text = "${airQuality.co} mg/m³",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            
                            // O3
                            if (airQuality.o3 != null) {
                                RowWithSpacing {
                                    Text(
                                        text = "O₃",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    
                                    Text(
                                        text = "${airQuality.o3} μg/m³",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        
        is UiState.Error -> {
            ErrorScreen(
                message = uiState.message,
                retryAction = uiState.retryAction,
                modifier = modifier
            )
        }
    }
}

@Composable
fun LifeIndicesTab(
    uiState: UiState<List<Weather.LifeIndex>>,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is UiState.Loading -> {
            LoadingIndicator(modifier = modifier)
        }
        
        is UiState.Success -> {
            val indices = uiState.data
            if (indices.isEmpty()) {
                EmptyDataMessage(
                    message = "暂无生活指数数据",
                    modifier = modifier
                )
            } else {
                LazyColumn(
                    modifier = modifier,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(indices, key = { it.name }) { index ->
                        LifeIndexItem(
                            index = index,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
        
        is UiState.Error -> {
            ErrorScreen(
                message = uiState.message,
                retryAction = uiState.retryAction,
                modifier = modifier
            )
        }
    }
}

@Composable
fun LifeIndexItem(
    index: Weather.LifeIndex,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            RowWithSpacing {
                Text(
                    text = index.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                
                Text(
                    text = index.level,
                    style = MaterialTheme.typography.bodyMedium,
                    color = getIndexColor(index.level)
                )
            }
            
            Text(
                text = index.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun RowWithSpacing(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        content()
    }
}

@Composable
fun EmptyDataMessage(
    message: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun getAqiColor(aqi: Int): Color {
    return when {
        aqi <= 50 -> Color(0xFF00E400)
        aqi <= 100 -> Color(0xFFFFFF00)
        aqi <= 150 -> Color(0xFFFF7E00)
        aqi <= 200 -> Color(0xFFFF0000)
        aqi <= 300 -> Color(0xFF99004C)
        else -> Color(0xFF7E0023)
    }
}

@Composable
private fun getIndexColor(level: String): Color {
    return when (level) {
        "优" -> Color(0xFF00E400)
        "良" -> Color(0xFFFFFF00)
        "中" -> Color(0xFFFF7E00)
        "差" -> Color(0xFFFF0000)
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
}

// Preview commented out
// @Preview
// @Composable
// fun ForecastScreenPreview() {
//     WeatherAppTheme {
//         ForecastScreen()
//     }
// }