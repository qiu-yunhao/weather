package com.example.weatherapp.presentation.ui.weather.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.R
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.components.ErrorScreen
import com.example.weatherapp.presentation.ui.common.components.LoadingIndicator
import com.example.weatherapp.presentation.ui.common.utils.DateFormatter
import com.example.weatherapp.presentation.ui.common.utils.UnitConverter
import com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel
import kotlin.math.max

@Composable
fun ForecastScreen(
    viewModel: ForecastViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    val state by viewModel.state.collectAsState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabTitles = listOf(
        stringResource(R.string.forecast_tab_daily),
        stringResource(R.string.forecast_tab_hourly),
        stringResource(R.string.forecast_tab_air),
        stringResource(R.string.forecast_tab_life)
    )
    val background = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.surface
        )
    )

    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->
        ForecastPageContent(
            modifier = Modifier.padding(paddingValues),
            cityName = state.currentCity?.headlineName ?: stringResource(R.string.forecast_title_fallback),
            selectedTabIndex = selectedTabIndex,
            onTabSelected = { selectedTabIndex = it },
            dailyForecast = state.dailyForecast,
            hourlyForecast = state.hourlyForecast,
            airQuality = state.airQuality,
            lifeIndices = state.lifeIndices,
            isLoading = state.isLoading,
            onNavigateBack = onNavigateBack,
            onRefresh = viewModel::refreshData,
            background = background
        )
    }
}

