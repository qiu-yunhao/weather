package com.example.weatherapp.data.remote.api

import com.example.weatherapp.data.remote.api.response.AirQualityResponse
import com.example.weatherapp.data.remote.api.response.CurrentWeatherResponse
import com.example.weatherapp.data.remote.api.response.ForecastResponse
import com.example.weatherapp.data.remote.api.response.IndicesResponse
import com.example.weatherapp.data.remote.api.response.SearchCityResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    
    // 实时天气
    @GET("weather/now")
    suspend fun getCurrentWeather(
        @Query("location") location: String
    ): CurrentWeatherResponse
    
    // 7天预报
    @GET("weather/7d")
    suspend fun get7DayForecast(
        @Query("location") location: String
    ): ForecastResponse
    
    // 24小时预报
    @GET("weather/24h")
    suspend fun get24HourForecast(
        @Query("location") location: String
    ): ForecastResponse
    
    // 空气质量
    @GET("air/now")
    suspend fun getAirQuality(
        @Query("location") location: String
    ): AirQualityResponse
    
    // 生活指数
    @GET("indices/1d")
    suspend fun getDailyIndices(
        @Query("location") location: String,
        @Query("type") type: String = "0" // 0:全部指数
    ): IndicesResponse
    
    // 天气预警
    @GET("warning/now")
    suspend fun getWeatherAlerts(
        @Query("location") location: String
    ): Any // TODO: 创建AlertResponse
    
    // 城市搜索
    @GET("city/lookup")
    suspend fun searchCities(
        @Query("location") location: String
    ): SearchCityResponse
}