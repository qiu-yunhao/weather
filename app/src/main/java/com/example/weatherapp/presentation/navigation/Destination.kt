package com.example.weatherapp.presentation.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.weatherapp.R

sealed class Destination(val route: String) {
    object CurrentWeather : Destination("current_weather")
    object Forecast : Destination("forecast")
    object Cities : Destination("cities")
    object Settings : Destination("settings")
    object CitySearch : Destination("city_search")
    object ForecastDetail : Destination("forecast_detail")
    object AirQuality : Destination("air_quality")
    object LifeIndices : Destination("life_indices")
    object WeatherAlerts : Destination("weather_alerts")
}

sealed class BottomNavItem(
    val destination: Destination,
    @StringRes val labelRes: Int,
    val icon: ImageVector,
    val selectedIcon: ImageVector? = null
) {
    object CurrentWeather : BottomNavItem(
        destination = Destination.CurrentWeather,
        labelRes = R.string.nav_current_weather,
        icon = Icons.Filled.WbSunny
    )

    object Forecast : BottomNavItem(
        destination = Destination.Forecast,
        labelRes = R.string.nav_forecast,
        icon = Icons.Outlined.CalendarToday,
        selectedIcon = Icons.Filled.CalendarToday
    )

    object Cities : BottomNavItem(
        destination = Destination.Cities,
        labelRes = R.string.nav_cities,
        icon = Icons.Filled.LocationCity
    )

    object Settings : BottomNavItem(
        destination = Destination.Settings,
        labelRes = R.string.nav_settings,
        icon = Icons.Filled.Settings
    )

    companion object {
        val items = listOf(CurrentWeather, Forecast, Cities, Settings)
    }
}
