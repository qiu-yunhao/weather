package com.example.weatherapp.presentation.navigation

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Stable
class WeatherAppState(
    val navController: NavHostController
) {
    var currentBottomNavItem by mutableStateOf<BottomNavItem>(BottomNavItem.CurrentWeather)
        private set
    
    private val _currentDestination = MutableStateFlow<Destination>(Destination.CurrentWeather)
    val currentDestination: StateFlow<Destination> = _currentDestination.asStateFlow()
    
    fun navigateTo(destination: Destination) {
        when (destination) {
            is Destination.CurrentWeather -> {
                navController.navigate(destination.route) {
                    popUpTo(Destination.CurrentWeather.route) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
                currentBottomNavItem = BottomNavItem.CurrentWeather
                _currentDestination.value = destination
            }
            is Destination.Forecast -> {
                navController.navigate(destination.route) {
                    popUpTo(Destination.CurrentWeather.route) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
                currentBottomNavItem = BottomNavItem.Forecast
                _currentDestination.value = destination
            }
            is Destination.Cities -> {
                navController.navigate(destination.route) {
                    popUpTo(Destination.CurrentWeather.route) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
                currentBottomNavItem = BottomNavItem.Cities
                _currentDestination.value = destination
            }
            is Destination.Settings -> {
                navController.navigate(destination.route) {
                    popUpTo(Destination.CurrentWeather.route) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
                currentBottomNavItem = BottomNavItem.Settings
                _currentDestination.value = destination
            }
            else -> {
                navController.navigate(destination.route)
            }
        }
    }
    
    fun onBottomNavItemSelected(item: BottomNavItem) {
        currentBottomNavItem = item
        navigateTo(item.destination)
    }
    
    fun navigateBack() {
        navController.popBackStack()
        // 更新当前目的地
        val currentRoute = navController.currentDestination?.route
        _currentDestination.value = when (currentRoute) {
            Destination.CurrentWeather.route -> Destination.CurrentWeather
            Destination.Forecast.route -> Destination.Forecast
            Destination.Cities.route -> Destination.Cities
            Destination.Settings.route -> Destination.Settings
            else -> Destination.CurrentWeather
        }
    }
}