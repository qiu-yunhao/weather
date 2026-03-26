package com.example.weatherapp.data.location

import com.example.weatherapp.data.Result
import com.example.weatherapp.data.mapper.WeatherMapper
import com.example.weatherapp.data.remote.api.WeatherApi
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.presentation.localization.AppLocale
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Singleton
class GeoService @Inject constructor(
    private val weatherApi: WeatherApi
) {

    suspend fun reverseGeocode(latitude: Double, longitude: Double): Result<City> {
        return withContext(Dispatchers.IO) {
            try {
                val locationStr = "$longitude,$latitude"
                val response = weatherApi.searchCities(locationStr, AppLocale.currentLanguageCode())

                if (response.code == "200" && response.locations != null && response.locations.isNotEmpty()) {
                    val city = WeatherMapper.toCity(response.locations[0])
                    Result.Success(city)
                } else {
                    Result.Error(Exception("Reverse geocoding failed: ${response.code}"))
                }
            } catch (e: Exception) {
                Result.Error(e)
            }
        }
    }
}
