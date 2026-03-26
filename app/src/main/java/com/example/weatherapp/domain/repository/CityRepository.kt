package com.example.weatherapp.domain.repository

import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.City
import kotlinx.coroutines.flow.Flow

interface CityRepository {
    
    fun getSavedCities(): Flow<List<City>>
    
    suspend fun getCityById(cityId: String): Result<City>
    
    suspend fun getCurrentCity(): Result<City?>
    
    suspend fun addCity(city: City): Result<Unit>
    
    suspend fun deleteCity(cityId: String): Result<Unit>
    
    suspend fun updateCity(city: City): Result<Unit>
    
    suspend fun setCurrentCity(cityId: String): Result<Unit>
    
    suspend fun searchCities(query: String): Result<List<City>>

    suspend fun refreshLocalizedCities()
    
    suspend fun getCityCount(): Int
}
