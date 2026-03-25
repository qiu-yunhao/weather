package com.example.weatherapp.data.remote.api.response;

@com.squareup.moshi.JsonClass(generateAdapter = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/example/weatherapp/data/remote/api/response/SearchCityResponse;", "", "code", "", "locations", "", "Lcom/example/weatherapp/data/remote/api/response/SearchCityResponse$CityLocation;", "(Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getLocations", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "CityLocation", "app_debug"})
public final class SearchCityResponse {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String code = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.example.weatherapp.data.remote.api.response.SearchCityResponse.CityLocation> locations = null;
    
    public SearchCityResponse(@com.squareup.moshi.Json(name = "code")
    @org.jetbrains.annotations.NotNull()
    java.lang.String code, @com.squareup.moshi.Json(name = "location")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.example.weatherapp.data.remote.api.response.SearchCityResponse.CityLocation> locations) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCode() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.example.weatherapp.data.remote.api.response.SearchCityResponse.CityLocation> getLocations() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.example.weatherapp.data.remote.api.response.SearchCityResponse.CityLocation> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.data.remote.api.response.SearchCityResponse copy(@com.squareup.moshi.Json(name = "code")
    @org.jetbrains.annotations.NotNull()
    java.lang.String code, @com.squareup.moshi.Json(name = "location")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.example.weatherapp.data.remote.api.response.SearchCityResponse.CityLocation> locations) {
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
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jk\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006\'"}, d2 = {"Lcom/example/weatherapp/data/remote/api/response/SearchCityResponse$CityLocation;", "", "id", "", "name", "country", "adminArea1", "adminArea2", "latitude", "longitude", "timezone", "utcOffset", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdminArea1", "()Ljava/lang/String;", "getAdminArea2", "getCountry", "getId", "getLatitude", "getLongitude", "getName", "getTimezone", "getUtcOffset", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class CityLocation {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String id = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String country = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String adminArea1 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String adminArea2 = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String latitude = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String longitude = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String timezone = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String utcOffset = null;
        
        public CityLocation(@com.squareup.moshi.Json(name = "id")
        @org.jetbrains.annotations.NotNull()
        java.lang.String id, @com.squareup.moshi.Json(name = "name")
        @org.jetbrains.annotations.NotNull()
        java.lang.String name, @com.squareup.moshi.Json(name = "country")
        @org.jetbrains.annotations.NotNull()
        java.lang.String country, @com.squareup.moshi.Json(name = "adm1")
        @org.jetbrains.annotations.Nullable()
        java.lang.String adminArea1, @com.squareup.moshi.Json(name = "adm2")
        @org.jetbrains.annotations.Nullable()
        java.lang.String adminArea2, @com.squareup.moshi.Json(name = "lat")
        @org.jetbrains.annotations.NotNull()
        java.lang.String latitude, @com.squareup.moshi.Json(name = "lon")
        @org.jetbrains.annotations.NotNull()
        java.lang.String longitude, @com.squareup.moshi.Json(name = "tz")
        @org.jetbrains.annotations.Nullable()
        java.lang.String timezone, @com.squareup.moshi.Json(name = "utcOffset")
        @org.jetbrains.annotations.Nullable()
        java.lang.String utcOffset) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCountry() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getAdminArea1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getAdminArea2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLatitude() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLongitude() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getTimezone() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getUtcOffset() {
            return null;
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
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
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
        public final com.example.weatherapp.data.remote.api.response.SearchCityResponse.CityLocation copy(@com.squareup.moshi.Json(name = "id")
        @org.jetbrains.annotations.NotNull()
        java.lang.String id, @com.squareup.moshi.Json(name = "name")
        @org.jetbrains.annotations.NotNull()
        java.lang.String name, @com.squareup.moshi.Json(name = "country")
        @org.jetbrains.annotations.NotNull()
        java.lang.String country, @com.squareup.moshi.Json(name = "adm1")
        @org.jetbrains.annotations.Nullable()
        java.lang.String adminArea1, @com.squareup.moshi.Json(name = "adm2")
        @org.jetbrains.annotations.Nullable()
        java.lang.String adminArea2, @com.squareup.moshi.Json(name = "lat")
        @org.jetbrains.annotations.NotNull()
        java.lang.String latitude, @com.squareup.moshi.Json(name = "lon")
        @org.jetbrains.annotations.NotNull()
        java.lang.String longitude, @com.squareup.moshi.Json(name = "tz")
        @org.jetbrains.annotations.Nullable()
        java.lang.String timezone, @com.squareup.moshi.Json(name = "utcOffset")
        @org.jetbrains.annotations.Nullable()
        java.lang.String utcOffset) {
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