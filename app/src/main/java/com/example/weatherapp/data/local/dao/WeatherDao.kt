package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.weatherapp.data.local.entity.CurrentWeatherEntity
import com.example.weatherapp.data.local.entity.ForecastEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    
    // Current Weather operations
    @Query("SELECT * FROM current_weather WHERE cityId = :cityId")
    suspend fun getCurrentWeather(cityId: String): CurrentWeatherEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCurrentWeather(weather: CurrentWeatherEntity)
    
    @Query("DELETE FROM current_weather WHERE cityId = :cityId")
    suspend fun deleteCurrentWeather(cityId: String)
    
    @Query("DELETE FROM current_weather WHERE timestamp < :expiredTime")
    suspend fun deleteWeatherOlderThan(expiredTime: Long)
    
    // Forecast operations
    @Query("SELECT * FROM forecast WHERE cityId = :cityId ORDER BY date ASC")
    fun getForecasts(cityId: String): Flow<List<ForecastEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertForecast(forecast: ForecastEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertForecasts(forecasts: List<ForecastEntity>)
    
    @Query("DELETE FROM forecast WHERE cityId = :cityId")
    suspend fun deleteForecasts(cityId: String)
    
    @Query("DELETE FROM forecast WHERE timestamp < :expiredTime")
    suspend fun deleteForecastsOlderThan(expiredTime: Long)
    
    // Combined operations
    @Transaction
    suspend fun updateWeatherData(
        currentWeather: CurrentWeatherEntity,
        forecasts: List<ForecastEntity>
    ) {
        deleteCurrentWeather(currentWeather.cityId)
        deleteForecasts(currentWeather.cityId)
        
        insertCurrentWeather(currentWeather)
        insertForecasts(forecasts)
    }
    
    // Check if cache is valid (within 3 hours)
    @Query("SELECT timestamp FROM current_weather WHERE cityId = :cityId")
    suspend fun getWeatherTimestamp(cityId: String): Long?
    
    suspend fun isCacheValid(cityId: String, cacheDuration: Long = 3 * 60 * 60 * 1000L): Boolean {
        val timestamp = getWeatherTimestamp(cityId) ?: return false
        return System.currentTimeMillis() - timestamp < cacheDuration
    }
}