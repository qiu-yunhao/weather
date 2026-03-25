package com.example.weatherapp.data.remote.api.response

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ForecastResponse(
    @Json(name = "code")
    val code: String,
    
    @Json(name = "daily")
    val dailyForecasts: List<DailyForecast>?,
    
    @Json(name = "hourly")
    val hourlyForecasts: List<HourlyForecast>?
) {
    @JsonClass(generateAdapter = true)
    data class DailyForecast(
        @Json(name = "fxDate")
        val date: String,
        
        @Json(name = "tempMax")
        val maxTemp: String,
        
        @Json(name = "tempMin")
        val minTemp: String,
        
        @Json(name = "textDay")
        val dayCondition: String,
        
        @Json(name = "textNight")
        val nightCondition: String,
        
        @Json(name = "iconDay")
        val dayIcon: String,
        
        @Json(name = "iconNight")
        val nightIcon: String,
        
        @Json(name = "humidity")
        val humidity: String?,
        
        @Json(name = "windSpeedDay")
        val windSpeedDay: String?,
        
        @Json(name = "windDirDay")
        val windDirectionDay: String?,
        
        @Json(name = "precip")
        val precipitation: String?,
        
        @Json(name = "precipProb")
        val precipitationProb: String?,
        
        @Json(name = "sunrise")
        val sunrise: String?,
        
        @Json(name = "sunset")
        val sunset: String?,
        
        @Json(name = "moonrise")
        val moonrise: String?,
        
        @Json(name = "moonset")
        val moonset: String?
    )
    
    @JsonClass(generateAdapter = true)
    data class HourlyForecast(
        @Json(name = "fxTime")
        val time: String,
        
        @Json(name = "temp")
        val temperature: String,
        
        @Json(name = "feelsLike")
        val feelsLike: String?,
        
        @Json(name = "humidity")
        val humidity: String?,
        
        @Json(name = "windSpeed")
        val windSpeed: String?,
        
        @Json(name = "windDir")
        val windDirection: String?,
        
        @Json(name = "pressure")
        val pressure: String?,
        
        @Json(name = "cloud")
        val cloudCover: String?,
        
        @Json(name = "text")
        val weatherCondition: String,
        
        @Json(name = "icon")
        val iconCode: String,
        
        @Json(name = "precip")
        val precipitation: String?,
        
        @Json(name = "pop")
        val precipitationProb: String?
    )
}