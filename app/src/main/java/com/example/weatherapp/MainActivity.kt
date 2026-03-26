package com.example.weatherapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import com.example.weatherapp.data.Result
import com.example.weatherapp.data.local.PreferencesManager
import com.example.weatherapp.data.location.GeoService
import com.example.weatherapp.data.location.LocationService
import com.example.weatherapp.domain.repository.CityRepository
import com.example.weatherapp.presentation.WeatherApp
import com.example.weatherapp.presentation.theme.ThemeMode
import com.example.weatherapp.presentation.theme.ThemeStyle
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    @Inject
    lateinit var locationService: LocationService

    @Inject
    lateinit var cityRepository: CityRepository

    @Inject
    lateinit var geoService: GeoService

    @Inject
    lateinit var preferencesManager: PreferencesManager

    private val locationPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions.entries.all { it.value }
        if (granted) {
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val location = locationService.getCurrentLocation()
                    if (location != null) {
                        handleLocationAcquired(location.latitude, location.longitude)
                    }
                } catch (_: Exception) {
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        checkLocationPermission()

        setContent {
            val themeMode by preferencesManager.themeMode.collectAsState(initial = ThemeMode.System)
            val themeStyle by preferencesManager.themeStyle.collectAsState(initial = ThemeStyle.Default)
            val dynamicDecorationsEnabled by preferencesManager.dynamicThemeDecorations.collectAsState(initial = true)

            WeatherAppTheme(
                themeMode = themeMode,
                themeStyle = themeStyle,
                dynamicDecorationsEnabled = dynamicDecorationsEnabled
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(
                            WindowInsets.safeDrawing.only(
                                WindowInsetsSides.Top + WindowInsetsSides.Horizontal
                            )
                        )
                ) {
                    WeatherApp()
                }
            }
        }
    }

    private fun checkLocationPermission() {
        val hasFineLocation = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val hasCoarseLocation = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (hasFineLocation || hasCoarseLocation) {
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val location = locationService.getCurrentLocation()
                    if (location != null) {
                        handleLocationAcquired(location.latitude, location.longitude)
                    }
                } catch (_: Exception) {
                }
            }
        } else {
            locationPermissionRequest.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    private fun handleLocationAcquired(latitude: Double, longitude: Double) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                when (val result = geoService.reverseGeocode(latitude, longitude)) {
                    is Result.Success -> {
                        val city = result.data
                        val existingCityResult = cityRepository.getCityById(city.id)
                        if (existingCityResult is Result.Success) {
                            cityRepository.setCurrentCity(city.id)
                        } else {
                            val addResult = cityRepository.addCity(city)
                            if (addResult is Result.Success) {
                                cityRepository.setCurrentCity(city.id)
                            }
                        }
                    }

                    is Result.Error -> Unit
                    Result.Loading -> Unit
                }
            } catch (_: Exception) {
            }
        }
    }
}
