package com.example.weatherapp.domain.usecase.weather

import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

class GetDailyForecastUseCase @Inject constructor(
    private val weatherRepository: WeatherRepository
) {
    suspend operator fun invoke(
        cityId: String,
        forceRefresh: Boolean = false
    ): Result<List<Weather.DailyForecast>> {
        return weatherRepository.getDailyForecast(cityId, forceRefresh)
    }
}