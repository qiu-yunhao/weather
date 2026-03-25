package com.example.weatherapp.domain.usecase.city

import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.repository.CityRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCitiesUseCase @Inject constructor(
    private val cityRepository: CityRepository
) {
    operator fun invoke(): Flow<List<City>> {
        return cityRepository.getSavedCities()
    }
}