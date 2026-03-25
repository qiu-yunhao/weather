package com.example.weatherapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import com.example.weatherapp.data.Result
import com.example.weatherapp.data.location.GeoService
import com.example.weatherapp.data.location.LocationService
import com.example.weatherapp.domain.repository.CityRepository
import com.example.weatherapp.presentation.WeatherApp
import com.example.weatherapp.presentation.theme.WeatherAppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    @Inject
    lateinit var locationService: LocationService
    
    @Inject
    lateinit var cityRepository: CityRepository
    
    @Inject
    lateinit var geoService: GeoService
    
    private val locationPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions.entries.all { it.value }
        if (granted) {
            // 权限授予，尝试获取位置
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val location = locationService.getCurrentLocation()
                    if (location != null) {
                        handleLocationAcquired(location.latitude, location.longitude)
                    }
                } catch (e: Exception) {
                    // 位置获取失败，使用默认城市
                }
            }
        } else {
            // 权限拒绝，使用默认北京（已在CityRepositoryImpl中插入）
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 检查位置权限
        checkLocationPermission()
        
        setContent {
            WeatherAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    //color = WeatherAppTheme.colorScheme.background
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
            // 已有权限，获取位置
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val location = locationService.getCurrentLocation()
                    if (location != null) {
                        handleLocationAcquired(location.latitude, location.longitude)
                    }
                } catch (e: Exception) {
                    // 位置获取失败，使用默认城市
                }
            }
        } else {
            // 请求权限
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
                val result = geoService.reverseGeocode(latitude, longitude)
                when (result) {
                    is Result.Success -> {
                        val city = result.data
                        // 检查城市是否已存在
                        val existingCityResult = cityRepository.getCityById(city.id)
                        if (existingCityResult is Result.Success) {
                            // 城市已存在，直接设为当前城市
                            cityRepository.setCurrentCity(city.id)
                        } else {
                            // 城市不存在，添加并设为当前城市
                            val addResult = cityRepository.addCity(city)
                            if (addResult is Result.Success) {
                                cityRepository.setCurrentCity(city.id)
                            } else {
                                // 添加失败，使用默认城市（已在CityRepositoryImpl中插入）
                            }
                        }
                    }
                    is Result.Error -> {
                        // 反向地理编码失败，使用默认北京（已在CityRepositoryImpl中插入）
                    }
                    Result.Loading -> {
                        // 不会发生
                    }
                }
            } catch (e: Exception) {
                // 处理异常，使用默认城市
            }
        }
    }
}