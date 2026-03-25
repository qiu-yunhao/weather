package com.example.weatherapp.presentation.ui.common.components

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.utils.DateFormatter
import com.example.weatherapp.presentation.ui.common.utils.IconMapper
import com.example.weatherapp.presentation.ui.common.utils.UnitConverter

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
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // 城市名称和更新时间
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = cityName,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                
                Text(
                    text = updateTime,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // 温度和天气状况
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = UnitConverter.formatTemperature(temperature, temperatureUnit, 0),
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 64.sp
                    )
                    
                    Text(
                        text = UnitConverter.formatFeelsLikeTemperature(feelsLike, temperatureUnit),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                    )
                }
                
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = IconMapper.getWeatherIcon(iconCode),
                        contentDescription = weatherCondition,
                        modifier = Modifier.size(64.dp),
                        tint = Color(IconMapper.getWeatherIconTint(iconCode))
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = weatherCondition,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // 天气详情网格
            WeatherDetailsGrid(
                humidity = humidity,
                windSpeed = windSpeed,
                windDirection = windDirection,
                pressure = pressure
            )
        }
    }
}

@Composable
private fun WeatherDetailsGrid(
    humidity: Int,
    windSpeed: Double,
    windDirection: Int?,
    pressure: Double
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        WeatherDetailItem(
            icon = Icons.Filled.WaterDrop,
            label = "湿度",
            value = UnitConverter.formatHumidity(humidity)
        )
        
        WeatherDetailItem(
            icon = Icons.Filled.Air,
            label = "风力",
            value = "${UnitConverter.formatWindSpeed(windSpeed)} ${UnitConverter.formatWindDirection(windDirection)}"
        )
        
        WeatherDetailItem(
            icon = Icons.Filled.Waves,
            label = "气压",
            value = UnitConverter.formatPressure(pressure)
        )
    }
}

@Composable
private fun WeatherDetailItem(
    icon: ImageVector,
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
        )
        
        Spacer(modifier = Modifier.height(2.dp))
        
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}

// @Preview
@Composable
fun WeatherCardPreview() {
    WeatherAppTheme {
        WeatherCard(
            cityName = "北京市",
            temperature = 22.5,
            feelsLike = 23.0,
            weatherCondition = "晴朗",
            iconCode = "100",
            humidity = 65,
            windSpeed = 3.5,
            windDirection = 90,
            pressure = 1013.0,
            updateTime = "刚刚更新"
        )
    }
}