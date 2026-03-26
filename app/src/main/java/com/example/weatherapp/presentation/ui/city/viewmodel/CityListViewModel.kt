package com.example.weatherapp.presentation.ui.city.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.R
import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.usecase.city.DeleteCityUseCase
import com.example.weatherapp.domain.usecase.city.GetCitiesUseCase
import com.example.weatherapp.domain.usecase.city.SetCurrentCityUseCase
import com.example.weatherapp.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CityListState(
    val cities: List<City> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val selectedCity: City? = null
) {
    val hasError: Boolean get() = errorMessage != null
    val isEmpty: Boolean get() = cities.isEmpty() && !isLoading
}

@HiltViewModel
class CityListViewModel @Inject constructor(
    private val getCitiesUseCase: GetCitiesUseCase,
    private val deleteCityUseCase: DeleteCityUseCase,
    private val setCurrentCityUseCase: SetCurrentCityUseCase,
    @ApplicationContext private val appContext: Context
) : ViewModel() {

    private val _state = MutableStateFlow(CityListState())
    val state: StateFlow<CityListState> = _state.asStateFlow()

    private val _uiState = MutableStateFlow<UiState<List<City>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        loadCities()
    }

    fun loadCities() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            _state.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                getCitiesUseCase().collect { cities ->
                    _uiState.value = UiState.Success(cities)
                    _state.update {
                        it.copy(
                            cities = cities,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
            } catch (e: Exception) {
                val errorMessage = e.message ?: appContext.getString(R.string.error_load_city_list)
                _uiState.value = UiState.Error(
                    message = errorMessage,
                    retryAction = { loadCities() }
                )
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = errorMessage
                    )
                }
            }
        }
    }

    fun deleteCity(cityId: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = deleteCityUseCase(cityId)) {
                is Result.Success -> {
                    _state.update { it.copy(isLoading = false) }
                }

                is Result.Error -> {
                    val errorMessage = result.exception.message ?: appContext.getString(R.string.error_delete_city)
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

    fun setCurrentCity(cityId: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = setCurrentCityUseCase(cityId)) {
                is Result.Success -> {
                    _state.update { it.copy(isLoading = false) }
                }

                is Result.Error -> {
                    val errorMessage = result.exception.message ?: appContext.getString(R.string.error_set_current_city)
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

    fun selectCity(city: City) {
        _state.update { it.copy(selectedCity = city) }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }

    fun retry() {
        loadCities()
    }
}
