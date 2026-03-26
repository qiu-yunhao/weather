package com.example.weatherapp.data.repository.impl

import android.content.Context
import com.example.weatherapp.R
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
import com.example.weatherapp.presentation.localization.AppLocale
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@Singleton
class CityRepositoryImpl @Inject constructor(
    private val cityDao: CityDao,
    private val weatherApi: WeatherApi,
    private val preferencesManager: PreferencesManager,
    @ApplicationContext private val appContext: Context
) : CityRepository {

    init {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                ensureDefaultCity()
                refreshLocalizedCities()
            } catch (_: Exception) {
            }
        }
    }

    override fun getSavedCities(): Flow<List<City>> {
        return cityDao.getAllCities().map(CityMapper::toDomainList)
    }

    override suspend fun getCityById(cityId: String): Result<City> {
        return try {
            val entity = cityDao.getCityById(cityId)
            if (entity != null) {
                Result.Success(CityMapper.toDomain(entity))
            } else {
                Result.Error(Exception(appContext.getString(R.string.error_city_not_found)))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun getCurrentCity(): Result<City?> {
        return try {
            Result.Success(cityDao.getCurrentCity()?.let(CityMapper::toDomain))
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun addCity(city: City): Result<Unit> {
        return try {
            val existingEntity = cityDao.getCityById(city.id)
            if (existingEntity != null) {
                cityDao.updateCity(
                    existingEntity.copy(
                        name = city.name,
                        country = city.country,
                        adminArea = city.adminArea,
                        latitude = city.latitude,
                        longitude = city.longitude
                    )
                )
            } else {
                cityDao.insertCity(CityMapper.toEntity(city))
            }
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun deleteCity(cityId: String): Result<Unit> {
        return try {
            cityDao.deleteCityById(cityId)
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
            cityDao.updateCity(CityMapper.toEntity(city))
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun setCurrentCity(cityId: String): Result<Unit> {
        return try {
            cityDao.clearCurrentCity()
            cityDao.setCurrentCity(cityId)
            preferencesManager.setCurrentCityId(cityId)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun searchCities(query: String): Result<List<City>> {
        return try {
            val response = weatherApi.searchCities(query, AppLocale.currentLanguageCode())
            if (response.code == "200" && response.locations != null) {
                val cities = response.locations.map { location: SearchCityResponse.CityLocation ->
                    WeatherMapper.toCity(location)
                }
                Result.Success(cities)
            } else {
                Result.Error(Exception(appContext.getString(R.string.error_search_failed_code, response.code)))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun refreshLocalizedCities() {
        val currentLanguage = AppLocale.currentLanguageCode()
        val savedLanguage = preferencesManager.appLanguage.first()
        val targetLanguage = if (savedLanguage.isBlank()) currentLanguage else savedLanguage

        val cities = cityDao.getAllCitiesSnapshot()
        if (cities.isEmpty()) return

        cities.forEach { city ->
            val localized = fetchLocalizedCity(city, targetLanguage) ?: return@forEach
            cityDao.updateCity(
                city.copy(
                    name = localized.name,
                    country = localized.country,
                    adminArea = localized.adminArea
                )
            )
        }
    }

    override suspend fun getCityCount(): Int {
        return try {
            cityDao.getCityCount()
        } catch (_: Exception) {
            0
        }
    }

    private suspend fun ensureDefaultCity() {
        if (cityDao.getCityCount() == 0) {
            val defaultCity = localizedDefaultCity()
            cityDao.insertCity(defaultCity)
            preferencesManager.setCurrentCityId(defaultCity.id)
            return
        }

        val defaultCity = cityDao.getCityById(DEFAULT_CITY_ID) ?: return
        cityDao.updateCity(
            defaultCity.copy(
                name = localizedDefaultCity().name,
                adminArea = localizedDefaultCity().adminArea
            )
        )
    }

    private suspend fun fetchLocalizedCity(city: CityEntity, language: String): City? {
        return try {
            val response = weatherApi.searchCities(
                location = "${city.longitude},${city.latitude}",
                language = language
            )
            response.locations?.firstOrNull()?.let(WeatherMapper::toCity)
        } catch (_: Exception) {
            null
        }
    }

    private fun localizedDefaultCity(): CityEntity {
        val isChinese = AppLocale.currentLanguageCode() == "zh"
        return CityEntity(
            id = DEFAULT_CITY_ID,
            name = if (isChinese) "北京" else "Beijing",
            country = if (isChinese) "中国" else "CN",
            adminArea = if (isChinese) "北京" else "Beijing",
            latitude = 39.9042,
            longitude = 116.4074,
            isCurrent = true,
            addedAt = System.currentTimeMillis(),
            orderIndex = 0
        )
    }

    private companion object {
        const val DEFAULT_CITY_ID = "101010100"
    }
}
