package com.example.weatherapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "current_weather")
data class CurrentWeatherEntity(
    @PrimaryKey
    val cityId: String,
    val temperature: Double,
    val feelsLike: Double,
    val humidity: Int,
    val windSpeed: Double,
    val windDirection: Int?,
    val pressure: Double,
    val visibility: Int?,
    val cloudCover: Int?,
    val weatherCondition: String,
    val iconCode: String,
    val sunrise: Long,
    val sunset: Long,
    val moonrise: Long?,
    val moonset: Long?,
    val uvIndex: Int?,
    val airQuality: Int?,
    val precipitation1h: Double?,
    val precipitation24h: Double?,
    val timestamp: Long = System.currentTimeMillis(),
    val lastUpdated: Long = System.currentTimeMillis()
)