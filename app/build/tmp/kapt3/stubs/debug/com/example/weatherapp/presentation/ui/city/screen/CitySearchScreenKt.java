package com.example.weatherapp.presentation.ui.city.screen;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a2\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a\b\u0010\u0007\u001a\u00020\u0001H\u0007\u001a\u001a\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001a0\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001aB\u0010\u0013\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00192\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u00a8\u0006\u001a"}, d2 = {"CitySearchScreen", "", "viewModel", "Lcom/example/weatherapp/presentation/ui/city/viewmodel/CitySearchViewModel;", "onNavigateBack", "Lkotlin/Function0;", "onCityAdded", "CitySearchScreenPreview", "EmptySearchResults", "query", "", "modifier", "Landroidx/compose/ui/Modifier;", "SearchResultItem", "city", "Lcom/example/weatherapp/domain/model/City;", "isAdded", "", "onAddClick", "SearchResultsList", "cities", "", "addedCities", "", "onAddCity", "Lkotlin/Function1;", "app_debug"})
public final class CitySearchScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void CitySearchScreen(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.presentation.ui.city.viewmodel.CitySearchViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onCityAdded) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SearchResultsList(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.weatherapp.domain.model.City> cities, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> addedCities, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.weatherapp.domain.model.City, kotlin.Unit> onAddCity, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SearchResultItem(@org.jetbrains.annotations.NotNull()
    com.example.weatherapp.domain.model.City city, boolean isAdded, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onAddClick, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmptySearchResults(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CitySearchScreenPreview() {
    }
}