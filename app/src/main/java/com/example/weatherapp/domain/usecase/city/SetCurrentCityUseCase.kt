package com.example.weatherapp.domain.usecase.city

import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.repository.CityRepository
import javax.inject.Inject

class SetCurrentCityUseCase @Inject constructor(
    private val cityRepository: CityRepository
) {
    suspend operator fun invoke(cityId: String): Result<Unit> {
        return cityRepository.setCurrentCity(cityId)
    }
}