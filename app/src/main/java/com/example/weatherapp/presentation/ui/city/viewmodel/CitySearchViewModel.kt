package com.example.weatherapp.presentation.ui.city.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.Result
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.usecase.city.AddCityUseCase
import com.example.weatherapp.domain.usecase.city.SearchCityUseCase
import com.example.weatherapp.presentation.common.UiState
import com.example.weatherapp.presentation.common.UiState.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CitySearchState(
    val searchQuery: String = "",
    val searchResults: List<City> = emptyList(),
    val isLoading: Boolean = false,
    val isSearching: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val addedCities: Set<String> = emptySet()
) {
    val hasError: Boolean get() = errorMessage != null
    val hasSuccess: Boolean get() = successMessage != null
    val isEmptyResults: Boolean get() = searchResults.isEmpty() && searchQuery.isNotBlank() && !isSearching
}

@HiltViewModel
class CitySearchViewModel @Inject constructor(
    private val searchCityUseCase: SearchCityUseCase,
    private val addCityUseCase: AddCityUseCase
) : ViewModel() {
    
    private val _state = MutableStateFlow(CitySearchState())
    val state: StateFlow<CitySearchState> = _state.asStateFlow()
    
    private val _uiState = MutableStateFlow<UiState<List<City>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()
    
    private var searchJob: Job? = null
    
    fun onSearchQueryChanged(query: String) {
        _state.update { it.copy(searchQuery = query, errorMessage = null, successMessage = null) }
        
        // 取消之前的搜索
        searchJob?.cancel()
        
        if (query.isBlank()) {
            _state.update { it.copy(searchResults = emptyList(), isSearching = false) }
            _uiState.value = UiState.Success(emptyList())
            return
        }
        
        // 延迟搜索（防抖）
        searchJob = viewModelScope.launch {
            _state.update { it.copy(isSearching = true) }
            delay(300) // 防抖延迟
            
            if (query.length >= 2) {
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
                        val errorMessage = result.exception.message ?: "搜索失败"
                        _uiState.value = Error(
                            message = errorMessage,
                            retryAction = { searchCities(query) }
                        )
                        _state.update {
                            it.copy(
                                isSearching = false,
                                errorMessage = errorMessage
                            )
                        }
                    }

                    Result.Loading -> { /* Keep loading state */ }
                }
            } else {
                _state.update { it.copy(isSearching = false, searchResults = emptyList()) }
                _uiState.value = UiState.Success(emptyList())
            }
        }
    }
    
    private fun searchCities(query: String) {
        viewModelScope.launch {
            _state.update { it.copy(isSearching = true) }
            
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
                    val errorMessage = result.exception.message ?: "搜索失败"
                    _uiState.value = Error(
                        message = errorMessage,
                        retryAction = { searchCities(query) }
                    )
                    _state.update {
                        it.copy(
                            isSearching = false,
                            errorMessage = errorMessage
                        )
                    }
                }

                Result.Loading -> { /* Keep loading state */ }
            }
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
                            successMessage = "已添加城市: ${city.name}",
                            addedCities = it.addedCities + city.id
                        )
                    }
                }
                is Result.Error -> {
                    val errorMessage = result.exception.message ?: "添加城市失败"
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
    
    fun clearMessages() {
        _state.update { it.copy(errorMessage = null, successMessage = null) }
    }
    
    fun retry() {
        val query = _state.value.searchQuery
        if (query.isNotBlank()) {
            searchCities(query)
        }
    }
    
    fun clearSearch() {
        _state.update {
            CitySearchState(
                addedCities = it.addedCities
            )
        }
        _uiState.value = UiState.Success(emptyList())
    }
}