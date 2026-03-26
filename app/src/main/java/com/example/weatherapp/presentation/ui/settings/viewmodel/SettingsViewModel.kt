package com.example.weatherapp.presentation.ui.settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.local.PreferencesManager
import com.example.weatherapp.domain.repository.CityRepository
import com.example.weatherapp.presentation.localization.AppLanguage
import com.example.weatherapp.presentation.theme.ThemeMode
import com.example.weatherapp.presentation.theme.ThemeStyle
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SettingsUiState(
    val darkModeEnabled: Boolean = false,
    val themeStyle: ThemeStyle = ThemeStyle.Default,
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

    private data class ThemePreferenceSnapshot(
        val themeMode: ThemeMode,
        val themeStyle: ThemeStyle,
        val temperatureUnit: String,
        val notificationsEnabled: Boolean,
        val updateFrequency: Int
    )

    private val preferenceSnapshot = combine(
        preferencesManager.themeMode,
        preferencesManager.themeStyle,
        preferencesManager.temperatureUnit,
        preferencesManager.notificationsEnabled,
        preferencesManager.updateFrequency
    ) { themeMode, themeStyle, temperatureUnit, notificationsEnabled, updateFrequency ->
        ThemePreferenceSnapshot(
            themeMode = themeMode,
            themeStyle = themeStyle,
            temperatureUnit = temperatureUnit,
            notificationsEnabled = notificationsEnabled,
            updateFrequency = updateFrequency
        )
    }

    val uiState: StateFlow<SettingsUiState> = combine(
        preferenceSnapshot,
        preferencesManager.appLanguage
    ) { snapshot, language ->
        SettingsUiState(
            darkModeEnabled = snapshot.themeMode == ThemeMode.Dark,
            themeStyle = snapshot.themeStyle,
            celsiusEnabled = snapshot.temperatureUnit == "celsius",
            notificationsEnabled = snapshot.notificationsEnabled,
            autoRefreshEnabled = snapshot.updateFrequency > 0,
            language = AppLanguage.fromCode(language)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SettingsUiState()
    )

    fun setDarkModeEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setThemeMode(if (enabled) ThemeMode.Dark else ThemeMode.Light)
        }
    }

    fun setThemeStyle(style: ThemeStyle) {
        viewModelScope.launch {
            preferencesManager.setThemeStyle(style)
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
