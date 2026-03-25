package com.example.weatherapp.domain.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0005#$%&\'BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u00c6\u0003JQ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\"H\u00d6\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013\u00a8\u0006("}, d2 = {"Lcom/example/weatherapp/domain/model/Weather;", "", "current", "Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "dailyForecasts", "", "Lcom/example/weatherapp/domain/model/Weather$DailyForecast;", "hourlyForecasts", "Lcom/example/weatherapp/domain/model/Weather$HourlyForecast;", "airQuality", "Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "lifeIndices", "Lcom/example/weatherapp/domain/model/Weather$LifeIndex;", "(Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;Ljava/util/List;Ljava/util/List;Lcom/example/weatherapp/domain/model/Weather$AirQuality;Ljava/util/List;)V", "getAirQuality", "()Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "getCurrent", "()Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "getDailyForecasts", "()Ljava/util/List;", "getHourlyForecasts", "getLifeIndices", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AirQuality", "CurrentWeather", "DailyForecast", "HourlyForecast", "LifeIndex", "app_debug"})
public final class Weather {
    @org.jetbrains.annotations.Nullable()
    private final com.example.weatherapp.domain.model.Weather.CurrentWeather current = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast> dailyForecasts = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast> hourlyForecasts = null;
    @org.jetbrains.annotations.Nullable()
    private final com.example.weatherapp.domain.model.Weather.AirQuality airQuality = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex> lifeIndices = null;
    
    public Weather(@org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.Weather.CurrentWeather current, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast> dailyForecasts, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast> hourlyForecasts, @org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.Weather.AirQuality airQuality, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex> lifeIndices) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.Weather.CurrentWeather getCurrent() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast> getDailyForecasts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast> getHourlyForecasts() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.Weather.AirQuality getAirQuality() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex> getLifeIndices() {
        return null;
    }
    
