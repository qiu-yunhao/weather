package com.example.weatherapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapp.presentation.ui.city.screen.CityListScreen
import com.example.weatherapp.presentation.ui.city.screen.CitySearchScreen
import com.example.weatherapp.presentation.ui.city.viewmodel.CityListViewModel
import com.example.weatherapp.presentation.ui.city.viewmodel.CitySearchViewModel
import com.example.weatherapp.presentation.ui.settings.screen.SettingsScreen
import com.example.weatherapp.presentation.ui.weather.screen.CurrentWeatherScreen
import com.example.weatherapp.presentation.ui.weather.screen.ForecastScreen
import com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherViewModel
import com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel

@Composable
fun WeatherNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Destination.CurrentWeather.route
) {
    val weatherAppState = remember(navController) {
        WeatherAppState(navController)
    }
    
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        addCurrentWeatherScreen(navController)
        addForecastScreen(navController)
        addCitiesScreens(navController)
        addSettingsScreen(navController)
    }
}

private fun NavGraphBuilder.addCurrentWeatherScreen(
    navController: NavHostController
) {
    composable(Destination.CurrentWeather.route) {
        val viewModel: CurrentWeatherViewModel = hiltViewModel()
        CurrentWeatherScreen(
            viewModel = viewModel,
            onNavigateToCitySearch = {
                navController.navigate(Destination.CitySearch.route)
            }
        )
    }
}

private fun NavGraphBuilder.addForecastScreen(
    navController: NavHostController
) {
    composable(Destination.Forecast.route) {
        val viewModel: ForecastViewModel = hiltViewModel()
        ForecastScreen(
            viewModel = viewModel,
            onNavigateBack = { navController.popBackStack() }
        )
    }
}

private fun NavGraphBuilder.addCitiesScreens(
    navController: NavHostController
) {
    composable(Destination.Cities.route) {
        val viewModel: CityListViewModel = hiltViewModel()
        CityListScreen(
            viewModel = viewModel,
            onNavigateToCitySearch = {
                navController.navigate(Destination.CitySearch.route)
            },
            onNavigateBack = { navController.popBackStack() }
        )
    }
    
    composable(Destination.CitySearch.route) {
        val viewModel: CitySearchViewModel = hiltViewModel()
        CitySearchScreen(
            viewModel = viewModel,
            onNavigateBack = { navController.popBackStack() },
            onCityAdded = { 
                navController.popBackStack(Destination.Cities.route, false)
            }
        )
    }
}

private fun NavGraphBuilder.addSettingsScreen(
    navController: NavHostController
) {
    composable(Destination.Settings.route) {
        SettingsScreen(
            onNavigateBack = { navController.popBackStack() }
        )
    }
}