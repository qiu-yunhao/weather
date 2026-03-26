package com.example.weatherapp.presentation.ui.common.utils

import java.util.Locale

object UnitConverter {

    sealed class TemperatureUnit {
        data object Celsius : TemperatureUnit()
        data object Fahrenheit : TemperatureUnit()
    }

    sealed class SpeedUnit {
        data object KilometersPerHour : SpeedUnit()
        data object MilesPerHour : SpeedUnit()
        data object MetersPerSecond : SpeedUnit()
    }

    fun celsiusToFahrenheit(celsius: Double): Double = celsius * 9 / 5 + 32

    fun fahrenheitToCelsius(fahrenheit: Double): Double = (fahrenheit - 32) * 5 / 9

    fun formatTemperature(
        celsius: Double,
        unit: TemperatureUnit = TemperatureUnit.Celsius,
        decimals: Int = 1
    ): String {
        val temp = when (unit) {
            TemperatureUnit.Celsius -> celsius
            TemperatureUnit.Fahrenheit -> celsiusToFahrenheit(celsius)
        }
        val value = if (decimals == 0) {
            String.format(Locale.getDefault(), "%.0f", temp)
        } else {
            String.format(Locale.getDefault(), "%.${decimals}f", temp)
        }
        val unitSymbol = when (unit) {
            TemperatureUnit.Celsius -> "°C"
            TemperatureUnit.Fahrenheit -> "°F"
        }
        return "$value$unitSymbol"
    }

    fun formatFeelsLikeTemperature(
        celsius: Double,
        unit: TemperatureUnit = TemperatureUnit.Celsius
    ): String {
        val prefix = if (Locale.getDefault().language.startsWith("zh")) "体感" else "Feels like"
        return "$prefix ${formatTemperature(celsius, unit, 0)}"
    }

    fun metersPerSecondToKilometersPerHour(mps: Double): Double = mps * 3.6

    fun metersPerSecondToMilesPerHour(mps: Double): Double = mps * 2.23694

    fun formatWindSpeed(
        metersPerSecond: Double,
        unit: SpeedUnit = SpeedUnit.KilometersPerHour,
        decimals: Int = 1
    ): String {
        val speed = when (unit) {
            SpeedUnit.KilometersPerHour -> metersPerSecondToKilometersPerHour(metersPerSecond)
            SpeedUnit.MilesPerHour -> metersPerSecondToMilesPerHour(metersPerSecond)
            SpeedUnit.MetersPerSecond -> metersPerSecond
        }
        val value = if (decimals == 0) {
            String.format(Locale.getDefault(), "%.0f", speed)
        } else {
            String.format(Locale.getDefault(), "%.${decimals}f", speed)
        }
        val unitSymbol = when (unit) {
            SpeedUnit.KilometersPerHour -> "km/h"
            SpeedUnit.MilesPerHour -> "mph"
            SpeedUnit.MetersPerSecond -> "m/s"
        }
        return "$value $unitSymbol"
    }

    fun formatWindDirection(degrees: Int?): String {
        val isChinese = Locale.getDefault().language.startsWith("zh")
        if (degrees == null) return if (isChinese) "未知" else "Unknown"
        return when {
            degrees >= 338 || degrees < 23 -> if (isChinese) "北" else "N"
            degrees < 68 -> if (isChinese) "东北" else "NE"
            degrees < 113 -> if (isChinese) "东" else "E"
            degrees < 158 -> if (isChinese) "东南" else "SE"
            degrees < 203 -> if (isChinese) "南" else "S"
            degrees < 248 -> if (isChinese) "西南" else "SW"
            degrees < 293 -> if (isChinese) "西" else "W"
            degrees < 338 -> if (isChinese) "西北" else "NW"
            else -> if (isChinese) "未知" else "Unknown"
        }
    }

    fun formatPressure(hPa: Double): String = String.format(Locale.getDefault(), "%.0f hPa", hPa)

    fun formatHumidity(percentage: Int): String = "$percentage%"

    fun formatVisibility(meters: Int?): String {
        val isChinese = Locale.getDefault().language.startsWith("zh")
        if (meters == null) return if (isChinese) "未知" else "Unknown"
        return if (meters >= 1000) {
            if (isChinese) {
                String.format(Locale.getDefault(), "%.1f 公里", meters / 1000.0)
            } else {
                String.format(Locale.getDefault(), "%.1f km", meters / 1000.0)
            }
        } else {
            if (isChinese) {
                String.format(Locale.getDefault(), "%d 米", meters)
            } else {
                String.format(Locale.getDefault(), "%d m", meters)
            }
        }
    }

    fun formatPrecipitation(mm: Double?): String {
        val value = mm ?: 0.0
        return if (Locale.getDefault().language.startsWith("zh")) {
            String.format(Locale.getDefault(), "%.1f 毫米", value)
        } else {
            String.format(Locale.getDefault(), "%.1f mm", value)
        }
    }
}
