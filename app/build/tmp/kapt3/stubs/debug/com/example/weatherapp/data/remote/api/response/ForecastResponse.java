package com.example.weatherapp.data.remote.api.response;

@com.squareup.moshi.JsonClass(generateAdapter = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005H\u00c6\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u001b"}, d2 = {"Lcom/example/weatherapp/data/remote/api/response/ForecastResponse;", "", "code", "", "dailyForecasts", "", "Lcom/example/weatherapp/data/remote/api/response/ForecastResponse$DailyForecast;", "hourlyForecasts", "Lcom/example/weatherapp/data/remote/api/response/ForecastResponse$HourlyForecast;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getDailyForecasts", "()Ljava/util/List;", "getHourlyForecasts", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "DailyForecast", "HourlyForecast", "app_debug"})
public final class ForecastResponse {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String code = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.DailyForecast> dailyForecasts = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.HourlyForecast> hourlyForecasts = null;
    
    public ForecastResponse(@com.squareup.moshi.Json(name = "code")
    @org.jetbrains.annotations.NotNull()
    java.lang.String code, @com.squareup.moshi.Json(name = "daily")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.DailyForecast> dailyForecasts, @com.squareup.moshi.Json(name = "hourly")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.HourlyForecast> hourlyForecasts) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCode() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.DailyForecast> getDailyForecasts() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.HourlyForecast> getHourlyForecasts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.DailyForecast> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.HourlyForecast> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.data.remote.api.response.ForecastResponse copy(@com.squareup.moshi.Json(name = "code")
    @org.jetbrains.annotations.NotNull()
    java.lang.String code, @com.squareup.moshi.Json(name = "daily")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.DailyForecast> dailyForecasts, @com.squareup.moshi.Json(name = "hourly")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.example.weatherapp.data.remote.api.response.ForecastResponse.HourlyForecast> hourlyForecasts) {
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
    
    @com.squareup.moshi.JsonClass(generateAdapter = true)
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00b7\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00bb\u0001\u00105\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00109\u001a\u00020:H\u00d6\u0001J\t\u0010;\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015\u00a8\u0006<"}, d2 = {"Lcom/example/weatherapp/data/remote/api/response/ForecastResponse$DailyForecast;", "", "date", "", "maxTemp", "minTemp", "dayCondition", "nightCondition", "dayIcon", "nightIcon", "humidity", "windSpeedDay", "windDirectionDay", "precipitation", "precipitationProb", "sunrise", "sunset", "moonrise", "moonset", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/lang/String;", "getDayCondition", "getDayIcon", "getHumidity", "getMaxTemp", "getMinTemp", "getMoonrise", "getMoonset", "getNightCondition", "getNightIcon", "getPrecipitation", "getPrecipitationProb", "getSunrise", "getSunset", "getWindDirectionDay", "getWindSpeedDay", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class DailyForecast {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String date = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String maxTemp = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String minTemp = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String dayCondition = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String nightCondition = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String dayIcon = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String nightIcon = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String humidity = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String windSpeedDay = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String windDirectionDay = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String precipitation = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String precipitationProb = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String sunrise = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String sunset = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String moonrise = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String moonset = null;
        
        public DailyForecast(@com.squareup.moshi.Json(name = "fxDate")
        @org.jetbrains.annotations.NotNull()
        java.lang.String date, @com.squareup.moshi.Json(name = "tempMax")
        @org.jetbrains.annotations.NotNull()
        java.lang.String maxTemp, @com.squareup.moshi.Json(name = "tempMin")
        @org.jetbrains.annotations.NotNull()
        java.lang.String minTemp, @com.squareup.moshi.Json(name = "textDay")
        @org.jetbrains.annotations.NotNull()
        java.lang.String dayCondition, @com.squareup.moshi.Json(name = "textNight")
        @org.jetbrains.annotations.NotNull()
        java.lang.String nightCondition, @com.squareup.moshi.Json(name = "iconDay")
        @org.jetbrains.annotations.NotNull()
        java.lang.String dayIcon, @com.squareup.moshi.Json(name = "iconNight")
        @org.jetbrains.annotations.NotNull()
        java.lang.String nightIcon, @com.squareup.moshi.Json(name = "humidity")
        @org.jetbrains.annotations.Nullable()
        java.lang.String humidity, @com.squareup.moshi.Json(name = "windSpeedDay")
        @org.jetbrains.annotations.Nullable()
        java.lang.String windSpeedDay, @com.squareup.moshi.Json(name = "windDirDay")
        @org.jetbrains.annotations.Nullable()
        java.lang.String windDirectionDay, @com.squareup.moshi.Json(name = "precip")
        @org.jetbrains.annotations.Nullable()
        java.lang.String precipitation, @com.squareup.moshi.Json(name = "precipProb")
        @org.jetbrains.annotations.Nullable()
        java.lang.String precipitationProb, @com.squareup.moshi.Json(name = "sunrise")
        @org.jetbrains.annotations.Nullable()
        java.lang.String sunrise, @com.squareup.moshi.Json(name = "sunset")
        @org.jetbrains.annotations.Nullable()
        java.lang.String sunset, @com.squareup.moshi.Json(name = "moonrise")
        @org.jetbrains.annotations.Nullable()
        java.lang.String moonrise, @com.squareup.moshi.Json(name = "moonset")
        @org.jetbrains.annotations.Nullable()
        java.lang.String moonset) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDate() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMaxTemp() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMinTemp() {
            return null;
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
        public final java.lang.String getHumidity() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWindSpeedDay() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWindDirectionDay() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPrecipitation() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPrecipitationProb() {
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
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component10() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component11() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component12() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component13() {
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
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component8() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.weatherapp.data.remote.api.response.ForecastResponse.DailyForecast copy(@com.squareup.moshi.Json(name = "fxDate")
        @org.jetbrains.annotations.NotNull()
        java.lang.String date, @com.squareup.moshi.Json(name = "tempMax")
        @org.jetbrains.annotations.NotNull()
        java.lang.String maxTemp, @com.squareup.moshi.Json(name = "tempMin")
        @org.jetbrains.annotations.NotNull()
        java.lang.String minTemp, @com.squareup.moshi.Json(name = "textDay")
        @org.jetbrains.annotations.NotNull()
        java.lang.String dayCondition, @com.squareup.moshi.Json(name = "textNight")
        @org.jetbrains.annotations.NotNull()
        java.lang.String nightCondition, @com.squareup.moshi.Json(name = "iconDay")
        @org.jetbrains.annotations.NotNull()
        java.lang.String dayIcon, @com.squareup.moshi.Json(name = "iconNight")
        @org.jetbrains.annotations.NotNull()
        java.lang.String nightIcon, @com.squareup.moshi.Json(name = "humidity")
        @org.jetbrains.annotations.Nullable()
        java.lang.String humidity, @com.squareup.moshi.Json(name = "windSpeedDay")
        @org.jetbrains.annotations.Nullable()
        java.lang.String windSpeedDay, @com.squareup.moshi.Json(name = "windDirDay")
        @org.jetbrains.annotations.Nullable()
        java.lang.String windDirectionDay, @com.squareup.moshi.Json(name = "precip")
        @org.jetbrains.annotations.Nullable()
        java.lang.String precipitation, @com.squareup.moshi.Json(name = "precipProb")
        @org.jetbrains.annotations.Nullable()
        java.lang.String precipitationProb, @com.squareup.moshi.Json(name = "sunrise")
        @org.jetbrains.annotations.Nullable()
        java.lang.String sunrise, @com.squareup.moshi.Json(name = "sunset")
        @org.jetbrains.annotations.Nullable()
        java.lang.String sunset, @com.squareup.moshi.Json(name = "moonrise")
        @org.jetbrains.annotations.Nullable()
        java.lang.String moonrise, @com.squareup.moshi.Json(name = "moonset")
        @org.jetbrains.annotations.Nullable()
        java.lang.String moonset) {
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
    
    @com.squareup.moshi.JsonClass(generateAdapter = true)
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\u0091\u0001\u0010)\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011\u00a8\u00060"}, d2 = {"Lcom/example/weatherapp/data/remote/api/response/ForecastResponse$HourlyForecast;", "", "time", "", "temperature", "feelsLike", "humidity", "windSpeed", "windDirection", "pressure", "cloudCover", "weatherCondition", "iconCode", "precipitation", "precipitationProb", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCloudCover", "()Ljava/lang/String;", "getFeelsLike", "getHumidity", "getIconCode", "getPrecipitation", "getPrecipitationProb", "getPressure", "getTemperature", "getTime", "getWeatherCondition", "getWindDirection", "getWindSpeed", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class HourlyForecast {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String time = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String temperature = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String feelsLike = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String humidity = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String windSpeed = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String windDirection = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String pressure = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String cloudCover = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String weatherCondition = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String iconCode = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String precipitation = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String precipitationProb = null;
        
        public HourlyForecast(@com.squareup.moshi.Json(name = "fxTime")
        @org.jetbrains.annotations.NotNull()
        java.lang.String time, @com.squareup.moshi.Json(name = "temp")
        @org.jetbrains.annotations.NotNull()
        java.lang.String temperature, @com.squareup.moshi.Json(name = "feelsLike")
        @org.jetbrains.annotations.Nullable()
        java.lang.String feelsLike, @com.squareup.moshi.Json(name = "humidity")
        @org.jetbrains.annotations.Nullable()
        java.lang.String humidity, @com.squareup.moshi.Json(name = "windSpeed")
        @org.jetbrains.annotations.Nullable()
        java.lang.String windSpeed, @com.squareup.moshi.Json(name = "windDir")
        @org.jetbrains.annotations.Nullable()
        java.lang.String windDirection, @com.squareup.moshi.Json(name = "pressure")
        @org.jetbrains.annotations.Nullable()
        java.lang.String pressure, @com.squareup.moshi.Json(name = "cloud")
        @org.jetbrains.annotations.Nullable()
        java.lang.String cloudCover, @com.squareup.moshi.Json(name = "text")
        @org.jetbrains.annotations.NotNull()
        java.lang.String weatherCondition, @com.squareup.moshi.Json(name = "icon")
        @org.jetbrains.annotations.NotNull()
        java.lang.String iconCode, @com.squareup.moshi.Json(name = "precip")
        @org.jetbrains.annotations.Nullable()
        java.lang.String precipitation, @com.squareup.moshi.Json(name = "pop")
        @org.jetbrains.annotations.Nullable()
        java.lang.String precipitationProb) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTime() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTemperature() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getFeelsLike() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getHumidity() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWindSpeed() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWindDirection() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPressure() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCloudCover() {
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
        public final java.lang.String getPrecipitation() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPrecipitationProb() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component10() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component11() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component12() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component7() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component8() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.weatherapp.data.remote.api.response.ForecastResponse.HourlyForecast copy(@com.squareup.moshi.Json(name = "fxTime")
        @org.jetbrains.annotations.NotNull()
        java.lang.String time, @com.squareup.moshi.Json(name = "temp")
        @org.jetbrains.annotations.NotNull()
        java.lang.String temperature, @com.squareup.moshi.Json(name = "feelsLike")
        @org.jetbrains.annotations.Nullable()
        java.lang.String feelsLike, @com.squareup.moshi.Json(name = "humidity")
        @org.jetbrains.annotations.Nullable()
        java.lang.String humidity, @com.squareup.moshi.Json(name = "windSpeed")
        @org.jetbrains.annotations.Nullable()
        java.lang.String windSpeed, @com.squareup.moshi.Json(name = "windDir")
        @org.jetbrains.annotations.Nullable()
        java.lang.String windDirection, @com.squareup.moshi.Json(name = "pressure")
        @org.jetbrains.annotations.Nullable()
        java.lang.String pressure, @com.squareup.moshi.Json(name = "cloud")
        @org.jetbrains.annotations.Nullable()
        java.lang.String cloudCover, @com.squareup.moshi.Json(name = "text")
        @org.jetbrains.annotations.NotNull()
        java.lang.String weatherCondition, @com.squareup.moshi.Json(name = "icon")
        @org.jetbrains.annotations.NotNull()
        java.lang.String iconCode, @com.squareup.moshi.Json(name = "precip")
        @org.jetbrains.annotations.Nullable()
        java.lang.String precipitation, @com.squareup.moshi.Json(name = "pop")
        @org.jetbrains.annotations.Nullable()
        java.lang.String precipitationProb) {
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