    public Weather() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.Weather.CurrentWeather component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.Weather.AirQuality component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.domain.model.Weather copy(@org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.Weather.CurrentWeather current, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast> dailyForecasts, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast> hourlyForecasts, @org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.Weather.AirQuality airQuality, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex> lifeIndices) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\t\u0010$\u001a\u00020\u0010H\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u0010)\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u0010*\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u0010+\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u0010,\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u008a\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001\u00a2\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00102\u001a\u00020\u0005H\u00d6\u0001J\t\u00103\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0015\u0010\f\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!\u00a8\u00064"}, d2 = {"Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "", "cityId", "", "aqi", "", "category", "primaryPollutant", "pm10", "", "pm2p5", "no2", "so2", "co", "o3", "timestamp", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;J)V", "getAqi", "()I", "getCategory", "()Ljava/lang/String;", "getCityId", "getCo", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getNo2", "getO3", "getPm10", "getPm2p5", "getPrimaryPollutant", "getSo2", "getTimestamp", "()J", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;J)Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class AirQuality {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String cityId = null;
        private final int aqi = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String category = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String primaryPollutant = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double pm10 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double pm2p5 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double no2 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double so2 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double co = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double o3 = null;
        private final long timestamp = 0L;
        
        public AirQuality(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, int aqi, @org.jetbrains.annotations.NotNull()
        java.lang.String category, @org.jetbrains.annotations.Nullable()
        java.lang.String primaryPollutant, @org.jetbrains.annotations.Nullable()
        java.lang.Double pm10, @org.jetbrains.annotations.Nullable()
        java.lang.Double pm2p5, @org.jetbrains.annotations.Nullable()
        java.lang.Double no2, @org.jetbrains.annotations.Nullable()
        java.lang.Double so2, @org.jetbrains.annotations.Nullable()
        java.lang.Double co, @org.jetbrains.annotations.Nullable()
        java.lang.Double o3, long timestamp) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCityId() {
            return null;
        }
        
        public final int getAqi() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCategory() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPrimaryPollutant() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getPm10() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getPm2p5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getNo2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getSo2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getCo() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getO3() {
            return null;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component10() {
            return null;
        }
        
        public final long component11() {
            return 0L;
        }
        
        public final int component2() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component7() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component8() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.weatherapp.domain.model.Weather.AirQuality copy(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, int aqi, @org.jetbrains.annotations.NotNull()
        java.lang.String category, @org.jetbrains.annotations.Nullable()
        java.lang.String primaryPollutant, @org.jetbrains.annotations.Nullable()
        java.lang.Double pm10, @org.jetbrains.annotations.Nullable()
        java.lang.Double pm2p5, @org.jetbrains.annotations.Nullable()
        java.lang.Double no2, @org.jetbrains.annotations.Nullable()
        java.lang.Double so2, @org.jetbrains.annotations.Nullable()
        java.lang.Double co, @org.jetbrains.annotations.Nullable()
        java.lang.Double o3, long timestamp) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\bC\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u00cb\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u001cJ\t\u0010=\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\t\u0010?\u001a\u00020\u0003H\u00c6\u0003J\t\u0010@\u001a\u00020\u0003H\u00c6\u0003J\t\u0010A\u001a\u00020\u0012H\u00c6\u0003J\t\u0010B\u001a\u00020\u0012H\u00c6\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u0010\u0010D\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u0010\u0010E\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u0010\u0010F\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u0010\u0010G\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010-J\t\u0010H\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010-J\t\u0010J\u001a\u00020\u0003H\u00c6\u0003J\t\u0010K\u001a\u00020\u0012H\u00c6\u0003J\t\u0010L\u001a\u00020\u0005H\u00c6\u0003J\t\u0010M\u001a\u00020\bH\u00c6\u0003J\t\u0010N\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u000b\u0010P\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010Q\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u00fe\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u0012H\u00c6\u0001\u00a2\u0006\u0002\u0010TJ\u0013\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010X\u001a\u00020\bH\u00d6\u0001J\t\u0010Y\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010!R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b+\u0010)R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010.\u001a\u0004\b/\u0010-R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0011\u0010\u001b\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00102R\u0011\u0010\u001a\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b7\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b8\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010!R\u0015\u0010\n\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b:\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010!R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010$\u00a8\u0006Z"}, d2 = {"Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "", "cityId", "", "temperature", "", "feelsLike", "humidity", "", "windSpeed", "windDirection", "windScale", "pressure", "visibility", "cloudCover", "weatherCondition", "iconCode", "sunrise", "", "sunset", "moonrise", "moonset", "uvIndex", "airQualityIndex", "precipitation1h", "precipitation24h", "updateTime", "timestamp", "(Ljava/lang/String;DDIDLjava/lang/Integer;Ljava/lang/String;DLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;J)V", "getAirQualityIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCityId", "()Ljava/lang/String;", "getCloudCover", "getFeelsLike", "()D", "getHumidity", "()I", "getIconCode", "getMoonrise", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMoonset", "getPrecipitation1h", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPrecipitation24h", "getPressure", "getSunrise", "()J", "getSunset", "getTemperature", "getTimestamp", "getUpdateTime", "getUvIndex", "getVisibility", "getWeatherCondition", "getWindDirection", "getWindScale", "getWindSpeed", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;DDIDLjava/lang/Integer;Ljava/lang/String;DLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;J)Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class CurrentWeather {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String cityId = null;
        private final double temperature = 0.0;
        private final double feelsLike = 0.0;
        private final int humidity = 0;
        private final double windSpeed = 0.0;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer windDirection = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String windScale = null;
        private final double pressure = 0.0;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer visibility = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer cloudCover = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String weatherCondition = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String iconCode = null;
        private final long sunrise = 0L;
        private final long sunset = 0L;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Long moonrise = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Long moonset = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer uvIndex = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer airQualityIndex = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double precipitation1h = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double precipitation24h = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String updateTime = null;
        private final long timestamp = 0L;
        
        public CurrentWeather(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, double temperature, double feelsLike, int humidity, double windSpeed, @org.jetbrains.annotations.Nullable()
        java.lang.Integer windDirection, @org.jetbrains.annotations.Nullable()
        java.lang.String windScale, double pressure, @org.jetbrains.annotations.Nullable()
        java.lang.Integer visibility, @org.jetbrains.annotations.Nullable()
        java.lang.Integer cloudCover, @org.jetbrains.annotations.NotNull()
        java.lang.String weatherCondition, @org.jetbrains.annotations.NotNull()
        java.lang.String iconCode, long sunrise, long sunset, @org.jetbrains.annotations.Nullable()
        java.lang.Long moonrise, @org.jetbrains.annotations.Nullable()
        java.lang.Long moonset, @org.jetbrains.annotations.Nullable()
        java.lang.Integer uvIndex, @org.jetbrains.annotations.Nullable()
        java.lang.Integer airQualityIndex, @org.jetbrains.annotations.Nullable()
        java.lang.Double precipitation1h, @org.jetbrains.annotations.Nullable()
        java.lang.Double precipitation24h, @org.jetbrains.annotations.NotNull()
        java.lang.String updateTime, long timestamp) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCityId() {
            return null;
        }
        
        public final double getTemperature() {
            return 0.0;
        }
        
        public final double getFeelsLike() {
            return 0.0;
        }
        
        public final int getHumidity() {
            return 0;
        }
        
        public final double getWindSpeed() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getWindDirection() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWindScale() {
            return null;
        }
        
        public final double getPressure() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getVisibility() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getCloudCover() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getWeatherCondition() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getIconCode() {
            return null;
        }
        
        public final long getSunrise() {
            return 0L;
        }
        
        public final long getSunset() {
            return 0L;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long getMoonrise() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long getMoonset() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getUvIndex() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getAirQualityIndex() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getPrecipitation1h() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getPrecipitation24h() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getUpdateTime() {
            return null;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component10() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component11() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component12() {
            return null;
        }
        
        public final long component13() {
            return 0L;
        }
        
        public final long component14() {
            return 0L;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long component15() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long component16() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component17() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component18() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component19() {
            return null;
        }
        
        public final double component2() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component20() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component21() {
            return null;
        }
        
        public final long component22() {
            return 0L;
        }
        
        public final double component3() {
            return 0.0;
        }
        
        public final int component4() {
            return 0;
        }
        
        public final double component5() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component7() {
            return null;
        }
        
        public final double component8() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.weatherapp.domain.model.Weather.CurrentWeather copy(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, double temperature, double feelsLike, int humidity, double windSpeed, @org.jetbrains.annotations.Nullable()
        java.lang.Integer windDirection, @org.jetbrains.annotations.Nullable()
        java.lang.String windScale, double pressure, @org.jetbrains.annotations.Nullable()
        java.lang.Integer visibility, @org.jetbrains.annotations.Nullable()
        java.lang.Integer cloudCover, @org.jetbrains.annotations.NotNull()
        java.lang.String weatherCondition, @org.jetbrains.annotations.NotNull()
        java.lang.String iconCode, long sunrise, long sunset, @org.jetbrains.annotations.Nullable()
        java.lang.Long moonrise, @org.jetbrains.annotations.Nullable()
        java.lang.Long moonset, @org.jetbrains.annotations.Nullable()
        java.lang.Integer uvIndex, @org.jetbrains.annotations.Nullable()
        java.lang.Integer airQualityIndex, @org.jetbrains.annotations.Nullable()
        java.lang.Double precipitation1h, @org.jetbrains.annotations.Nullable()
        java.lang.Double precipitation24h, @org.jetbrains.annotations.NotNull()
        java.lang.String updateTime, long timestamp) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u00a9\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\u0002\u0010\u0018J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u0010\u00106\u001a\u0004\u0018\u00010\rH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010;\u001a\u00020\u0017H\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\t\u0010=\u001a\u00020\u0006H\u00c6\u0003J\t\u0010>\u001a\u00020\u0006H\u00c6\u0003J\t\u0010?\u001a\u00020\u0003H\u00c6\u0003J\t\u0010@\u001a\u00020\u0003H\u00c6\u0003J\t\u0010A\u001a\u00020\u0003H\u00c6\u0003J\t\u0010B\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\rH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u00d4\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u00c6\u0001\u00a2\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010I\u001a\u00020\rH\u00d6\u0001J\t\u0010J\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u001aR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\r\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b+\u0010\u001fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001aR\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001aR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b1\u0010)\u00a8\u0006K"}, d2 = {"Lcom/example/weatherapp/domain/model/Weather$DailyForecast;", "", "cityId", "", "date", "maxTemp", "", "minTemp", "dayCondition", "nightCondition", "dayIcon", "nightIcon", "humidity", "", "windSpeed", "windDirection", "precipitation", "precipitationProb", "sunrise", "sunset", "moonrise", "moonset", "timestamp", "", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getCityId", "()Ljava/lang/String;", "getDate", "getDayCondition", "getDayIcon", "getHumidity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxTemp", "()D", "getMinTemp", "getMoonrise", "getMoonset", "getNightCondition", "getNightIcon", "getPrecipitation", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPrecipitationProb", "getSunrise", "getSunset", "getTimestamp", "()J", "getWindDirection", "getWindSpeed", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/example/weatherapp/domain/model/Weather$DailyForecast;", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class DailyForecast {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String cityId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String date = null;
        private final double maxTemp = 0.0;
        private final double minTemp = 0.0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String dayCondition = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String nightCondition = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String dayIcon = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String nightIcon = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer humidity = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double windSpeed = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String windDirection = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double precipitation = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer precipitationProb = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String sunrise = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String sunset = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String moonrise = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String moonset = null;
        private final long timestamp = 0L;
        
        public DailyForecast(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, @org.jetbrains.annotations.NotNull()
        java.lang.String date, double maxTemp, double minTemp, @org.jetbrains.annotations.NotNull()
        java.lang.String dayCondition, @org.jetbrains.annotations.NotNull()
        java.lang.String nightCondition, @org.jetbrains.annotations.NotNull()
        java.lang.String dayIcon, @org.jetbrains.annotations.NotNull()
        java.lang.String nightIcon, @org.jetbrains.annotations.Nullable()
        java.lang.Integer humidity, @org.jetbrains.annotations.Nullable()
        java.lang.Double windSpeed, @org.jetbrains.annotations.Nullable()
        java.lang.String windDirection, @org.jetbrains.annotations.Nullable()
        java.lang.Double precipitation, @org.jetbrains.annotations.Nullable()
        java.lang.Integer precipitationProb, @org.jetbrains.annotations.Nullable()
        java.lang.String sunrise, @org.jetbrains.annotations.Nullable()
        java.lang.String sunset, @org.jetbrains.annotations.Nullable()
        java.lang.String moonrise, @org.jetbrains.annotations.Nullable()
        java.lang.String moonset, long timestamp) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCityId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDate() {
            return null;
        }
        
        public final double getMaxTemp() {
            return 0.0;
        }
        
        public final double getMinTemp() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDayCondition() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getNightCondition() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDayIcon() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getNightIcon() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getHumidity() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getWindSpeed() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWindDirection() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getPrecipitation() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getPrecipitationProb() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getSunrise() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getSunset() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getMoonrise() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getMoonset() {
            return null;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component10() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component11() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component12() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component13() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component14() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component15() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component16() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component17() {
            return null;
        }
        
        public final long component18() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final double component3() {
            return 0.0;
        }
        
        public final double component4() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component7() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component8() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.weatherapp.domain.model.Weather.DailyForecast copy(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, @org.jetbrains.annotations.NotNull()
        java.lang.String date, double maxTemp, double minTemp, @org.jetbrains.annotations.NotNull()
        java.lang.String dayCondition, @org.jetbrains.annotations.NotNull()
        java.lang.String nightCondition, @org.jetbrains.annotations.NotNull()
        java.lang.String dayIcon, @org.jetbrains.annotations.NotNull()
        java.lang.String nightIcon, @org.jetbrains.annotations.Nullable()
        java.lang.Integer humidity, @org.jetbrains.annotations.Nullable()
        java.lang.Double windSpeed, @org.jetbrains.annotations.Nullable()
        java.lang.String windDirection, @org.jetbrains.annotations.Nullable()
        java.lang.Double precipitation, @org.jetbrains.annotations.Nullable()
        java.lang.Integer precipitationProb, @org.jetbrains.annotations.Nullable()
        java.lang.String sunrise, @org.jetbrains.annotations.Nullable()
        java.lang.String sunset, @org.jetbrains.annotations.Nullable()
        java.lang.String moonrise, @org.jetbrains.annotations.Nullable()
        java.lang.String moonset, long timestamp) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\u0010\u0010.\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0013H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0006H\u00c6\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\u0010\u00103\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u00104\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\u0010\u00107\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u00aa\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u00c6\u0001\u00a2\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010=\u001a\u00020\tH\u00d6\u0001J\t\u0010>\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\r\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u001bR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b \u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b)\u0010\u001b\u00a8\u0006?"}, d2 = {"Lcom/example/weatherapp/domain/model/Weather$HourlyForecast;", "", "cityId", "", "time", "temperature", "", "feelsLike", "humidity", "", "windSpeed", "windDirection", "pressure", "cloudCover", "weatherCondition", "iconCode", "precipitation", "precipitationProb", "timestamp", "", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;J)V", "getCityId", "()Ljava/lang/String;", "getCloudCover", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFeelsLike", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getHumidity", "getIconCode", "getPrecipitation", "getPrecipitationProb", "getPressure", "getTemperature", "()D", "getTime", "getTimestamp", "()J", "getWeatherCondition", "getWindDirection", "getWindSpeed", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;J)Lcom/example/weatherapp/domain/model/Weather$HourlyForecast;", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class HourlyForecast {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String cityId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String time = null;
        private final double temperature = 0.0;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double feelsLike = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer humidity = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double windSpeed = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String windDirection = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double pressure = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer cloudCover = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String weatherCondition = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String iconCode = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double precipitation = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer precipitationProb = null;
        private final long timestamp = 0L;
        
        public HourlyForecast(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, @org.jetbrains.annotations.NotNull()
        java.lang.String time, double temperature, @org.jetbrains.annotations.Nullable()
        java.lang.Double feelsLike, @org.jetbrains.annotations.Nullable()
        java.lang.Integer humidity, @org.jetbrains.annotations.Nullable()
        java.lang.Double windSpeed, @org.jetbrains.annotations.Nullable()
        java.lang.String windDirection, @org.jetbrains.annotations.Nullable()
        java.lang.Double pressure, @org.jetbrains.annotations.Nullable()
        java.lang.Integer cloudCover, @org.jetbrains.annotations.NotNull()
        java.lang.String weatherCondition, @org.jetbrains.annotations.NotNull()
        java.lang.String iconCode, @org.jetbrains.annotations.Nullable()
        java.lang.Double precipitation, @org.jetbrains.annotations.Nullable()
        java.lang.Integer precipitationProb, long timestamp) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCityId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTime() {
            return null;
        }
        
        public final double getTemperature() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getFeelsLike() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getHumidity() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getWindSpeed() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWindDirection() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getPressure() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getCloudCover() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getWeatherCondition() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getIconCode() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getPrecipitation() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getPrecipitationProb() {
            return null;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component10() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component11() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component12() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component13() {
            return null;
        }
        
        public final long component14() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final double component3() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component7() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component8() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.weatherapp.domain.model.Weather.HourlyForecast copy(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, @org.jetbrains.annotations.NotNull()
        java.lang.String time, double temperature, @org.jetbrains.annotations.Nullable()
        java.lang.Double feelsLike, @org.jetbrains.annotations.Nullable()
        java.lang.Integer humidity, @org.jetbrains.annotations.Nullable()
        java.lang.Double windSpeed, @org.jetbrains.annotations.Nullable()
        java.lang.String windDirection, @org.jetbrains.annotations.Nullable()
        java.lang.Double pressure, @org.jetbrains.annotations.Nullable()
        java.lang.Integer cloudCover, @org.jetbrains.annotations.NotNull()
        java.lang.String weatherCondition, @org.jetbrains.annotations.NotNull()
        java.lang.String iconCode, @org.jetbrains.annotations.Nullable()
        java.lang.Double precipitation, @org.jetbrains.annotations.Nullable()
        java.lang.Integer precipitationProb, long timestamp) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u000bH\u00c6\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006&"}, d2 = {"Lcom/example/weatherapp/domain/model/Weather$LifeIndex;", "", "cityId", "", "date", "type", "name", "level", "category", "description", "timestamp", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getCategory", "()Ljava/lang/String;", "getCityId", "getDate", "getDescription", "getLevel", "getName", "getTimestamp", "()J", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class LifeIndex {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String cityId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String date = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String type = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String level = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String category = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String description = null;
        private final long timestamp = 0L;
        
        public LifeIndex(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, @org.jetbrains.annotations.NotNull()
        java.lang.String date, @org.jetbrains.annotations.NotNull()
        java.lang.String type, @org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        java.lang.String level, @org.jetbrains.annotations.NotNull()
        java.lang.String category, @org.jetbrains.annotations.NotNull()
        java.lang.String description, long timestamp) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCityId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDate() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getType() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLevel() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCategory() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDescription() {
            return null;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component7() {
            return null;
        }
        
        public final long component8() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.weatherapp.domain.model.Weather.LifeIndex copy(@org.jetbrains.annotations.NotNull()
        java.lang.String cityId, @org.jetbrains.annotations.NotNull()
        java.lang.String date, @org.jetbrains.annotations.NotNull()
        java.lang.String type, @org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        java.lang.String level, @org.jetbrains.annotations.NotNull()
        java.lang.String category, @org.jetbrains.annotations.NotNull()
        java.lang.String description, long timestamp) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}