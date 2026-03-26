package com.example.weatherapp;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0012\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\""}, d2 = {"Lcom/example/weatherapp/MainActivity;", "Landroidx/activity/ComponentActivity;", "()V", "cityRepository", "Lcom/example/weatherapp/domain/repository/CityRepository;", "getCityRepository", "()Lcom/example/weatherapp/domain/repository/CityRepository;", "setCityRepository", "(Lcom/example/weatherapp/domain/repository/CityRepository;)V", "geoService", "Lcom/example/weatherapp/data/location/GeoService;", "getGeoService", "()Lcom/example/weatherapp/data/location/GeoService;", "setGeoService", "(Lcom/example/weatherapp/data/location/GeoService;)V", "locationPermissionRequest", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "locationService", "Lcom/example/weatherapp/data/location/LocationService;", "getLocationService", "()Lcom/example/weatherapp/data/location/LocationService;", "setLocationService", "(Lcom/example/weatherapp/data/location/LocationService;)V", "checkLocationPermission", "", "handleLocationAcquired", "latitude", "", "longitude", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "app_debug"})
public final class MainActivity extends androidx.activity.ComponentActivity {
    @javax.inject.Inject()
    public com.example.weatherapp.data.location.LocationService locationService;
    @javax.inject.Inject()
    public com.example.weatherapp.domain.repository.CityRepository cityRepository;
    @javax.inject.Inject()
    public com.example.weatherapp.data.location.GeoService geoService;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> locationPermissionRequest = null;
    
    public MainActivity() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.data.location.LocationService getLocationService() {
        return null;
    }
    
    public final void setLocationService(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.location.LocationService p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.domain.repository.CityRepository getCityRepository() {
        return null;
    }
    
    public final void setCityRepository(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.repository.CityRepository p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.data.location.GeoService getGeoService() {
        return null;
    }
    
    public final void setGeoService(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.data.location.GeoService p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void checkLocationPermission() {
    }
    
    private final void handleLocationAcquired(double latitude, double longitude) {
    }
}