package com.example.weatherapp.data.repository.impl

import com.example.weatherapp.data.Result
import com.example.weatherapp.data.local.dao.WeatherDao
import com.example.weatherapp.data.mapper.WeatherMapper
import com.example.weatherapp.data.remote.api.WeatherApi
import com.example.weatherapp.data.remote.api.response.AirQualityResponse
import com.example.weatherapp.data.remote.api.response.CurrentWeatherResponse
import com.example.weatherapp.data.remote.api.response.ForecastResponse
import com.example.weatherapp.data.remote.api.response.IndicesResponse
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeatherRepositoryImpl @Inject constructor(
    private val weatherApi: WeatherApi,
    private val weatherDao: WeatherDao,
) : WeatherRepository {
    
    private companion object {
        const val CACHE_DURATION = 3 * 60 * 60 * 1000L // 3小时
    }
    
    override suspend fun getCurrentWeather(
        cityId: String,
        forceRefresh: Boolean
    ): Result<Weather.CurrentWeather> {
        return try {
            // 检查缓存是否有效
            if (!forceRefresh && weatherDao.isCacheValid(cityId, CACHE_DURATION)) {
                val cached = weatherDao.getCurrentWeather(cityId)
                if (cached != null) {
                    return Result.Success(WeatherMapper.toCurrentWeather(cached))
                }
            }
            
            // 从网络获取
            val response = weatherApi.getCurrentWeather(cityId)
            if (response.code == "200" && response.now != null) {
                val entity = WeatherMapper.toCurrentWeatherEntity(cityId, response)
                if (entity != null) {
                    weatherDao.insertCurrentWeather(entity)
                    val domain = WeatherMapper.toCurrentWeather(entity)
                    return Result.Success(domain)
                } else {
                    Result.Error(Exception("数据解析错误"))
                }
            } else {
                // 网络失败时尝试返回缓存（即使过期）
                val cached = weatherDao.getCurrentWeather(cityId)
                if (cached != null) {
                    return Result.Success(WeatherMapper.toCurrentWeather(cached))
                } else {
                    Result.Error(Exception("API错误: ${response.code}"))
                }
            }
        } catch (e: Exception) {
            // 异常时尝试返回缓存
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
            // 检查缓存是否有效
            if (!forceRefresh && weatherDao.isCacheValid(cityId, CACHE_DURATION)) {
                val cached = weatherDao.getForecasts(cityId).firstOrNull()
                if (!cached.isNullOrEmpty()) {
                    val domain = cached.map { WeatherMapper.toDailyForecast(it) }
                    return Result.Success(domain)
                }
            }
            
            // 从网络获取
            val response = weatherApi.get7DayForecast(cityId)
            if (response.code == "200" && response.dailyForecasts != null) {
                val entities = WeatherMapper.toForecastEntities(cityId, response)
                weatherDao.insertForecasts(entities)
                val domain = entities.map { WeatherMapper.toDailyForecast(it) }
                return Result.Success(domain)
            } else {
                // 网络失败时尝试返回缓存
                val cached = weatherDao.getForecasts(cityId).firstOrNull()
                if (!cached.isNullOrEmpty()) {
                    val domain = cached.map { WeatherMapper.toDailyForecast(it) }
                    return Result.Success(domain)
                } else {
                    Result.Error(Exception("API错误: ${response.code}"))
                }
            }
        } catch (e: Exception) {
            // 异常时尝试返回缓存
            val cached = weatherDao.getForecasts(cityId).firstOrNull()
            if (!cached.isNullOrEmpty()) {
                val domain = cached.map { WeatherMapper.toDailyForecast(it) }
                Result.Success(domain)
            } else {
                Result.Error(e)
            }
        }
    }
    
    override suspend fun getHourlyForecast(
        cityId: String,
        forceRefresh: Boolean
    ): Result<List<Weather.HourlyForecast>> {
        // TODO: 实现24小时预报
        return Result.Success(emptyList())
    }
    
    override suspend fun getAirQuality(
        cityId: String,
        forceRefresh: Boolean
    ): Result<Weather.AirQuality?> {
        return try {
            // 检查缓存是否有效
            if (!forceRefresh && weatherDao.isCacheValid(cityId, CACHE_DURATION)) {
                // TODO: 从数据库获取空气质量缓存
            }
            
            // 从网络获取
            val response = weatherApi.getAirQuality(cityId)
            if (response.code == "200") {
                val domain = WeatherMapper.toAirQuality(cityId, response)
                return Result.Success(domain)
            } else {
                Result.Error(Exception("API错误: ${response.code}"))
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
            // 检查缓存是否有效
            if (!forceRefresh && weatherDao.isCacheValid(cityId, CACHE_DURATION)) {
                // TODO: 从数据库获取生活指数缓存
            }
            
            // 从网络获取
            val response = weatherApi.getDailyIndices(cityId)
            if (response.code == "200") {
                val domain = WeatherMapper.toLifeIndices(cityId, response)
                return Result.Success(domain)
            } else {
                Result.Error(Exception("API错误: ${response.code}"))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    
    override suspend fun updateWeatherData(cityId: String): Result<Unit> {
        return try {
            // 强制刷新所有数据
            getCurrentWeather(cityId, forceRefresh = true)
            getDailyForecast(cityId, forceRefresh = true)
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
        // TODO: 实现观察当前天气的Flow
        return kotlinx.coroutines.flow.flowOf(null)
    }
    
    override fun observeDailyForecast(cityId: String): Flow<List<Weather.DailyForecast>> {
        return weatherDao.getForecasts(cityId).map { entities ->
            entities.map { WeatherMapper.toDailyForecast(it) }
        }
    }
    
    override fun observeHourlyForecast(cityId: String): Flow<List<Weather.HourlyForecast>> {
        // TODO: 实现观察小时预报的Flow
        return kotlinx.coroutines.flow.flowOf(emptyList())
    }
}