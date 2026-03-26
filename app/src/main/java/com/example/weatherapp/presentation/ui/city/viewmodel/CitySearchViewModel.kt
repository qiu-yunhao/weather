package com.example.weatherapp.presentation.ui.city.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.R
import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.usecase.city.AddCityUseCase
import com.example.weatherapp.domain.usecase.city.SearchCityUseCase
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.common.UiState.Error
import com.example.weatherapp.presentation.common.UiState.Success
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CitySearchState(
    val searchQuery: String = "",
    val searchResults: List<City> = emptyList(),
    val isLoading: Boolean = false,
    val isSearching: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val addedCities: Set<String> = emptySet()
)

@HiltViewModel
class CitySearchViewModel @Inject constructor(
    private val searchCityUseCase: SearchCityUseCase,
    private val addCityUseCase: AddCityUseCase,
    @ApplicationContext private val appContext: Context
) : ViewModel() {

    private val _state = MutableStateFlow(CitySearchState())
    val state: StateFlow<CitySearchState> = _state.asStateFlow()

    private val _uiState = MutableStateFlow<UiState<List<City>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    private var searchJob: Job? = null

    fun onSearchQueryChanged(query: String) {
        _state.update { it.copy(searchQuery = query, errorMessage = null, successMessage = null) }
        searchJob?.cancel()

        if (query.isBlank()) {
            _state.update { it.copy(searchResults = emptyList(), isSearching = false) }
            _uiState.value = Success(emptyList())
            return
        }

        searchJob = viewModelScope.launch {
            _state.update { it.copy(isSearching = true) }
            delay(300)

            if (query.length >= 2) {
                performSearch(query)
            } else {
                _state.update { it.copy(isSearching = false, searchResults = emptyList()) }
                _uiState.value = Success(emptyList())
            }
        }
    }

    private suspend fun performSearch(query: String) {
        when (val result = searchCityUseCase(query)) {
            is Result.Success -> {
                _uiState.value = Success(result.data)
                _state.update {
                    it.copy(
                        searchResults = result.data,
                        isSearching = false,
                        errorMessage = null
                    )
                }
            }

            is Result.Error -> {
                val errorMessage = result.exception.message ?: appContext.getString(R.string.search_failed)
                _uiState.value = Error(
                    message = errorMessage,
                    retryAction = { retry() }
                )
                _state.update {
                    it.copy(
                        isSearching = false,
                        errorMessage = errorMessage
                    )
                }
            }

            Result.Loading -> Unit
        }
    }

    fun addCity(city: City) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null, successMessage = null) }

            when (val result = addCityUseCase(city)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            successMessage = appContext.getString(R.string.city_added_message, city.name),
                            addedCities = it.addedCities + city.id
                        )
                    }
                }

                is Result.Error -> {
                    val errorMessage = result.exception.message ?: appContext.getString(R.string.unable_to_add_city)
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

    fun clearMessages() {
        _state.update { it.copy(errorMessage = null, successMessage = null) }
    }

    fun retry() {
        val query = _state.value.searchQuery
        if (query.isNotBlank()) {
            viewModelScope.launch {
                _state.update { it.copy(isSearching = true) }
                performSearch(query)
            }
        }
    }

    fun clearSearch() {
        _state.update { CitySearchState(addedCities = it.addedCities) }
        _uiState.value = Success(emptyList())
    }
}
