package com.example.weatherapp.domain.usecase.city

import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.repository.CityRepository
import javax.inject.Inject

class AddCityUseCase @Inject constructor(
    private val cityRepository: CityRepository
) {
    suspend operator fun invoke(city: City): Result<Unit> {
        return cityRepository.addCity(city)
    }
}