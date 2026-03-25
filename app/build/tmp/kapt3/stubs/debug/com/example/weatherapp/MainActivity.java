package com.example.weatherapp;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0012\u0010 \u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014R \u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u00a8\u0006#"}, d2 = {"Lcom/example/weatherapp/MainActivity;", "Landroidx/activity/ComponentActivity;", "()V", "cityRepository", "error/NonExistentClass", "getCityRepository", "()Lerror/NonExistentClass;", "setCityRepository", "(Lerror/NonExistentClass;)V", "Lerror/NonExistentClass;", "geoService", "Lcom/example/weatherapp/data/location/GeoService;", "getGeoService", "()Lcom/example/weatherapp/data/location/GeoService;", "setGeoService", "(Lcom/example/weatherapp/data/location/GeoService;)V", "locationPermissionRequest", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "locationService", "Lcom/example/weatherapp/data/location/LocationService;", "getLocationService", "()Lcom/example/weatherapp/data/location/LocationService;", "setLocationService", "(Lcom/example/weatherapp/data/location/LocationService;)V", "checkLocationPermission", "", "handleLocationAcquired", "latitude", "", "longitude", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "app_debug"})
public final class MainActivity extends androidx.activity.ComponentActivity {
    @javax.inject.Inject()
    public com.example.weatherapp.data.location.LocationService locationService;
    @javax.inject.Inject()
    public error.NonExistentClass cityRepository;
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
    public final error.NonExistentClass getCityRepository() {
        return null;
    }
    
    public final void setCityRepository(@org.jetbrains.annotations.NotNull()
    error.NonExistentClass p0) {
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