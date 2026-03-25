package com.example.weatherapp.data.repository.impl

import com.example.weatherapp.data.Result
import com.example.weatherapp.data.local.PreferencesManager
import com.example.weatherapp.data.local.dao.CityDao
import com.example.weatherapp.data.local.entity.CityEntity
import com.example.weatherapp.data.mapper.CityMapper
import com.example.weatherapp.data.mapper.WeatherMapper
import com.example.weatherapp.data.remote.api.WeatherApi
import com.example.weatherapp.data.remote.api.response.SearchCityResponse
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.repository.CityRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CityRepositoryImpl @Inject constructor(
    private val cityDao: CityDao,
    private val weatherApi: WeatherApi,
    private val preferencesManager: PreferencesManager
) : CityRepository {
    
    init {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                if (cityDao.getCityCount() == 0) {
                    val defaultCity = CityEntity(
                        id = "101010100",
                        name = "北京市",
                        country = "CN",
                        adminArea = "北京",
                        latitude = 39.9042,
                        longitude = 116.4074,
                        isCurrent = true,
                        addedAt = System.currentTimeMillis(),
                        orderIndex = 0
                    )
                    cityDao.insertCity(defaultCity)
                    preferencesManager.setCurrentCityId(defaultCity.id)
                }
            } catch (e: Exception) {
                // 初始化失败不影响应用启动
            }
        }
    }
    
    override fun getSavedCities(): Flow<List<City>> {
        return cityDao.getAllCities().map { entities ->
            CityMapper.toDomainList(entities)
        }
    }
    
    override suspend fun getCityById(cityId: String): Result<City> {
        return try {
            val entity = cityDao.getCityById(cityId)
            if (entity != null) {
                Result.Success(CityMapper.toDomain(entity))
            } else {
                Result.Error(Exception("城市不存在"))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    
    override suspend fun getCurrentCity(): Result<City?> {
        return try {
            val entity = cityDao.getCurrentCity()
            if (entity != null) {
                Result.Success(CityMapper.toDomain(entity))
            } else {
                Result.Success(null)
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    
    override suspend fun addCity(city: City): Result<Unit> {
        return try {
            val existingEntity = cityDao.getCityById(city.id)
            if (existingEntity != null) {
                // 城市已存在，更新可更改字段，保留原有状态
                val updatedEntity = existingEntity.copy(
                    name = city.name,
                    country = city.country,
                    adminArea = city.adminArea,
                    latitude = city.latitude,
                    longitude = city.longitude
                    // 保留原有的 isCurrent, addedAt, orderIndex
                )
                cityDao.updateCity(updatedEntity)
            } else {
                // 城市不存在，插入新记录
                val entity = CityMapper.toEntity(city)
                cityDao.insertCity(entity)
            }
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    
    override suspend fun deleteCity(cityId: String): Result<Unit> {
        return try {
            cityDao.deleteCityById(cityId)
            // 如果删除的是当前城市，清除当前城市设置
            preferencesManager.currentCityId.first()?.let { currentId ->
                if (currentId == cityId) {
                    preferencesManager.setCurrentCityId(null)
                }
            }
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    
    override suspend fun updateCity(city: City): Result<Unit> {
        return try {
            val entity = CityMapper.toEntity(city)
            cityDao.updateCity(entity)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    
    override suspend fun setCurrentCity(cityId: String): Result<Unit> {
        return try {
            // 清除之前的当前城市标记
            cityDao.clearCurrentCity()
            // 设置新的当前城市
            cityDao.setCurrentCity(cityId)
            // 更新偏好设置
            preferencesManager.setCurrentCityId(cityId)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }



    override suspend fun searchCities(query: String): Result<List<City>> {
        return try {
            val response = weatherApi.searchCities(query)
            if (response.code == "200" && response.locations != null) {
                val cities = response.locations.map { location: SearchCityResponse.CityLocation ->
                    WeatherMapper.toCity(location)
                }
                Result.Success(cities)
            } else {
                Result.Error(Exception("搜索失败: ${response.code}"))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
    
    override suspend fun getCityCount(): Int {
        return try {
            cityDao.getCityCount()
        } catch (e: Exception) {
            0
        }
    }
}