@Composable
private fun ForecastPageContent(
    cityName: String,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    dailyForecast: UiState<List<Weather.DailyForecast>>,
    hourlyForecast: UiState<List<Weather.HourlyForecast>>,
    airQuality: UiState<Weather.AirQuality?>,
    lifeIndices: UiState<List<Weather.LifeIndex>>,
    isLoading: Boolean,
    onNavigateBack: () -> Unit,
    onRefresh: () -> Unit,
    background: Brush,
    modifier: Modifier = Modifier
) {
    val tabTitles = listOf(
        stringResource(R.string.forecast_tab_daily),
        stringResource(R.string.forecast_tab_hourly),
        stringResource(R.string.forecast_tab_air),
        stringResource(R.string.forecast_tab_life)
    )
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(background)
    ) {
        ForecastHero(
            cityName = cityName,
            selectedTab = tabTitles[selectedTabIndex],
            onNavigateBack = onNavigateBack,
            onRefresh = onRefresh
        )

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.52f),
            tonalElevation = 0.dp
        ) {
            TabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = Color.Transparent,
                divider = {},
                indicator = {}
            ) {
                tabTitles.forEachIndexed { index, title ->
                    val selected = selectedTabIndex == index
                    Tab(
                        selected = selected,
                        onClick = { onTabSelected(index) },
                        text = {
                            Text(
                                text = title,
                                color = if (selected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                            )
                        },
                        selectedContentColor = MaterialTheme.colorScheme.onSurface,
                        unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            when (selectedTabIndex) {
                0 -> DailyForecastTab(dailyForecast, Modifier.fillMaxSize())
                1 -> HourlyForecastTab(hourlyForecast, Modifier.fillMaxSize())
                2 -> AirQualityTab(airQuality, Modifier.fillMaxSize())
                else -> LifeIndicesTab(lifeIndices, Modifier.fillMaxSize())
            }

            if (isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

@Composable
private fun ForecastHero(
    cityName: String,
    selectedTab: String,
    onNavigateBack: () -> Unit,
    onRefresh: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 2.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircleActionButton(
                    icon = Icons.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.back),
                    onClick = onNavigateBack
                )
                Column {
                    Text(
                        text = cityName,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = stringResource(R.string.forecast_selected_tab, selectedTab),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            CircleActionButton(
                icon = Icons.Filled.Refresh,
                contentDescription = stringResource(R.string.refresh),
                onClick = onRefresh
            )
        }
    }
}

@Composable
private fun CircleActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit
) {
    Surface(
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
fun DailyForecastTab(uiState: UiState<List<Weather.DailyForecast>>, modifier: Modifier = Modifier) {
    when (uiState) {
        is UiState.Loading -> LoadingIndicator(modifier)
        is UiState.Success -> {
            if (uiState.data.isEmpty()) {
                EmptyDataMessage(stringResource(R.string.empty_daily_forecast), modifier)
            } else {
                LazyColumn(
                    modifier = modifier,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        ChartPanel(
                            title = stringResource(R.string.chart_temperature_rhythm),
                            subtitle = stringResource(R.string.chart_temperature_rhythm_subtitle)
                        ) {
                            DailyTemperatureChart(uiState.data)
                        }
                    }
                    item {
                        ChartPanel(
                            title = stringResource(R.string.chart_rain_distribution),
                            subtitle = stringResource(R.string.chart_rain_distribution_subtitle)
                        ) {
                            DailyPrecipitationChart(uiState.data)
                        }
                    }
                    items(uiState.data, key = { it.date }) { forecast ->
                        ForecastListCard(
                            title = DateFormatter.formatDailyDate(forecast.date),
                            leading = forecast.dayCondition,
                            trailing = stringResource(
                                R.string.forecast_daily_trailing,
                                UnitConverter.formatTemperature(forecast.minTemp, decimals = 0),
                                UnitConverter.formatTemperature(forecast.maxTemp, decimals = 0)
                            ),
                            supporting = stringResource(
                                R.string.forecast_daily_supporting,
                                forecast.humidity ?: 0,
                                forecast.precipitationProb ?: 0
                            )
                        )
                    }
                }
            }
        }

        is UiState.Error -> ErrorScreen(uiState.message, uiState.retryAction, modifier)
    }
}

@Composable
fun HourlyForecastTab(uiState: UiState<List<Weather.HourlyForecast>>, modifier: Modifier = Modifier) {
    when (uiState) {
        is UiState.Loading -> LoadingIndicator(modifier)
        is UiState.Success -> {
            if (uiState.data.isEmpty()) {
                EmptyDataMessage(stringResource(R.string.empty_hourly_forecast), modifier)
            } else {
                val focusData = uiState.data.take(12)
                LazyColumn(
                    modifier = modifier,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        ChartPanel(
                            title = stringResource(R.string.chart_next_12_hours),
                            subtitle = stringResource(R.string.chart_next_12_hours_subtitle)
                        ) {
                            HourlyTemperatureChart(focusData)
                        }
                    }
                    item {
                        ChartPanel(
                            title = stringResource(R.string.chart_precipitation_pulse),
                            subtitle = stringResource(R.string.chart_precipitation_pulse_subtitle)
                        ) {
                            HourlyPrecipitationChart(focusData)
                        }
                    }
                    items(focusData, key = { it.time }) { forecast ->
                        ForecastListCard(
                            title = DateFormatter.formatHourlyTime(forecast.time),
                            leading = forecast.weatherCondition,
                            trailing = UnitConverter.formatTemperature(forecast.temperature, decimals = 0),
                            supporting = stringResource(
                                R.string.forecast_hourly_supporting,
                                forecast.precipitationProb ?: 0,
                                forecast.humidity ?: 0
                            )
                        )
                    }
                }
            }
        }

        is UiState.Error -> ErrorScreen(uiState.message, uiState.retryAction, modifier)
    }
}

@Composable
fun AirQualityTab(uiState: UiState<Weather.AirQuality?>, modifier: Modifier = Modifier) {
    when (uiState) {
        is UiState.Loading -> LoadingIndicator(modifier)
        is UiState.Success -> {
            val air = uiState.data
            if (air == null) {
                EmptyDataMessage(stringResource(R.string.empty_air_quality), modifier)
            } else {
                Column(
                    modifier = modifier
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(30.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.58f),
                        tonalElevation = 0.dp
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(stringResource(R.string.air_quality_title), style = MaterialTheme.typography.titleLarge)
                            Text(
                                text = "${air.aqi}",
                                style = MaterialTheme.typography.displayMedium,
                                color = getAqiColor(air.aqi)
                            )
                            Text(
                                text = air.category,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MetricTile("PM2.5", air.pm2p5?.toInt()?.toString() ?: "--", Modifier.weight(1f))
                        MetricTile("PM10", air.pm10?.toInt()?.toString() ?: "--", Modifier.weight(1f))
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MetricTile("NO2", air.no2?.toInt()?.toString() ?: "--", Modifier.weight(1f))
                        MetricTile("O3", air.o3?.toInt()?.toString() ?: "--", Modifier.weight(1f))
                    }
                }
            }
        }

        is UiState.Error -> ErrorScreen(uiState.message, uiState.retryAction, modifier)
    }
}

@Composable
fun LifeIndicesTab(uiState: UiState<List<Weather.LifeIndex>>, modifier: Modifier = Modifier) {
    when (uiState) {
        is UiState.Loading -> LoadingIndicator(modifier)
        is UiState.Success -> {
            if (uiState.data.isEmpty()) {
                EmptyDataMessage(stringResource(R.string.empty_life_indices), modifier)
            } else {
                LazyColumn(
                    modifier = modifier,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.data, key = { it.name }) { index ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(26.dp),
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.56f),
                            tonalElevation = 0.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = index.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = index.level,
                                        style = MaterialTheme.typography.labelLarge,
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
                }
            }
        }

        is UiState.Error -> ErrorScreen(uiState.message, uiState.retryAction, modifier)
    }
}

@Composable
private fun ChartPanel(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.58f),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Composable
private fun DailyTemperatureChart(data: List<Weather.DailyForecast>) {
    val highs = data.map { it.maxTemp.toFloat() }
    val lows = data.map { it.minTemp.toFloat() }
    val maxTemp = highs.maxOrNull() ?: 0f
    val minTemp = lows.minOrNull() ?: 0f
    val range = max(maxTemp - minTemp, 1f)
    val highColor = MaterialTheme.colorScheme.primary
    val lowColor = MaterialTheme.colorScheme.tertiary
    val accentColor = MaterialTheme.colorScheme.tertiary
    val labelColor = MaterialTheme.colorScheme.onSurface
    val glowColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
    val fillTop = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
    val fillBottom = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.04f)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
        ) {
            val spacing = if (data.size == 1) 0f else size.width / (data.size - 1)

            val highPath = Path()
            val lowPath = Path()
            val bandPath = Path()
            val highPoints = mutableListOf<Pair<Offset, String>>()
            val lowPoints = mutableListOf<Pair<Offset, String>>()
            data.forEachIndexed { index, item ->
                val x = spacing * index
                val highY = size.height * 0.15f + (maxTemp - item.maxTemp.toFloat()) / range * size.height * 0.55f
                val lowY = size.height * 0.55f + (maxTemp - item.minTemp.toFloat()) / range * size.height * 0.30f

                if (index == 0) {
                    highPath.moveTo(x, highY)
                    lowPath.moveTo(x, lowY)
                    bandPath.moveTo(x, lowY)
                    bandPath.lineTo(x, highY)
                } else {
                    highPath.lineTo(x, highY)
                    lowPath.lineTo(x, lowY)
                    bandPath.lineTo(x, highY)
                }

                highPoints += Offset(x, highY) to "${item.maxTemp.toInt()}C"
                lowPoints += Offset(x, lowY) to "${item.minTemp.toInt()}C"
            }

            data.asReversed().forEachIndexed { reversedIndex, item ->
                val index = data.lastIndex - reversedIndex
                val x = spacing * index
                val lowY = size.height * 0.55f + (maxTemp - item.minTemp.toFloat()) / range * size.height * 0.30f
                bandPath.lineTo(x, lowY)
            }
            bandPath.close()

            drawPath(
                path = bandPath,
                brush = Brush.verticalGradient(
                    colors = listOf(fillTop, fillBottom),
                    startY = 0f,
                    endY = size.height
                ),
                style = Fill
            )

            drawPath(
                path = highPath,
                color = glowColor,
                style = Stroke(width = 10.dp.toPx(), cap = StrokeCap.Round)
            )
            drawPath(
                path = lowPath,
                color = glowColor,
                style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
            )

            drawPath(
                path = highPath,
                brush = Brush.horizontalGradient(
                    colors = listOf(highColor, accentColor)
                ),
                style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
            )
            drawPath(
                path = lowPath,
                brush = Brush.horizontalGradient(
                    colors = listOf(lowColor, highColor)
                ),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )

            highPoints.forEach { (offset, label) ->
                drawCircle(
                    color = highColor.copy(alpha = 0.24f),
                    radius = 10.dp.toPx(),
                    center = offset
                )
                drawCircle(
                    color = highColor,
                    radius = 6.dp.toPx(),
                    center = offset
                )
                drawCircle(
                    color = Color.White,
                    radius = 2.2.dp.toPx(),
                    center = offset
                )
                drawChartLabel(
                    text = label,
                    x = offset.x,
                    y = offset.y - 14.dp.toPx(),
                    color = labelColor,
                    alignCenter = true
                )
            }

            lowPoints.forEach { (offset, label) ->
                drawCircle(
                    color = lowColor.copy(alpha = 0.22f),
                    radius = 9.dp.toPx(),
                    center = offset
                )
                drawCircle(
                    color = lowColor,
                    radius = 5.dp.toPx(),
                    center = offset
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.95f),
                    radius = 2.dp.toPx(),
                    center = offset
                )
                drawChartLabel(
                    text = label,
                    x = offset.x,
                    y = offset.y + 24.dp.toPx(),
                    color = labelColor,
                    alignCenter = true
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            data.forEach { item ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = DateFormatter.formatDailyDate(item.date).take(3),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "${item.maxTemp.toInt()}C",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
private fun DailyPrecipitationChart(data: List<Weather.DailyForecast>) {
    val maxProb = max(data.maxOfOrNull { (it.precipitationProb ?: 0) }?.toFloat() ?: 0f, 1f)
    val barColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.70f)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
        ) {
            val barWidth = size.width / (data.size * 1.7f)
            data.forEachIndexed { index, item ->
                val left = index * barWidth * 1.7f + barWidth * 0.35f
                val barHeight = ((item.precipitationProb ?: 0) / maxProb) * size.height
                drawRoundRect(
                    color = barColor,
                    topLeft = Offset(left, size.height - barHeight),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(18f, 18f)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            data.forEach { item ->
                Text(
                    text = "${item.precipitationProb ?: 0}%",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun HourlyTemperatureChart(data: List<Weather.HourlyForecast>) {
    val temps = data.map { it.temperature.toFloat() }
    val maxTemp = temps.maxOrNull() ?: 0f
    val minTemp = temps.minOrNull() ?: 0f
    val range = max(maxTemp - minTemp, 1f)
    val lineColor = MaterialTheme.colorScheme.primary
    val glowColor = MaterialTheme.colorScheme.tertiary
    val fillTop = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
    val fillBottom = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.04f)
    val labelTextColor = MaterialTheme.colorScheme.onSurface
    val chartWidth = if (72.dp * data.size > 360.dp) 72.dp * data.size else 360.dp

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
        ) {
            Column(
                modifier = Modifier.width(chartWidth),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                ) {
                    val spacing = if (data.size == 1) 0f else size.width / (data.size - 1)
                    val path = Path()
                    val fillPath = Path()
                    var lastX = 0f
                    var lastY = 0f
                    val pointLabels = mutableListOf<Pair<Offset, String>>()

                    data.forEachIndexed { index, item ->
                        val x = spacing * index
                        val y = 18.dp.toPx() + (maxTemp - item.temperature.toFloat()) / range * (size.height - 36.dp.toPx())
                        if (index == 0) {
                            path.moveTo(x, y)
                            fillPath.moveTo(x, size.height)
                            fillPath.lineTo(x, y)
                        } else {
                            path.lineTo(x, y)
                            fillPath.lineTo(x, y)
                        }
                        lastX = x
                        lastY = y
                        pointLabels += Offset(x, y) to "${item.temperature.toInt()}C"

                        drawCircle(
                            color = glowColor.copy(alpha = 0.24f),
                            radius = 10.dp.toPx(),
                            center = Offset(x, y)
                        )

                        drawCircle(
                            color = lineColor,
                            radius = 5.dp.toPx(),
                            center = Offset(x, y)
                        )
                        drawCircle(
                            color = Color.White.copy(alpha = 0.95f),
                            radius = 2.4.dp.toPx(),
                            center = Offset(x, y)
                        )
                    }

                    fillPath.lineTo(lastX, size.height)
                    fillPath.close()

                    drawPath(
                        path = fillPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(fillTop, fillBottom),
                            startY = 0f,
                            endY = size.height
                        ),
                        style = Fill
                    )

                    drawPath(
                        path = path,
                        color = glowColor.copy(alpha = 0.22f),
                        style = Stroke(width = 10.dp.toPx(), cap = StrokeCap.Round)
                    )

                    drawPath(
                        path = path,
                        brush = Brush.horizontalGradient(
                            colors = listOf(lineColor, glowColor)
                        ),
                        style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                    )

                    pointLabels.forEach { (offset, label) ->
                        drawChartLabel(
                            text = label,
                            x = offset.x,
                            y = offset.y - 14.dp.toPx(),
                            color = labelTextColor,
                            alignCenter = true
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    data.forEach { item ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = DateFormatter.formatHourlyTime(item.time),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(text = "${item.temperature.toInt()}C", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawChartLabel(
    text: String,
    x: Float,
    y: Float,
    color: Color,
    alignCenter: Boolean
) {
    val paint = android.graphics.Paint().apply {
        isAntiAlias = true
        textSize = 30f
        this.color = color.toArgb()
        textAlign = if (alignCenter) android.graphics.Paint.Align.CENTER else android.graphics.Paint.Align.LEFT
        typeface = android.graphics.Typeface.create(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD)
    }
    drawIntoCanvas { canvas ->
        canvas.nativeCanvas.drawText(text, x, y, paint)
    }
}

@Composable
private fun HourlyPrecipitationChart(data: List<Weather.HourlyForecast>) {
    val maxProb = max(data.maxOfOrNull { (it.precipitationProb ?: 0) }?.toFloat() ?: 0f, 1f)
    val topColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
    val bottomColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
    val chartWidth = if (72.dp * data.size > 360.dp) 72.dp * data.size else 360.dp

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
        ) {
            Canvas(
                modifier = Modifier
                    .width(chartWidth)
                    .height(136.dp)
            ) {
                val barWidth = size.width / (data.size * 1.8f)
                data.forEachIndexed { index, item ->
                    val left = index * barWidth * 1.8f + barWidth * 0.4f
                    val barHeight = ((item.precipitationProb ?: 0) / maxProb) * size.height
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(topColor, bottomColor)
                        ),
                        topLeft = Offset(left, size.height - barHeight),
                        size = Size(barWidth, barHeight),
                        cornerRadius = CornerRadius(18f, 18f)
                    )
                }
            }
        }
        Text(
            text = stringResource(R.string.hourly_precipitation_hint),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ForecastListCard(
    title: String,
    leading: String,
    trailing: String,
    supporting: String
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.55f),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = trailing,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = leading,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = supporting,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun MetricTile(title: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.56f),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
fun EmptyDataMessage(message: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Text(text = message, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

private fun getAqiColor(aqi: Int): Color {
    return when {
        aqi <= 50 -> Color(0xFF2E7D32)
        aqi <= 100 -> Color(0xFFF9A825)
        aqi <= 150 -> Color(0xFFEF6C00)
        aqi <= 200 -> Color(0xFFC62828)
        aqi <= 300 -> Color(0xFF6A1B9A)
        else -> Color(0xFF5D4037)
    }
}

@Composable
private fun getIndexColor(level: String): Color {
    val normalized = level.lowercase()
    return when {
        normalized.contains("good") || level.contains("优") -> Color(0xFF2E7D32)
        normalized.contains("fair") || normalized.contains("moderate") || level.contains("良") || level.contains("较好") -> Color(0xFFF9A825)
        normalized.contains("poor") || level.contains("轻度") || level.contains("一般") -> Color(0xFFEF6C00)
        normalized.contains("bad") || normalized.contains("severe") || level.contains("差") || level.contains("重度") || level.contains("严重") -> Color(0xFFC62828)
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
}

@Preview
@Composable
private fun ForecastScreenPreview() {
    WeatherAppTheme {
        ForecastPageContent(
            cityName = "Hangzhou",
            selectedTabIndex = 1,
            onTabSelected = {},
            dailyForecast = UiState.Success(previewDailyForecast()),
            hourlyForecast = UiState.Success(previewHourlyForecast()),
            airQuality = UiState.Success(previewAirQuality()),
            lifeIndices = UiState.Success(previewLifeIndices()),
            isLoading = false,
            onNavigateBack = {},
            onRefresh = {},
            background = Brush.verticalGradient(
                colors = listOf(
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    MaterialTheme.colorScheme.background,
                    MaterialTheme.colorScheme.surface
                )
            )
        )
    }
}

private fun previewDailyForecast() = listOf(
    Weather.DailyForecast("1", "2026-03-26", 22.0, 14.0, "Sunny", "Cloudy", "100", "101", 55, 3.0, "NE", 0.0, 10, null, null, null, null),
    Weather.DailyForecast("1", "2026-03-27", 24.0, 16.0, "Cloudy", "Rain", "101", "305", 64, 4.0, "E", 1.0, 40, null, null, null, null),
    Weather.DailyForecast("1", "2026-03-28", 26.0, 18.0, "Light rain", "Cloudy", "305", "101", 72, 4.0, "SE", 2.0, 65, null, null, null, null)
)

private fun previewHourlyForecast() = listOf(
    "2026-03-26T08:00", "2026-03-26T10:00", "2026-03-26T12:00", "2026-03-26T14:00",
    "2026-03-26T16:00", "2026-03-26T18:00", "2026-03-26T20:00", "2026-03-26T22:00"
).mapIndexed { index, time ->
    Weather.HourlyForecast(
        cityId = "1",
        time = time,
        temperature = 15.0 + index,
        feelsLike = 14.5 + index,
        humidity = 52 + index * 3,
        windSpeed = 2.5 + index * 0.2,
        windDirection = "NE",
        pressure = 1010.0,
        cloudCover = 30 + index * 5,
        weatherCondition = if (index < 4) "Cloudy" else "Light rain",
        iconCode = if (index < 4) "101" else "305",
        precipitation = if (index < 4) 0.0 else 0.4,
        precipitationProb = 10 + index * 8
    )
}

private fun previewAirQuality() = Weather.AirQuality("1", 46, "Good", "PM2.5", 31.0, 18.0, 12.0, 7.0, 0.5, 68.0)

private fun previewLifeIndices() = listOf(
    Weather.LifeIndex("1", "2026-03-26", "sport", "Sport", "Good", "Good", "Comfortable for outdoor exercise."),
    Weather.LifeIndex("1", "2026-03-26", "umbrella", "Umbrella", "Moderate", "Moderate", "Carry a folding umbrella later in the day.")
)
