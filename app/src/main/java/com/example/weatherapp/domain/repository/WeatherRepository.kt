package com.example.weatherapp.domain.repository

import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.Weather
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    
    suspend fun getCurrentWeather(cityId: String, forceRefresh: Boolean = false): Result<Weather.CurrentWeather>
    
    suspend fun getDailyForecast(cityId: String, forceRefresh: Boolean = false): Result<List<Weather.DailyForecast>>
    
    suspend fun getHourlyForecast(cityId: String, forceRefresh: Boolean = false): Result<List<Weather.HourlyForecast>>
    
    suspend fun getAirQuality(cityId: String, forceRefresh: Boolean = false): Result<Weather.AirQuality?>
    
    suspend fun getLifeIndices(cityId: String, forceRefresh: Boolean = false): Result<List<Weather.LifeIndex>>
    
    suspend fun updateWeatherData(cityId: String): Result<Unit>
    
    suspend fun cleanExpiredCache()
    
    fun observeCurrentWeather(cityId: String): Flow<Weather.CurrentWeather?>
    
    fun observeDailyForecast(cityId: String): Flow<List<Weather.DailyForecast>>
    
    fun observeHourlyForecast(cityId: String): Flow<List<Weather.HourlyForecast>>
}