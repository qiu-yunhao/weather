package com.example.weatherapp.presentation.ui.weather.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.usecase.city.GetCitiesUseCase
import com.example.weatherapp.domain.usecase.weather.GetCurrentWeatherUseCase
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.common.UiState.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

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
    private val getCitiesUseCase: GetCitiesUseCase
) : ViewModel() {
    
    private val _state = MutableStateFlow(CurrentWeatherState())
    val state: StateFlow<CurrentWeatherState> = _state.asStateFlow()
    
    private val _uiState = MutableStateFlow<UiState<Weather.CurrentWeather>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()
    
    init {
        loadCurrentCityAndWeather()
        observeCities()
    }
    
    private fun observeCities() {
        viewModelScope.launch {
            getCitiesUseCase().collectLatest { cities ->
                val currentCity = cities.firstOrNull { it.isCurrent } ?: cities.firstOrNull()
                _state.update { it.copy(currentCity = currentCity) }
                
                // 如果有当前城市但还没有天气数据，加载天气
                if (currentCity != null && _state.value.currentWeather == null) {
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
                    val errorMessage = result.exception.message ?: "加载天气数据失败"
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

                Result.Loading -> { /* Keep loading state */ }
            }
        }
    }
    
    fun refreshWeather() {
        val currentCity = _state.value.currentCity
        if (currentCity != null) {
            loadWeather(currentCity.id, true)
        }
    }
    
    private fun loadCurrentCityAndWeather() {
        viewModelScope.launch {
            // 先通过flow获取城市，已在observeCities中处理
        }
    }
    
    fun retry() {
        val currentCity = _state.value.currentCity
        if (currentCity != null) {
            loadWeather(currentCity.id, true)
        } else {
            // 如果没有城市，尝试重新观察城市列表
            observeCities()
        }
    }
    
    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }
}