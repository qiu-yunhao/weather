package com.example.weatherapp.domain.model

data class Weather(
    val current: CurrentWeather? = null,
    val dailyForecasts: List<DailyForecast> = emptyList(),
    val hourlyForecasts: List<HourlyForecast> = emptyList(),
    val airQuality: AirQuality? = null,
    val lifeIndices: List<LifeIndex> = emptyList()
) {
    data class CurrentWeather(
        val cityId: String,
        val temperature: Double,
        val feelsLike: Double,
        val humidity: Int,
        val windSpeed: Double,
        val windDirection: Int?,
        val windScale: String?,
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
        val airQualityIndex: Int?,
        val precipitation1h: Double?,
        val precipitation24h: Double?,
        val updateTime: String,
        val timestamp: Long = System.currentTimeMillis()
    )
    
    data class DailyForecast(
        val cityId: String,
        val date: String, // yyyy-MM-dd
        val maxTemp: Double,
        val minTemp: Double,
        val dayCondition: String,
        val nightCondition: String,
        val dayIcon: String,
        val nightIcon: String,
        val humidity: Int?,
        val windSpeed: Double?,
        val windDirection: String?,
        val precipitation: Double?,
        val precipitationProb: Int?,
        val sunrise: String?,
        val sunset: String?,
        val moonrise: String?,
        val moonset: String?,
        val timestamp: Long = System.currentTimeMillis()
    )
    
    data class HourlyForecast(
        val cityId: String,
        val time: String, // ISO时间格式
        val temperature: Double,
        val feelsLike: Double?,
        val humidity: Int?,
        val windSpeed: Double?,
        val windDirection: String?,
        val pressure: Double?,
        val cloudCover: Int?,
        val weatherCondition: String,
        val iconCode: String,
        val precipitation: Double?,
        val precipitationProb: Int?,
        val timestamp: Long = System.currentTimeMillis()
    )
    
    data class AirQuality(
        val cityId: String,
        val aqi: Int,
        val category: String,
        val primaryPollutant: String?,
        val pm10: Double?,
        val pm2p5: Double?,
        val no2: Double?,
        val so2: Double?,
        val co: Double?,
        val o3: Double?,
        val timestamp: Long = System.currentTimeMillis()
    )
    
    data class LifeIndex(
        val cityId: String,
        val date: String,
        val type: String,
        val name: String,
        val level: String,
        val category: String,
        val description: String,
        val timestamp: Long = System.currentTimeMillis()
    )
}