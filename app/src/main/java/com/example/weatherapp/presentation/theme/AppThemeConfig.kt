package com.example.weatherapp.presentation.theme

import java.util.Calendar

enum class ThemeMode(val storageValue: String) {
    Light("light"),
    Dark("dark"),
    System("system");

    companion object {
        fun fromStorageValue(value: String?): ThemeMode {
            return when (value) {
                Light.storageValue -> Light
                Dark.storageValue -> Dark
                "auto", System.storageValue, null -> System
                else -> System
            }
        }
    }
}

enum class ThemeStyle(val storageValue: String) {
    Default("default"),
    SeasonalAuto("seasonal_auto"),
    Spring("spring"),
    Summer("summer"),
    Autumn("autumn"),
    Winter("winter");

    companion object {
        fun fromStorageValue(value: String?): ThemeStyle {
            return when (value) {
                SeasonalAuto.storageValue -> SeasonalAuto
                Spring.storageValue -> Spring
                Summer.storageValue -> Summer
                Autumn.storageValue -> Autumn
                Winter.storageValue -> Winter
                Default.storageValue, null -> Default
                else -> Default
            }
        }
    }
}

fun ThemeStyle.resolveSeasonalStyle(month: Int = currentMonth()): ThemeStyle {
    return when (this) {
        ThemeStyle.SeasonalAuto -> when (month) {
            in 3..5 -> ThemeStyle.Spring
            in 6..8 -> ThemeStyle.Summer
            in 9..11 -> ThemeStyle.Autumn
            else -> ThemeStyle.Winter
        }

        else -> this
    }
}

private fun currentMonth(): Int {
    return Calendar.getInstance().get(Calendar.MONTH) + 1
}
