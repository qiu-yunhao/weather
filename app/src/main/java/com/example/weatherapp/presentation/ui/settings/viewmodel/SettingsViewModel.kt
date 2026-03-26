package com.example.weatherapp.presentation.ui.settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.local.PreferencesManager
import com.example.weatherapp.domain.repository.CityRepository
import com.example.weatherapp.presentation.localization.AppLanguage
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SettingsUiState(
    val darkModeEnabled: Boolean = false,
    val celsiusEnabled: Boolean = true,
    val notificationsEnabled: Boolean = true,
    val autoRefreshEnabled: Boolean = true,
    val language: AppLanguage = AppLanguage.Chinese
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager,
    private val cityRepository: CityRepository
) : ViewModel() {

    val uiState: StateFlow<SettingsUiState> = combine(
        preferencesManager.themeMode,
        preferencesManager.temperatureUnit,
        preferencesManager.notificationsEnabled,
        preferencesManager.updateFrequency,
        preferencesManager.appLanguage
    ) { themeMode, temperatureUnit, notificationsEnabled, updateFrequency, language ->
        SettingsUiState(
            darkModeEnabled = themeMode == "dark",
            celsiusEnabled = temperatureUnit == "celsius",
            notificationsEnabled = notificationsEnabled,
            autoRefreshEnabled = updateFrequency > 0,
            language = AppLanguage.fromCode(language)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SettingsUiState()
    )

    fun setDarkModeEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setThemeMode(if (enabled) "dark" else "light")
        }
    }

    fun setTemperatureUnit(isCelsius: Boolean) {
        viewModelScope.launch {
            preferencesManager.setTemperatureUnit(if (isCelsius) "celsius" else "fahrenheit")
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setNotificationsEnabled(enabled)
        }
    }

    fun setAutoRefreshEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setUpdateFrequency(if (enabled) 60 else 0)
        }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            preferencesManager.setAppLanguage(language.code)
            cityRepository.refreshLocalizedCities()
        }
    }
}
