package com.example.weatherapp.data.location

import com.example.weatherapp.data.Result
import com.example.weatherapp.data.mapper.WeatherMapper
import com.example.weatherapp.data.remote.api.WeatherApi
import com.example.weatherapp.domain.model.City
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GeoService @Inject constructor(
    private val weatherApi: WeatherApi
) {
    
    suspend fun reverseGeocode(latitude: Double, longitude: Double): Result<City> {
        return withContext(Dispatchers.IO) {
            try {
                val locationStr = "$longitude,$latitude"
                val response = weatherApi.searchCities(locationStr)
                
                if (response.code == "200" && response.locations != null && response.locations.isNotEmpty()) {
                    val city = WeatherMapper.toCity(response.locations[0])
                    Result.Success(city)
                } else {
                    Result.Error(Exception("反向地理编码失败: ${response.code}"))
                }
            } catch (e: Exception) {
                Result.Error(e)
            }
        }
    }
}