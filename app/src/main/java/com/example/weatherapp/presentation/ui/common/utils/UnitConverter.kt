package com.example.weatherapp.presentation.ui.common.utils

object UnitConverter {
    
    sealed class TemperatureUnit {
        object Celsius : TemperatureUnit()
        object Fahrenheit : TemperatureUnit()
    }
    
    sealed class SpeedUnit {
        object KilometersPerHour : SpeedUnit()
        object MilesPerHour : SpeedUnit()
        object MetersPerSecond : SpeedUnit()
    }
    
    fun celsiusToFahrenheit(celsius: Double): Double {
        return celsius * 9 / 5 + 32
    }
    
    fun fahrenheitToCelsius(fahrenheit: Double): Double {
        return (fahrenheit - 32) * 5 / 9
    }
    
    fun formatTemperature(
        celsius: Double,
        unit: TemperatureUnit = TemperatureUnit.Celsius,
        decimals: Int = 1
    ): String {
        val temp = when (unit) {
            TemperatureUnit.Celsius -> celsius
            TemperatureUnit.Fahrenheit -> celsiusToFahrenheit(celsius)
        }
        
        val formattedTemp = if (decimals == 0) {
            String.format("%.0f", temp)
        } else {
            String.format("%.${decimals}f", temp)
        }
        
        val unitSymbol = when (unit) {
            TemperatureUnit.Celsius -> "°C"
            TemperatureUnit.Fahrenheit -> "°F"
        }
        
        return "$formattedTemp$unitSymbol"
    }
    
    fun formatFeelsLikeTemperature(
        celsius: Double,
        unit: TemperatureUnit = TemperatureUnit.Celsius
    ): String {
        return "体感 ${formatTemperature(celsius, unit, 0)}"
    }
    
    fun metersPerSecondToKilometersPerHour(mps: Double): Double {
        return mps * 3.6
    }
    
    fun metersPerSecondToMilesPerHour(mps: Double): Double {
        return mps * 2.23694
    }
    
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
        
        val formattedSpeed = if (decimals == 0) {
            String.format("%.0f", speed)
        } else {
            String.format("%.${decimals}f", speed)
        }
        
        val unitSymbol = when (unit) {
            SpeedUnit.KilometersPerHour -> "km/h"
            SpeedUnit.MilesPerHour -> "mph"
            SpeedUnit.MetersPerSecond -> "m/s"
        }
        
        return "$formattedSpeed $unitSymbol"
    }
    
    fun formatWindDirection(degrees: Int?): String {
        if (degrees == null) return "未知"
        
        return when {
            degrees >= 337.5 || degrees < 22.5 -> "北风"
            degrees >= 22.5 && degrees < 67.5 -> "东北风"
            degrees >= 67.5 && degrees < 112.5 -> "东风"
            degrees >= 112.5 && degrees < 157.5 -> "东南风"
            degrees >= 157.5 && degrees < 202.5 -> "南风"
            degrees >= 202.5 && degrees < 247.5 -> "西南风"
            degrees >= 247.5 && degrees < 292.5 -> "西风"
            degrees >= 292.5 && degrees < 337.5 -> "西北风"
            else -> "未知"
        }
    }
    
    fun formatPressure(hPa: Double): String {
        return String.format("%.0f hPa", hPa)
    }
    
    fun formatHumidity(percentage: Int): String {
        return "$percentage%"
    }
    
    fun formatVisibility(meters: Int?): String {
        if (meters == null) return "未知"
        
        return if (meters >= 1000) {
            String.format("%.1f km", meters / 1000.0)
        } else {
            String.format("%d m", meters)
        }
    }
    
    fun formatPrecipitation(mm: Double?): String {
        if (mm == null) return "0 mm"
        
        return String.format("%.1f mm", mm)
    }
}