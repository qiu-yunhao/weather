package com.example.weatherapp.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.weatherapp.presentation.theme.ThemeMode
import com.example.weatherapp.presentation.theme.ThemeStyle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PreferencesManager @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    companion object {
        private val TEMPERATURE_UNIT = stringPreferencesKey("temperature_unit")
        private val UPDATE_FREQUENCY = intPreferencesKey("update_frequency")
        private val THEME_MODE = stringPreferencesKey("theme_mode")
        private val THEME_STYLE = stringPreferencesKey("theme_style")
        private val DYNAMIC_THEME_DECORATIONS = booleanPreferencesKey("dynamic_theme_decorations")
        private val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        private val CURRENT_CITY_ID = stringPreferencesKey("current_city_id")
        private val APP_LANGUAGE = stringPreferencesKey("app_language")
    }
    
    // Temperature unit: "celsius" or "fahrenheit"
    val temperatureUnit: Flow<String> = dataStore.data
        .map { preferences ->
            preferences[TEMPERATURE_UNIT] ?: "celsius"
        }
    
    suspend fun setTemperatureUnit(unit: String) {
        dataStore.edit { preferences ->
            preferences[TEMPERATURE_UNIT] = unit
        }
    }
    
    // Update frequency in minutes: 30, 60, 180 (3 hours), 0 for manual
    val updateFrequency: Flow<Int> = dataStore.data
        .map { preferences ->
            preferences[UPDATE_FREQUENCY] ?: 60
        }
    
    suspend fun setUpdateFrequency(minutes: Int) {
        dataStore.edit { preferences ->
            preferences[UPDATE_FREQUENCY] = minutes
        }
    }
    
    val themeMode: Flow<ThemeMode> = dataStore.data
        .map { preferences ->
            ThemeMode.fromStorageValue(preferences[THEME_MODE])
        }

    suspend fun setThemeMode(mode: ThemeMode) {
        dataStore.edit { preferences ->
            preferences[THEME_MODE] = mode.storageValue
        }
    }

    val themeStyle: Flow<ThemeStyle> = dataStore.data
        .map { preferences ->
            ThemeStyle.fromStorageValue(preferences[THEME_STYLE])
        }

    suspend fun setThemeStyle(style: ThemeStyle) {
        dataStore.edit { preferences ->
            preferences[THEME_STYLE] = style.storageValue
        }
    }

    val dynamicThemeDecorations: Flow<Boolean> = dataStore.data
        .map { preferences ->
            preferences[DYNAMIC_THEME_DECORATIONS] ?: true
        }

    suspend fun setDynamicThemeDecorations(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[DYNAMIC_THEME_DECORATIONS] = enabled
        }
    }

    // Notifications enabled
    val notificationsEnabled: Flow<Boolean> = dataStore.data
        .map { preferences ->
            preferences[NOTIFICATIONS_ENABLED] ?: true
        }
    
    suspend fun setNotificationsEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[NOTIFICATIONS_ENABLED] = enabled
        }
    }
    
    // Current selected city ID
    val currentCityId: Flow<String?> = dataStore.data
        .map { preferences ->
            preferences[CURRENT_CITY_ID]
        }
    
    suspend fun setCurrentCityId(cityId: String?) {
        dataStore.edit { preferences ->
            if (cityId != null) {
                preferences[CURRENT_CITY_ID] = cityId
            } else {
                preferences.remove(CURRENT_CITY_ID)
            }
        }
    }

    val appLanguage: Flow<String> = dataStore.data
        .map { preferences ->
            preferences[APP_LANGUAGE] ?: "zh"
        }

    suspend fun setAppLanguage(language: String) {
        dataStore.edit { preferences ->
            preferences[APP_LANGUAGE] = language
        }
    }
}
