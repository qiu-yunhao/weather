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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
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
            // 左侧：城市信息和位置图标
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (isCurrentLocation) Icons.Filled.LocationOn else Icons.Filled.Place,
                    contentDescription = if (isCurrentLocation) "当前位置" else "城市",
                    modifier = Modifier.size(24.dp),
                    tint = if (isCurrentLocation) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column {
                    Text(
                        text = cityName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    
                    if (weatherCondition != null) {
                        Text(
                            text = weatherCondition,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        )
                    }
                }
            }
            
            // 右侧：温度和天气图标
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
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
                        contentDescription = weatherCondition ?: "天气",
                        modifier = Modifier.size(32.dp),
                        tint = Color(IconMapper.getWeatherIconTint(iconCode))
                    )
                }
                
                // 删除按钮（如果提供了onDeleteClick）
                if (onDeleteClick != null) {
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = onDeleteClick,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Delete,
                            contentDescription = "删除城市",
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
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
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
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (isCurrentLocation) Icons.Filled.LocationOn else Icons.Filled.Place,
                    contentDescription = if (isCurrentLocation) "当前位置" else "城市",
                    modifier = Modifier.size(24.dp),
                    tint = if (isCurrentLocation) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column {
                    Text(
                        text = cityName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    
                    Text(
                        text = "加载中...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }
            
            // 加载指示器
            androidx.compose.material3.CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                strokeWidth = 2.dp
            )
        }
    }
}

// @Preview
@Composable
fun CityCardPreview() {
    WeatherAppTheme {
        Column {
            CityCard(
                cityName = "北京市",
                temperature = 22.5,
                weatherCondition = "晴朗",
                iconCode = "100",
                isCurrentLocation = true,
                onClick = {}
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            CityCard(
                cityName = "上海市",
                temperature = 20.0,
                weatherCondition = "多云",
                iconCode = "101",
                isCurrentLocation = false,
                onClick = {}
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            CityCardPlaceholder(
                cityName = "广州市",
                isCurrentLocation = false,
                onClick = {}
            )
        }
    }
}