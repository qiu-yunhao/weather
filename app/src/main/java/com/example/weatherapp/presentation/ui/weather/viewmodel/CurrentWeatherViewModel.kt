package com.example.weatherapp.presentation.ui.weather.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.R
import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.usecase.city.GetCitiesUseCase
import com.example.weatherapp.domain.usecase.weather.GetCurrentWeatherUseCase
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.common.UiState.Error
import com.example.weatherapp.presentation.common.UiState.Success
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CurrentWeatherState(
    val currentCity: City? = null,
    val currentWeather: Weather.CurrentWeather? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    val hasError: Boolean get() = errorMessage != null
    val hasData: Boolean get() = currentWeather != null
}

@HiltViewModel
class CurrentWeatherViewModel @Inject constructor(
    private val getCurrentWeatherUseCase: GetCurrentWeatherUseCase,
    private val getCitiesUseCase: GetCitiesUseCase,
    @ApplicationContext private val appContext: Context
) : ViewModel() {

    private val _state = MutableStateFlow(CurrentWeatherState())
    val state: StateFlow<CurrentWeatherState> = _state.asStateFlow()

    private val _uiState = MutableStateFlow<UiState<Weather.CurrentWeather>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    private var currentCityId: String? = null

    init {
        observeCities()
    }

    private fun observeCities() {
        viewModelScope.launch {
            getCitiesUseCase().collectLatest { cities ->
                val currentCity = cities.firstOrNull { it.isCurrent } ?: cities.firstOrNull()
                _state.update { it.copy(currentCity = currentCity) }

                if (currentCity != null && currentCity.id != currentCityId) {
                    currentCityId = currentCity.id
                    loadWeather(currentCity.id)
                }
            }
        }
    }

    fun loadWeather(cityId: String, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            _state.update { it.copy(isLoading = true, errorMessage = null) }

            when (val result = getCurrentWeatherUseCase(cityId, forceRefresh)) {
                is Result.Success -> {
                    _uiState.value = Success(result.data)
                    _state.update {
                        it.copy(
                            currentWeather = result.data,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }

                is Result.Error -> {
                    val errorMessage = result.exception.message ?: appContext.getString(R.string.error_load_weather_data)
                    _uiState.value = Error(
                        message = errorMessage,
                        retryAction = { loadWeather(cityId, true) }
                    )
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = errorMessage
                        )
                    }
                }

                Result.Loading -> Unit
            }
        }
    }

    fun refreshWeather() {
        val cityId = currentCityId
        if (cityId != null) {
            loadWeather(cityId, true)
        }
    }

    fun retry() {
        val cityId = currentCityId
        if (cityId != null) {
            loadWeather(cityId, true)
        }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }
}
