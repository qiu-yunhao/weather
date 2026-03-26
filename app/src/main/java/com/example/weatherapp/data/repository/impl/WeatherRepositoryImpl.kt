package com.example.weatherapp.data.repository.impl

import android.content.Context
import com.example.weatherapp.R
import com.example.weatherapp.data.Result
import com.example.weatherapp.data.local.dao.CityDao
import com.example.weatherapp.data.local.dao.WeatherDao
import com.example.weatherapp.data.mapper.WeatherMapper
import com.example.weatherapp.data.remote.api.WeatherApi
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.repository.WeatherRepository
import com.example.weatherapp.presentation.localization.AppLocale
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import java.util.Locale

@Singleton
class WeatherRepositoryImpl @Inject constructor(
    private val weatherApi: WeatherApi,
    private val cityDao: CityDao,
    private val weatherDao: WeatherDao,
    @ApplicationContext private val appContext: Context
) : WeatherRepository {

    private companion object {
        const val CACHE_DURATION = 3 * 60 * 60 * 1000L
    }

    override suspend fun getCurrentWeather(
        cityId: String,
        forceRefresh: Boolean
    ): Result<Weather.CurrentWeather> {
        return try {
            if (!forceRefresh && weatherDao.isCacheValid(cityId, CACHE_DURATION)) {
                val cached = weatherDao.getCurrentWeather(cityId)
                if (cached != null) {
                    return Result.Success(WeatherMapper.toCurrentWeather(cached))
                }
            }

            val response = weatherApi.getCurrentWeather(cityId, currentApiLanguage())
            if (response.code == "200" && response.now != null) {
                val entity = WeatherMapper.toCurrentWeatherEntity(cityId, response)
                if (entity != null) {
                    weatherDao.insertCurrentWeather(entity)
                    Result.Success(WeatherMapper.toCurrentWeather(entity))
                } else {
                    Result.Error(Exception(appContext.getString(R.string.error_parse_current_weather)))
                }
            } else {
                val cached = weatherDao.getCurrentWeather(cityId)
                if (cached != null) {
                    Result.Success(WeatherMapper.toCurrentWeather(cached))
                } else {
                    Result.Error(Exception(appContext.getString(R.string.error_api_code, response.code)))
                }
            }
        } catch (e: Exception) {
            val cached = weatherDao.getCurrentWeather(cityId)
            if (cached != null) {
                Result.Success(WeatherMapper.toCurrentWeather(cached))
            } else {
                Result.Error(e)
            }
        }
    }

    override suspend fun getDailyForecast(
        cityId: String,
        forceRefresh: Boolean
    ): Result<List<Weather.DailyForecast>> {
        return try {
            if (!forceRefresh && weatherDao.isCacheValid(cityId, CACHE_DURATION)) {
                val cached = weatherDao.getForecasts(cityId).firstOrNull()
                if (!cached.isNullOrEmpty()) {
                    return Result.Success(cached.map(WeatherMapper::toDailyForecast))
                }
            }

            val response = weatherApi.get7DayForecast(cityId, currentApiLanguage())
            if (response.code == "200" && response.dailyForecasts != null) {
                val entities = WeatherMapper.toForecastEntities(cityId, response)
                weatherDao.insertForecasts(entities)
                Result.Success(entities.map(WeatherMapper::toDailyForecast))
            } else {
                val cached = weatherDao.getForecasts(cityId).firstOrNull()
                if (!cached.isNullOrEmpty()) {
                    Result.Success(cached.map(WeatherMapper::toDailyForecast))
                } else {
                    Result.Error(Exception(appContext.getString(R.string.error_api_code, response.code)))
                }
            }
        } catch (e: Exception) {
            val cached = weatherDao.getForecasts(cityId).firstOrNull()
            if (!cached.isNullOrEmpty()) {
                Result.Success(cached.map(WeatherMapper::toDailyForecast))
            } else {
                Result.Error(e)
            }
        }
    }

    override suspend fun getHourlyForecast(
        cityId: String,
        forceRefresh: Boolean
    ): Result<List<Weather.HourlyForecast>> {
        return try {
            val response = weatherApi.get24HourForecast(cityId, currentApiLanguage())
            if (response.code == "200" && response.hourlyForecasts != null) {
                Result.Success(WeatherMapper.toHourlyForecasts(cityId, response))
            } else {
                Result.Error(Exception(appContext.getString(R.string.error_api_code, response.code)))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun getAirQuality(
        cityId: String,
        forceRefresh: Boolean
    ): Result<Weather.AirQuality?> {
        return try {
            val coordinates = getCityCoordinates(cityId)
                ?: return Result.Error(Exception(appContext.getString(R.string.error_missing_city_coordinates)))

            val response = weatherApi.getAirQuality(
                latitude = coordinates.first,
                longitude = coordinates.second
            )

            if (!response.indexes.isNullOrEmpty()) {
                Result.Success(WeatherMapper.toAirQuality(cityId, response))
            } else {
                Result.Error(Exception(appContext.getString(R.string.error_api_code, response.code ?: "unknown")))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun getLifeIndices(
        cityId: String,
        forceRefresh: Boolean
    ): Result<List<Weather.LifeIndex>> {
        return try {
            val response = weatherApi.getDailyIndices(cityId, currentApiLanguage())
            if (response.code == "200") {
                Result.Success(WeatherMapper.toLifeIndices(cityId, response))
            } else {
                Result.Error(Exception(appContext.getString(R.string.error_api_code, response.code)))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun updateWeatherData(cityId: String): Result<Unit> {
        return try {
            getCurrentWeather(cityId, forceRefresh = true)
            getDailyForecast(cityId, forceRefresh = true)
            getHourlyForecast(cityId, forceRefresh = true)
            getAirQuality(cityId, forceRefresh = true)
            getLifeIndices(cityId, forceRefresh = true)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun cleanExpiredCache() {
        val expiredTime = System.currentTimeMillis() - CACHE_DURATION
        weatherDao.deleteWeatherOlderThan(expiredTime)
        weatherDao.deleteForecastsOlderThan(expiredTime)
    }

    override fun observeCurrentWeather(cityId: String): Flow<Weather.CurrentWeather?> {
        return kotlinx.coroutines.flow.flowOf(null)
    }

    override fun observeDailyForecast(cityId: String): Flow<List<Weather.DailyForecast>> {
        return weatherDao.getForecasts(cityId).map { entities ->
            entities.map(WeatherMapper::toDailyForecast)
        }
    }

    override fun observeHourlyForecast(cityId: String): Flow<List<Weather.HourlyForecast>> {
        return kotlinx.coroutines.flow.flowOf(emptyList())
    }

    private suspend fun getCityCoordinates(cityId: String): Pair<String, String>? {
        val city = cityDao.getCityById(cityId) ?: return null
        return formatCoordinate(city.latitude) to formatCoordinate(city.longitude)
    }

    private fun formatCoordinate(value: Double): String {
        return String.format(Locale.US, "%.4f", value)
    }

    private fun currentApiLanguage(): String = AppLocale.currentLanguageCode()
}
