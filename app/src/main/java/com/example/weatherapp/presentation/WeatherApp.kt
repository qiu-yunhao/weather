package com.example.weatherapp.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.weatherapp.presentation.navigation.BottomNavItem
import com.example.weatherapp.presentation.navigation.Destination
import com.example.weatherapp.presentation.navigation.WeatherAppState
import com.example.weatherapp.presentation.navigation.WeatherNavGraph
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import com.example.weatherapp.presentation.ui.common.components.WeatherBottomNavigation

@Composable
fun WeatherApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val weatherAppState = remember(navController) {
        WeatherAppState(navController)
    }
    
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    val showBottomNav = currentDestination?.route in listOf(
        Destination.CurrentWeather.route,
        Destination.Forecast.route,
        Destination.Cities.route,
        Destination.Settings.route
    )
    
    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomNav) {
                WeatherBottomNavigation(
                    items = BottomNavItem.items,
                    currentDestination = currentDestination,
                    onItemClick = { item ->
                        weatherAppState.onBottomNavItemSelected(item)
                    }
                )
            }
        }
    ) { paddingValues ->
        WeatherNavGraph(
            navController = navController,
            modifier = Modifier.padding(paddingValues)
        )
    }
}

// @Preview(showBackground = true)
@Composable
fun WeatherAppPreview() {
    WeatherAppTheme {
        WeatherApp()
    }
}