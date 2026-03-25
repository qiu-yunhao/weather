package com.example.weatherapp.presentation.navigation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00122\u00020\u0001:\u0005\u0011\u0012\u0013\u0014\u0015B+\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r\u0082\u0001\u0004\u0016\u0017\u0018\u0019\u00a8\u0006\u001a"}, d2 = {"Lcom/example/weatherapp/presentation/navigation/BottomNavItem;", "", "destination", "Lcom/example/weatherapp/presentation/navigation/Destination;", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "selectedIcon", "(Lcom/example/weatherapp/presentation/navigation/Destination;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getDestination", "()Lcom/example/weatherapp/presentation/navigation/Destination;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getLabel", "()Ljava/lang/String;", "getSelectedIcon", "Cities", "Companion", "CurrentWeather", "Forecast", "Settings", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem$Cities;", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem$CurrentWeather;", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem$Forecast;", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem$Settings;", "app_debug"})
public abstract class BottomNavItem {
    @org.jetbrains.annotations.NotNull()
    private final com.example.weatherapp.presentation.navigation.Destination destination = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String label = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.graphics.vector.ImageVector icon = null;
    @org.jetbrains.annotations.Nullable()
    private final androidx.compose.ui.graphics.vector.ImageVector selectedIcon = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.example.weatherapp.presentation.navigation.BottomNavItem> items = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.weatherapp.presentation.navigation.BottomNavItem.Companion Companion = null;
    
    private BottomNavItem(com.example.weatherapp.presentation.navigation.Destination destination, java.lang.String label, androidx.compose.ui.graphics.vector.ImageVector icon, androidx.compose.ui.graphics.vector.ImageVector selectedIcon) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.presentation.navigation.Destination getDestination() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLabel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.graphics.vector.ImageVector getIcon() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final androidx.compose.ui.graphics.vector.ImageVector getSelectedIcon() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/navigation/BottomNavItem$Cities;", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem;", "()V", "app_debug"})
    public static final class Cities extends com.example.weatherapp.presentation.navigation.BottomNavItem {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.weatherapp.presentation.navigation.BottomNavItem.Cities INSTANCE = null;
        
        private Cities() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/example/weatherapp/presentation/navigation/BottomNavItem$Companion;", "", "()V", "items", "", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem;", "getItems", "()Ljava/util/List;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.example.weatherapp.presentation.navigation.BottomNavItem> getItems() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/navigation/BottomNavItem$CurrentWeather;", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem;", "()V", "app_debug"})
    public static final class CurrentWeather extends com.example.weatherapp.presentation.navigation.BottomNavItem {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.weatherapp.presentation.navigation.BottomNavItem.CurrentWeather INSTANCE = null;
        
        private CurrentWeather() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/navigation/BottomNavItem$Forecast;", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem;", "()V", "app_debug"})
    public static final class Forecast extends com.example.weatherapp.presentation.navigation.BottomNavItem {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.weatherapp.presentation.navigation.BottomNavItem.Forecast INSTANCE = null;
        
        private Forecast() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/weatherapp/presentation/navigation/BottomNavItem$Settings;", "Lcom/example/weatherapp/presentation/navigation/BottomNavItem;", "()V", "app_debug"})
    public static final class Settings extends com.example.weatherapp.presentation.navigation.BottomNavItem {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.weatherapp.presentation.navigation.BottomNavItem.Settings INSTANCE = null;
        
        private Settings() {
        }
    }
}