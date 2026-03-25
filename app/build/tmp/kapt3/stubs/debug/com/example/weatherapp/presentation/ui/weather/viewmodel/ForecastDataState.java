package com.example.weatherapp.presentation.ui.weather.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0012J\u0015\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\u00c6\u0003J\u0015\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003H\u00c6\u0003J\u0011\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003H\u00c6\u0003J\u0015\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\t\u0010&\u001a\u00020\u000fH\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u007f\u0010(\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00032\u0014\b\u0002\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001J\u0013\u0010)\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\t\u0010-\u001a\u00020\u0011H\u00d6\u0001R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001cR\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014\u00a8\u0006."}, d2 = {"Lcom/example/weatherapp/presentation/ui/weather/viewmodel/ForecastDataState;", "", "dailyForecast", "Lcom/example/weatherapp/presentation/common/UiState;", "", "Lcom/example/weatherapp/domain/model/Weather$DailyForecast;", "hourlyForecast", "Lcom/example/weatherapp/domain/model/Weather$HourlyForecast;", "airQuality", "Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "lifeIndices", "Lcom/example/weatherapp/domain/model/Weather$LifeIndex;", "currentCity", "Lcom/example/weatherapp/domain/model/City;", "isLoading", "", "errorMessage", "", "(Lcom/example/weatherapp/presentation/common/UiState;Lcom/example/weatherapp/presentation/common/UiState;Lcom/example/weatherapp/presentation/common/UiState;Lcom/example/weatherapp/presentation/common/UiState;Lcom/example/weatherapp/domain/model/City;ZLjava/lang/String;)V", "getAirQuality", "()Lcom/example/weatherapp/presentation/common/UiState;", "getCurrentCity", "()Lcom/example/weatherapp/domain/model/City;", "getDailyForecast", "getErrorMessage", "()Ljava/lang/String;", "hasData", "getHasData", "()Z", "hasError", "getHasError", "getHourlyForecast", "getLifeIndices", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class ForecastDataState {
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>> dailyForecast = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>> hourlyForecast = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.AirQuality> airQuality = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex>> lifeIndices = null;
    @org.jetbrains.annotations.Nullable()
    private final com.example.weatherapp.domain.model.City currentCity = null;
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorMessage = null;
    
    public ForecastDataState(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>> dailyForecast, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>> hourlyForecast, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.AirQuality> airQuality, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex>> lifeIndices, @org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.City currentCity, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>> getDailyForecast() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>> getHourlyForecast() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.AirQuality> getAirQuality() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex>> getLifeIndices() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.City getCurrentCity() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorMessage() {
        return null;
    }
    
    public final boolean getHasError() {
        return false;
    }
    
    public final boolean getHasData() {
        return false;
    }
    
    public ForecastDataState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.AirQuality> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.common.UiState<java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex>> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.City component5() {
        return null;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastDataState copy(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>> dailyForecast, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>> hourlyForecast, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.AirQuality> airQuality, @org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex>> lifeIndices, @org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.City currentCity, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage) {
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