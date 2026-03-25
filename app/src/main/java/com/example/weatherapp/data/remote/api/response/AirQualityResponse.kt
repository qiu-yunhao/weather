package com.example.weatherapp.data.remote.api.response

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AirQualityResponse(
    @Json(name = "code")
    val code: String,
    
    @Json(name = "now")
    val airQualityNow: AirQualityData?
) {
    @JsonClass(generateAdapter = true)
    data class AirQualityData(
        @Json(name = "aqi")
        val aqi: String,
        
        @Json(name = "category")
        val category: String,
        
        @Json(name = "primary")
        val primaryPollutant: String?,
        
        @Json(name = "pm10")
        val pm10: String?,
        
        @Json(name = "pm2p5")
        val pm2p5: String?,
        
        @Json(name = "no2")
        val no2: String?,
        
        @Json(name = "so2")
        val so2: String?,
        
        @Json(name = "co")
        val co: String?,
        
        @Json(name = "o3")
        val o3: String?
    )
}