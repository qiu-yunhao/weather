package com.example.weatherapp.presentation.ui.weather.screen;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\"\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u001a\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a&\u0010\n\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b0\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u001a\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\"\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007\u001a\u001a\u0010\u0014\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00152\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a&\u0010\u0016\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000b0\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u001a\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a&\u0010\u001a\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000b0\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a%\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0013\u00a2\u0006\u0002\b\u001dH\u0007\u001a\u0015\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002\u00a2\u0006\u0002\u0010\"\u001a\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u000eH\u0003\u00a2\u0006\u0002\u0010%\u00a8\u0006&"}, d2 = {"AirQualityTab", "", "uiState", "Lcom/example/weatherapp/presentation/common/UiState;", "Lcom/example/weatherapp/domain/model/Weather$AirQuality;", "modifier", "Landroidx/compose/ui/Modifier;", "DailyForecastItem", "forecast", "Lcom/example/weatherapp/domain/model/Weather$DailyForecast;", "DailyForecastTab", "", "EmptyDataMessage", "message", "", "ForecastScreen", "viewModel", "Lcom/example/weatherapp/presentation/ui/weather/viewmodel/ForecastViewModel;", "onNavigateBack", "Lkotlin/Function0;", "HourlyForecastItem", "Lcom/example/weatherapp/domain/model/Weather$HourlyForecast;", "HourlyForecastTab", "LifeIndexItem", "index", "Lcom/example/weatherapp/domain/model/Weather$LifeIndex;", "LifeIndicesTab", "RowWithSpacing", "content", "Landroidx/compose/runtime/Composable;", "getAqiColor", "Landroidx/compose/ui/graphics/Color;", "aqi", "", "(I)J", "getIndexColor", "level", "(Ljava/lang/String;)J", "app_debug"})
public final class ForecastScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void ForecastScreen(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.ui.weather.viewmodel.ForecastViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DailyForecastTab(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.DailyForecast>> uiState, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DailyForecastItem(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.model.Weather.DailyForecast forecast, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void HourlyForecastTab(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.HourlyForecast>> uiState, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void HourlyForecastItem(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.model.Weather.HourlyForecast forecast, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void AirQualityTab(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<com.example.weatherapp.domain.model.Weather.AirQuality> uiState, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LifeIndicesTab(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.common.UiState<? extends java.util.List<com.example.weatherapp.domain.model.Weather.LifeIndex>> uiState, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LifeIndexItem(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.model.Weather.LifeIndex index, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void RowWithSpacing(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> content) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmptyDataMessage(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    private static final long getAqiColor(int aqi) {
        return 0L;
    }
    
    @androidx.compose.runtime.Composable()
    private static final long getIndexColor(java.lang.String level) {
        return 0L;
    }
}