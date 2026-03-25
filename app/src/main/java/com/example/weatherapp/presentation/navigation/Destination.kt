package com.example.weatherapp.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Destination(val route: String) {
    object CurrentWeather : Destination("current_weather")
    object Forecast : Destination("forecast")
    object Cities : Destination("cities")
    object Settings : Destination("settings")
    
    // 嵌套导航目的地
    object CitySearch : Destination("city_search")
    object ForecastDetail : Destination("forecast_detail")
    object AirQuality : Destination("air_quality")
    object LifeIndices : Destination("life_indices")
    object WeatherAlerts : Destination("weather_alerts")
}

sealed class BottomNavItem(
    val destination: Destination,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector? = null
) {
    object CurrentWeather : BottomNavItem(
        destination = Destination.CurrentWeather,
        label = "天气",
        icon = Icons.Filled.WbSunny
    )
    
    object Forecast : BottomNavItem(
        destination = Destination.Forecast,
        label = "预报",
        icon = Icons.Outlined.CalendarToday,
        selectedIcon = Icons.Filled.CalendarToday
    )
    
    object Cities : BottomNavItem(
        destination = Destination.Cities,
        label = "城市",
        icon = Icons.Filled.LocationCity
    )
    
    object Settings : BottomNavItem(
        destination = Destination.Settings,
        label = "设置",
        icon = Icons.Filled.Settings
    )
    
    companion object {
        val items = listOf(CurrentWeather, Forecast, Cities, Settings)
    }
}