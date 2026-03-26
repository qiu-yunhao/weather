package com.example.weatherapp.data.mapper

import com.example.weatherapp.data.local.entity.CurrentWeatherEntity
import com.example.weatherapp.data.local.entity.ForecastEntity
import com.example.weatherapp.data.remote.api.response.AirQualityResponse
import com.example.weatherapp.data.remote.api.response.CurrentWeatherResponse
import com.example.weatherapp.data.remote.api.response.ForecastResponse
import com.example.weatherapp.data.remote.api.response.IndicesResponse
import com.example.weatherapp.data.remote.api.response.SearchCityResponse
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.model.Weather
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object WeatherMapper {
    
    // API Response → Entity
    fun toCurrentWeatherEntity(
        cityId: String,
        response: CurrentWeatherResponse
    ): CurrentWeatherEntity? {
        val weatherData = response.now ?: return null
        
        return CurrentWeatherEntity(
            cityId = cityId,
            temperature = weatherData.temperature.toDoubleOrNull() ?: 0.0,
            feelsLike = weatherData.feelsLike.toDoubleOrNull() ?: 0.0,
            humidity = weatherData.humidity.toIntOrNull() ?: 0,
            windSpeed = weatherData.windSpeed.toDoubleOrNull() ?: 0.0,
            windDirection = weatherData.windDirection.toIntOrNull(),
            pressure = weatherData.pressure.toDoubleOrNull() ?: 1013.0,
            visibility = weatherData.visibility?.toIntOrNull(),
            cloudCover = weatherData.cloudCover?.toIntOrNull(),
            weatherCondition = weatherData.weatherCondition,
            iconCode = weatherData.iconCode,
            sunrise = 0L, // TODO: 从其他API获取
            sunset = 0L, // TODO: 从其他API获取
            moonrise = null,
            moonset = null,
            uvIndex = null,
            airQuality = null,
            precipitation1h = null,
            precipitation24h = null,
            timestamp = System.currentTimeMillis(),
            lastUpdated = parseDate(response.updateTime) ?: System.currentTimeMillis()
        )
    }
    
    fun toForecastEntities(
        cityId: String,
        response: ForecastResponse
    ): List<ForecastEntity> {
        return response.dailyForecasts?.map { forecast ->
            ForecastEntity(
                cityId = cityId,
                date = forecast.date,
                highTemp = forecast.maxTemp.toDoubleOrNull() ?: 0.0,
                lowTemp = forecast.minTemp.toDoubleOrNull() ?: 0.0,
                dayCondition = forecast.dayCondition,
                nightCondition = forecast.nightCondition,
                dayIcon = forecast.dayIcon,
                nightIcon = forecast.nightIcon,
                humidity = forecast.humidity?.toIntOrNull(),
                windSpeed = forecast.windSpeedDay?.toDoubleOrNull(),
                windDirection = forecast.windDirectionDay?.toIntOrNull(),
                precipitation = forecast.precipitation?.toDoubleOrNull(),
                precipitationProb = forecast.precipitationProb?.toIntOrNull(),
                sunrise = forecast.sunrise?.toLongOrNull(),
                sunset = forecast.sunset?.toLongOrNull(),
                timestamp = System.currentTimeMillis()
            )
        } ?: emptyList()
    }
    
    // Entity → Domain Model
    fun toCurrentWeather(entity: CurrentWeatherEntity): Weather.CurrentWeather {
        return Weather.CurrentWeather(
            cityId = entity.cityId,
            temperature = entity.temperature,
            feelsLike = entity.feelsLike,
            humidity = entity.humidity,
            windSpeed = entity.windSpeed,
            windDirection = entity.windDirection,
            windScale = null, // 需要计算
            pressure = entity.pressure,
            visibility = entity.visibility,
            cloudCover = entity.cloudCover,
            weatherCondition = entity.weatherCondition,
            iconCode = entity.iconCode,
            sunrise = entity.sunrise,
            sunset = entity.sunset,
            moonrise = entity.moonrise,
            moonset = entity.moonset,
            uvIndex = entity.uvIndex,
            airQualityIndex = entity.airQuality,
            precipitation1h = entity.precipitation1h,
            precipitation24h = entity.precipitation24h,
            updateTime = formatDate(entity.lastUpdated),
            timestamp = entity.timestamp
        )
    }
    
    fun toDailyForecast(entity: ForecastEntity): Weather.DailyForecast {
        return Weather.DailyForecast(
            cityId = entity.cityId,
            date = entity.date,
            maxTemp = entity.highTemp,
            minTemp = entity.lowTemp,
            dayCondition = entity.dayCondition,
            nightCondition = entity.nightCondition,
            dayIcon = entity.dayIcon,
            nightIcon = entity.nightIcon,
            humidity = entity.humidity,
            windSpeed = entity.windSpeed,
            windDirection = entity.windDirection?.toString(),
            precipitation = entity.precipitation,
            precipitationProb = entity.precipitationProb,
            sunrise = entity.sunrise?.toString(),
            sunset = entity.sunset?.toString(),
            moonrise = null,
            moonset = null,
            timestamp = entity.timestamp
        )
    }

    fun toHourlyForecasts(
        cityId: String,
        response: ForecastResponse
    ): List<Weather.HourlyForecast> {
        return response.hourlyForecasts?.map { forecast ->
            Weather.HourlyForecast(
                cityId = cityId,
                time = forecast.time,
                temperature = forecast.temperature.toDoubleOrNull() ?: 0.0,
                feelsLike = forecast.feelsLike?.toDoubleOrNull(),
                humidity = forecast.humidity?.toIntOrNull(),
                windSpeed = forecast.windSpeed?.toDoubleOrNull(),
                windDirection = forecast.windDirection,
                pressure = forecast.pressure?.toDoubleOrNull(),
                cloudCover = forecast.cloudCover?.toIntOrNull(),
                weatherCondition = forecast.weatherCondition,
                iconCode = forecast.iconCode,
                precipitation = forecast.precipitation?.toDoubleOrNull(),
                precipitationProb = forecast.precipitationProb?.toIntOrNull(),
                timestamp = System.currentTimeMillis()
            )
        } ?: emptyList()
    }
    
    // API Response → Domain Model (直接转换，不经过Entity)
    fun toCity(location: SearchCityResponse.CityLocation): City {
        return City(
            id = location.id,
            name = location.name,
            country = location.country,
            adminArea = location.adminArea1 ?: location.adminArea2,
            latitude = location.latitude.toDoubleOrNull() ?: 0.0,
            longitude = location.longitude.toDoubleOrNull() ?: 0.0,
            isCurrent = false,
            addedAt = System.currentTimeMillis(),
            orderIndex = 0
        )
    }
    
    fun toAirQuality(
        cityId: String,
        response: AirQualityResponse
    ): Weather.AirQuality? {
        val airQualityIndex = response.indexes
            ?.firstOrNull { it.code.equals("overall", ignoreCase = true) }
            ?: response.indexes?.firstOrNull()

        if (airQualityIndex == null) return null

        val pollutantValues = response.pollutants.orEmpty().associateBy(
            keySelector = { it.code?.lowercase(Locale.US).orEmpty() },
            valueTransform = { it.concentration?.value }
        )

        return Weather.AirQuality(
            cityId = cityId,
            aqi = airQualityIndex.aqi ?: airQualityIndex.aqiDisplay?.toIntOrNull() ?: 0,
            category = airQualityIndex.category ?: airQualityIndex.level.orEmpty(),
            primaryPollutant = airQualityIndex.primaryPollutant?.fullName
                ?: airQualityIndex.primaryPollutant?.name
                ?: airQualityIndex.primaryPollutant?.code,
            pm10 = pollutantValues["pm10"],
            pm2p5 = pollutantValues["pm2p5"],
            no2 = pollutantValues["no2"],
            so2 = pollutantValues["so2"],
            co = pollutantValues["co"],
            o3 = pollutantValues["o3"],
            timestamp = System.currentTimeMillis()
        )
    }
    
    fun toLifeIndices(
        cityId: String,
        response: IndicesResponse
    ): List<Weather.LifeIndex> {
        return response.dailyIndices?.map { index ->
            Weather.LifeIndex(
                cityId = cityId,
                date = index.date,
                type = index.type,
                name = index.name,
                level = index.level,
                category = index.category,
                description = index.description,
                timestamp = System.currentTimeMillis()
            )
        } ?: emptyList()
    }
    
    // Utility methods
    private fun parseDate(dateString: String?): Long? {
        if (dateString.isNullOrEmpty()) return null
        
        return try {
            // 尝试解析ISO格式时间
            val formatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.getDefault())
            formatter.parse(dateString)?.time
        } catch (e: Exception) {
            null
        }
    }
    
    private fun formatDate(timestamp: Long): String {
        return try {
            val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            formatter.format(Date(timestamp))
        } catch (e: Exception) {
            ""
        }
    }
}
