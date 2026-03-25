package com.example.weatherapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "forecast")
data class ForecastEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val cityId: String,
    val date: String, // yyyy-MM-dd format
    val highTemp: Double,
    val lowTemp: Double,
    val dayCondition: String,
    val nightCondition: String,
    val dayIcon: String,
    val nightIcon: String,
    val humidity: Int?,
    val windSpeed: Double?,
    val windDirection: Int?,
    val precipitation: Double?,
    val precipitationProb: Int?,
    val sunrise: Long?,
    val sunset: Long?,
    val timestamp: Long = System.currentTimeMillis()
)