package com.example.weatherapp.data.remote.api

import com.example.weatherapp.data.remote.api.response.AirQualityResponse
import com.example.weatherapp.data.remote.api.response.CurrentWeatherResponse
import com.example.weatherapp.data.remote.api.response.ForecastResponse
import com.example.weatherapp.data.remote.api.response.IndicesResponse
import com.example.weatherapp.data.remote.api.response.SearchCityResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface WeatherApi {

    @GET("v7/weather/now")
    suspend fun getCurrentWeather(
        @Query("location") location: String,
        @Query("lang") language: String
    ): CurrentWeatherResponse

    @GET("v7/weather/7d")
    suspend fun get7DayForecast(
        @Query("location") location: String,
        @Query("lang") language: String
    ): ForecastResponse

    @GET("v7/weather/24h")
    suspend fun get24HourForecast(
        @Query("location") location: String,
        @Query("lang") language: String
    ): ForecastResponse

    @GET("airquality/v1/current/{latitude}/{longitude}")
    suspend fun getAirQuality(
        @Path("latitude") latitude: String,
        @Path("longitude") longitude: String
    ): AirQualityResponse

    @GET("v7/indices/1d")
    suspend fun getDailyIndices(
        @Query("location") location: String,
        @Query("lang") language: String,
        @Query("type") type: String = "1,2,3,5,9"
    ): IndicesResponse

    @GET("v7/warning/now")
    suspend fun getWeatherAlerts(
        @Query("location") location: String
    ): Any

    @GET("geo/v2/city/lookup")
    suspend fun searchCities(
        @Query("location") location: String,
        @Query("lang") language: String
    ): SearchCityResponse
}
