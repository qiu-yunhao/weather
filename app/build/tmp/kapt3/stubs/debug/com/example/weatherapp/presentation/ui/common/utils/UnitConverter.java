package com.example.weatherapp.presentation.ui.common.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0002!\"B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0004J\"\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000eJ\u0015\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u0018J\"\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u001d2\b\b\u0002\u0010\u0015\u001a\u00020\u000eJ\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004\u00a8\u0006#"}, d2 = {"Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter;", "", "()V", "celsiusToFahrenheit", "", "celsius", "fahrenheitToCelsius", "fahrenheit", "formatFeelsLikeTemperature", "", "unit", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$TemperatureUnit;", "formatHumidity", "percentage", "", "formatPrecipitation", "mm", "(Ljava/lang/Double;)Ljava/lang/String;", "formatPressure", "hPa", "formatTemperature", "decimals", "formatVisibility", "meters", "(Ljava/lang/Integer;)Ljava/lang/String;", "formatWindDirection", "degrees", "formatWindSpeed", "metersPerSecond", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit;", "metersPerSecondToKilometersPerHour", "mps", "metersPerSecondToMilesPerHour", "SpeedUnit", "TemperatureUnit", "app_debug"})
public final class UnitConverter {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.weatherapp.presentation.ui.common.utils.UnitConverter INSTANCE = null;
    
    private UnitConverter() {
        super();
    }
    
    public final double celsiusToFahrenheit(double celsius) {
        return 0.0;
    }
    
    public final double fahrenheitToCelsius(double fahrenheit) {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatTemperature(double celsius, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.ui.common.utils.UnitConverter.TemperatureUnit unit, int decimals) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatFeelsLikeTemperature(double celsius, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.ui.common.utils.UnitConverter.TemperatureUnit unit) {
        return null;
    }
    
    public final double metersPerSecondToKilometersPerHour(double mps) {
        return 0.0;
    }
    
    public final double metersPerSecondToMilesPerHour(double mps) {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatWindSpeed(double metersPerSecond, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.ui.common.utils.UnitConverter.SpeedUnit unit, int decimals) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatWindDirection(@org.jetbrains.annotations.Nullable()
    java.lang.Integer degrees) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatPressure(double hPa) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatHumidity(int percentage) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatVisibility(@org.jetbrains.annotations.Nullable()
    java.lang.Integer meters) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatPrecipitation(@org.jetbrains.annotations.Nullable()
    java.lang.Double mm) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t"}, d2 = {"Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit;", "", "()V", "KilometersPerHour", "MetersPerSecond", "MilesPerHour", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit$KilometersPerHour;", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit$MetersPerSecond;", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit$MilesPerHour;", "app_debug"})
    public static abstract class SpeedUnit {
        
        private SpeedUnit() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit$KilometersPerHour;", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit;", "()V", "app_debug"})
        public static final class KilometersPerHour extends com.example.weatherapp.presentation.ui.common.utils.UnitConverter.SpeedUnit {
            @org.jetbrains.annotations.NotNull()
            public static final com.example.weatherapp.presentation.ui.common.utils.UnitConverter.SpeedUnit.KilometersPerHour INSTANCE = null;
            
            private KilometersPerHour() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit$MetersPerSecond;", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit;", "()V", "app_debug"})
        public static final class MetersPerSecond extends com.example.weatherapp.presentation.ui.common.utils.UnitConverter.SpeedUnit {
            @org.jetbrains.annotations.NotNull()
            public static final com.example.weatherapp.presentation.ui.common.utils.UnitConverter.SpeedUnit.MetersPerSecond INSTANCE = null;
            
            private MetersPerSecond() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit$MilesPerHour;", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$SpeedUnit;", "()V", "app_debug"})
        public static final class MilesPerHour extends com.example.weatherapp.presentation.ui.common.utils.UnitConverter.SpeedUnit {
            @org.jetbrains.annotations.NotNull()
            public static final com.example.weatherapp.presentation.ui.common.utils.UnitConverter.SpeedUnit.MilesPerHour INSTANCE = null;
            
            private MilesPerHour() {
            }
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$TemperatureUnit;", "", "()V", "Celsius", "Fahrenheit", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$TemperatureUnit$Celsius;", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$TemperatureUnit$Fahrenheit;", "app_debug"})
    public static abstract class TemperatureUnit {
        
        private TemperatureUnit() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$TemperatureUnit$Celsius;", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$TemperatureUnit;", "()V", "app_debug"})
        public static final class Celsius extends com.example.weatherapp.presentation.ui.common.utils.UnitConverter.TemperatureUnit {
            @org.jetbrains.annotations.NotNull()
            public static final com.example.weatherapp.presentation.ui.common.utils.UnitConverter.TemperatureUnit.Celsius INSTANCE = null;
            
            private Celsius() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$TemperatureUnit$Fahrenheit;", "Lcom/example/weatherapp/presentation/ui/common/utils/UnitConverter$TemperatureUnit;", "()V", "app_debug"})
        public static final class Fahrenheit extends com.example.weatherapp.presentation.ui.common.utils.UnitConverter.TemperatureUnit {
            @org.jetbrains.annotations.NotNull()
            public static final com.example.weatherapp.presentation.ui.common.utils.UnitConverter.TemperatureUnit.Fahrenheit INSTANCE = null;
            
            private Fahrenheit() {
            }
        }
    }
}