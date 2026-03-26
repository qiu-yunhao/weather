package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.weatherapp.data.local.entity.CityEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CityDao {
    
    @Query("SELECT * FROM cities ORDER BY orderIndex ASC, addedAt DESC")
    fun getAllCities(): Flow<List<CityEntity>>

    @Query("SELECT * FROM cities ORDER BY orderIndex ASC, addedAt DESC")
    suspend fun getAllCitiesSnapshot(): List<CityEntity>
    
    @Query("SELECT * FROM cities WHERE id = :cityId")
    suspend fun getCityById(cityId: String): CityEntity?
    
    @Query("SELECT * FROM cities WHERE isCurrent = 1 LIMIT 1")
    suspend fun getCurrentCity(): CityEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCity(city: CityEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCities(cities: List<CityEntity>)
    
    @Update
    suspend fun updateCity(city: CityEntity)
    
    @Delete
    suspend fun deleteCity(city: CityEntity)
    
    @Query("DELETE FROM cities WHERE id = :cityId")
    suspend fun deleteCityById(cityId: String)
    
    @Query("UPDATE cities SET isCurrent = 0 WHERE isCurrent = 1")
    suspend fun clearCurrentCity()
    
    @Query("UPDATE cities SET isCurrent = 1 WHERE id = :cityId")
    suspend fun setCurrentCity(cityId: String)
    
    @Query("SELECT COUNT(*) FROM cities")
    suspend fun getCityCount(): Int
}
