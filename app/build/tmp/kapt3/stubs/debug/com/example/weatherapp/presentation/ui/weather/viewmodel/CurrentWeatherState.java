package com.example.weatherapp.presentation.ui.weather.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u00c6\u0003J7\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013\u00a8\u0006 "}, d2 = {"Lcom/example/weatherapp/presentation/ui/weather/viewmodel/CurrentWeatherState;", "", "currentCity", "Lcom/example/weatherapp/domain/model/City;", "currentWeather", "Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "isLoading", "", "errorMessage", "", "(Lcom/example/weatherapp/domain/model/City;Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;ZLjava/lang/String;)V", "getCurrentCity", "()Lcom/example/weatherapp/domain/model/City;", "getCurrentWeather", "()Lcom/example/weatherapp/domain/model/Weather$CurrentWeather;", "getErrorMessage", "()Ljava/lang/String;", "hasData", "getHasData", "()Z", "hasError", "getHasError", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class CurrentWeatherState {
    @org.jetbrains.annotations.Nullable()
    private final com.example.weatherapp.domain.model.City currentCity = null;
    @org.jetbrains.annotations.Nullable()
    private final com.example.weatherapp.domain.model.Weather.CurrentWeather currentWeather = null;
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorMessage = null;
    
    public CurrentWeatherState(@org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.City currentCity, @org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.Weather.CurrentWeather currentWeather, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.City getCurrentCity() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.Weather.CurrentWeather getCurrentWeather() {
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
    
    public CurrentWeatherState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.City component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.domain.model.Weather.CurrentWeather component2() {
        return null;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.ui.weather.viewmodel.CurrentWeatherState copy(@org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.City currentCity, @org.jetbrains.annotations.Nullable()
    com.example.weatherapp.domain.model.Weather.CurrentWeather currentWeather, boolean isLoading, @org.jetbrains.annotations.Nullable()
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