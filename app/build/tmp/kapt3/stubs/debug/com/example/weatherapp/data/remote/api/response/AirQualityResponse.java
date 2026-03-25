package com.example.weatherapp.data.remote.api.response;

@com.squareup.moshi.JsonClass(generateAdapter = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/example/weatherapp/data/remote/api/response/AirQualityResponse;", "", "code", "", "airQualityNow", "Lcom/example/weatherapp/data/remote/api/response/AirQualityResponse$AirQualityData;", "(Ljava/lang/String;Lcom/example/weatherapp/data/remote/api/response/AirQualityResponse$AirQualityData;)V", "getAirQualityNow", "()Lcom/example/weatherapp/data/remote/api/response/AirQualityResponse$AirQualityData;", "getCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AirQualityData", "app_debug"})
public final class AirQualityResponse {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String code = null;
    @org.jetbrains.annotations.Nullable()
    private final com.example.weatherapp.data.remote.api.response.AirQualityResponse.AirQualityData airQualityNow = null;
    
    public AirQualityResponse(@com.squareup.moshi.Json(name = "code")
    @org.jetbrains.annotations.NotNull()
    java.lang.String code, @com.squareup.moshi.Json(name = "now")
    @org.jetbrains.annotations.Nullable()
    com.example.weatherapp.data.remote.api.response.AirQualityResponse.AirQualityData airQualityNow) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCode() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.data.remote.api.response.AirQualityResponse.AirQualityData getAirQualityNow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.weatherapp.data.remote.api.response.AirQualityResponse.AirQualityData component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.weatherapp.data.remote.api.response.AirQualityResponse copy(@com.squareup.moshi.Json(name = "code")
    @org.jetbrains.annotations.NotNull()
    java.lang.String code, @com.squareup.moshi.Json(name = "now")
    @org.jetbrains.annotations.Nullable()
    com.example.weatherapp.data.remote.api.response.AirQualityResponse.AirQualityData airQualityNow) {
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
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jq\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006\'"}, d2 = {"Lcom/example/weatherapp/data/remote/api/response/AirQualityResponse$AirQualityData;", "", "aqi", "", "category", "primaryPollutant", "pm10", "pm2p5", "no2", "so2", "co", "o3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAqi", "()Ljava/lang/String;", "getCategory", "getCo", "getNo2", "getO3", "getPm10", "getPm2p5", "getPrimaryPollutant", "getSo2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class AirQualityData {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String aqi = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String category = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String primaryPollutant = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String pm10 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String pm2p5 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String no2 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String so2 = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String co = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String o3 = null;
        
        public AirQualityData(@com.squareup.moshi.Json(name = "aqi")
        @org.jetbrains.annotations.NotNull()
        java.lang.String aqi, @com.squareup.moshi.Json(name = "category")
        @org.jetbrains.annotations.NotNull()
        java.lang.String category, @com.squareup.moshi.Json(name = "primary")
        @org.jetbrains.annotations.Nullable()
        java.lang.String primaryPollutant, @com.squareup.moshi.Json(name = "pm10")
        @org.jetbrains.annotations.Nullable()
        java.lang.String pm10, @com.squareup.moshi.Json(name = "pm2p5")
        @org.jetbrains.annotations.Nullable()
        java.lang.String pm2p5, @com.squareup.moshi.Json(name = "no2")
        @org.jetbrains.annotations.Nullable()
        java.lang.String no2, @com.squareup.moshi.Json(name = "so2")
        @org.jetbrains.annotations.Nullable()
        java.lang.String so2, @com.squareup.moshi.Json(name = "co")
        @org.jetbrains.annotations.Nullable()
        java.lang.String co, @com.squareup.moshi.Json(name = "o3")
        @org.jetbrains.annotations.Nullable()
        java.lang.String o3) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getAqi() {
            return null;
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
        public final java.lang.String getPm10() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPm2p5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getNo2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getSo2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCo() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getO3() {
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
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.weatherapp.data.remote.api.response.AirQualityResponse.AirQualityData copy(@com.squareup.moshi.Json(name = "aqi")
        @org.jetbrains.annotations.NotNull()
        java.lang.String aqi, @com.squareup.moshi.Json(name = "category")
        @org.jetbrains.annotations.NotNull()
        java.lang.String category, @com.squareup.moshi.Json(name = "primary")
        @org.jetbrains.annotations.Nullable()
        java.lang.String primaryPollutant, @com.squareup.moshi.Json(name = "pm10")
        @org.jetbrains.annotations.Nullable()
        java.lang.String pm10, @com.squareup.moshi.Json(name = "pm2p5")
        @org.jetbrains.annotations.Nullable()
        java.lang.String pm2p5, @com.squareup.moshi.Json(name = "no2")
        @org.jetbrains.annotations.Nullable()
        java.lang.String no2, @com.squareup.moshi.Json(name = "so2")
        @org.jetbrains.annotations.Nullable()
        java.lang.String so2, @com.squareup.moshi.Json(name = "co")
        @org.jetbrains.annotations.Nullable()
        java.lang.String co, @com.squareup.moshi.Json(name = "o3")
        @org.jetbrains.annotations.Nullable()
        java.lang.String o3) {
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