package com.example.weatherapp.data.remote.api.response

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CurrentWeatherResponse(
    @Json(name = "code")
    val code: String,
    
    @Json(name = "now")
    val now: CurrentWeatherData?,
    
    @Json(name = "updateTime")
    val updateTime: String?
) {
    @JsonClass(generateAdapter = true)
    data class CurrentWeatherData(
        @Json(name = "temp")
        val temperature: String,
        
        @Json(name = "feelsLike")
        val feelsLike: String,
        
        @Json(name = "humidity")
        val humidity: String,
        
        @Json(name = "windSpeed")
        val windSpeed: String,
        
        @Json(name = "windDir")
        val windDirection: String,
        
        @Json(name = "windScale")
        val windScale: String,
        
        @Json(name = "pressure")
        val pressure: String,
        
        @Json(name = "vis")
        val visibility: String?,
        
        @Json(name = "cloud")
        val cloudCover: String?,
        
        @Json(name = "text")
        val weatherCondition: String,
        
        @Json(name = "icon")
        val iconCode: String,
        
        @Json(name = "dew")
        val dewPoint: String?
    )
}