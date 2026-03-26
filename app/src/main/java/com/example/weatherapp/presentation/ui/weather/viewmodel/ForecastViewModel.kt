package com.example.weatherapp.presentation.ui.weather.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.R
import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.usecase.city.GetCitiesUseCase
import com.example.weatherapp.domain.usecase.weather.GetAirQualityUseCase
import com.example.weatherapp.domain.usecase.weather.GetDailyForecastUseCase
import com.example.weatherapp.domain.usecase.weather.GetHourlyForecastUseCase
import com.example.weatherapp.domain.usecase.weather.GetLifeIndicesUseCase
import com.example.weatherapp.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ForecastDataState(
    val dailyForecast: UiState<List<Weather.DailyForecast>> = UiState.Loading,
    val hourlyForecast: UiState<List<Weather.HourlyForecast>> = UiState.Loading,
    val airQuality: UiState<Weather.AirQuality?> = UiState.Loading,
    val lifeIndices: UiState<List<Weather.LifeIndex>> = UiState.Loading,
    val currentCity: City? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    val hasError: Boolean get() = errorMessage != null
    val hasData: Boolean get() = dailyForecast is UiState.Success ||
        hourlyForecast is UiState.Success ||
        airQuality is UiState.Success ||
        lifeIndices is UiState.Success
}

@HiltViewModel
class ForecastViewModel @Inject constructor(
    private val getDailyForecastUseCase: GetDailyForecastUseCase,
    private val getHourlyForecastUseCase: GetHourlyForecastUseCase,
    private val getAirQualityUseCase: GetAirQualityUseCase,
    private val getLifeIndicesUseCase: GetLifeIndicesUseCase,
    private val getCitiesUseCase: GetCitiesUseCase,
    @ApplicationContext private val appContext: Context
) : ViewModel() {

    private val _state = MutableStateFlow(ForecastDataState())
    val state: StateFlow<ForecastDataState> = _state.asStateFlow()

    private var currentCityId: String? = null

    init {
        observeCurrentCity()
    }

    private fun observeCurrentCity() {
        viewModelScope.launch {
            getCitiesUseCase().collectLatest { cities ->
                val currentCity = cities.firstOrNull { it.isCurrent } ?: cities.firstOrNull()
                _state.update { it.copy(currentCity = currentCity) }

                if (currentCity != null && currentCity.id != currentCityId) {
                    currentCityId = currentCity.id
                    loadAllData(currentCity.id)
                }
            }
        }
    }

    fun loadAllData(cityId: String, forceRefresh: Boolean = false) {
        _state.update { it.copy(isLoading = true, errorMessage = null) }

        loadDailyForecast(cityId, forceRefresh)
        loadHourlyForecast(cityId, forceRefresh)
        loadAirQuality(cityId, forceRefresh)
        loadLifeIndices(cityId, forceRefresh)
    }

    private fun loadDailyForecast(cityId: String, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            when (val result = getDailyForecastUseCase(cityId, forceRefresh)) {
                is Result.Success -> {
                    _state.update { it.copy(dailyForecast = UiState.Success(result.data)) }
                }

                is Result.Error -> {
                    val errorMessage = result.exception.message ?: appContext.getString(R.string.error_load_daily_forecast)
                    _state.update {
                        it.copy(
                            dailyForecast = UiState.Error(errorMessage) { loadDailyForecast(cityId, true) },
                            errorMessage = errorMessage
                        )
                    }
                }

                Result.Loading -> Unit
            }
            updateLoadingState()
        }
    }

    private fun loadHourlyForecast(cityId: String, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            when (val result = getHourlyForecastUseCase(cityId, forceRefresh)) {
                is Result.Success -> {
                    _state.update { it.copy(hourlyForecast = UiState.Success(result.data)) }
                }

                is Result.Error -> {
                    val errorMessage = result.exception.message ?: appContext.getString(R.string.error_load_hourly_forecast)
                    _state.update {
                        it.copy(
                            hourlyForecast = UiState.Error(errorMessage) { loadHourlyForecast(cityId, true) },
                            errorMessage = errorMessage
                        )
                    }
                }

                Result.Loading -> Unit
            }
            updateLoadingState()
        }
    }

    private fun loadAirQuality(cityId: String, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            when (val result = getAirQualityUseCase(cityId, forceRefresh)) {
                is Result.Success -> {
                    _state.update { it.copy(airQuality = UiState.Success(result.data)) }
                }

                is Result.Error -> {
                    val errorMessage = result.exception.message ?: appContext.getString(R.string.error_load_air_quality)
                    _state.update {
                        it.copy(
                            airQuality = UiState.Error(errorMessage) { loadAirQuality(cityId, true) },
                            errorMessage = errorMessage
                        )
                    }
                }

                Result.Loading -> Unit
            }
            updateLoadingState()
        }
    }

    private fun loadLifeIndices(cityId: String, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            when (val result = getLifeIndicesUseCase(cityId, forceRefresh)) {
                is Result.Success -> {
                    _state.update { it.copy(lifeIndices = UiState.Success(result.data)) }
                }

                is Result.Error -> {
                    val errorMessage = result.exception.message ?: appContext.getString(R.string.error_load_life_indices)
                    _state.update {
                        it.copy(
                            lifeIndices = UiState.Error(errorMessage) { loadLifeIndices(cityId, true) },
                            errorMessage = errorMessage
                        )
                    }
                }

                Result.Loading -> Unit
            }
            updateLoadingState()
        }
    }

    private fun updateLoadingState() {
        val stateValue = _state.value
        val isLoading = stateValue.dailyForecast is UiState.Loading ||
            stateValue.hourlyForecast is UiState.Loading ||
            stateValue.airQuality is UiState.Loading ||
            stateValue.lifeIndices is UiState.Loading

        _state.update { it.copy(isLoading = isLoading) }
    }

    fun refreshData() {
        val cityId = currentCityId
        if (cityId != null) {
            loadAllData(cityId, true)
        }
    }

    fun retry() {
        val cityId = currentCityId
        if (cityId != null) {
            loadAllData(cityId, true)
        } else {
            observeCurrentCity()
        }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }
}
