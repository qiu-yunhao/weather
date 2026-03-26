# Project-specific R8 / ProGuard rules.
#
# Note: app/build.gradle.kts currently has `isMinifyEnabled = false` for release,
# so these rules are not active yet. They are kept correct and minimal so the
# project is ready if shrinking/obfuscation is enabled later.

# Retrofit reflects on generic signatures and HTTP annotations.
-keepattributes Signature,InnerClasses,EnclosingMethod
-keepattributes RuntimeVisibleAnnotations,RuntimeVisibleParameterAnnotations
-keepclassmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}
-dontwarn org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
-keep,allowobfuscation interface retrofit2.Call
-keep,allowobfuscation class retrofit2.Response
-keep,allowobfuscation class kotlin.coroutines.Continuation

# Moshi is configured with KotlinJsonAdapterFactory (reflection), so keep the app's
# API response models to avoid obfuscation breaking reflective parsing.
-keep class com.example.weatherapp.data.remote.api.response.** { *; }

# Room-generated implementations reference the database subclass.
-keep class * extends androidx.room.RoomDatabase

# QWeather SDK uses reflection internally; keep its public API and model packages.
-keep class com.qweather.sdk.QWeather { *; }
-keep class com.qweather.sdk.JWTGenerator { *; }
-keep interface com.qweather.sdk.Callback { *; }
-keep interface com.qweather.sdk.TokenGenerator { *; }
-keep class com.qweather.sdk.basic.** { *; }
-keep class com.qweather.sdk.parameter.** { *; }
-keep class com.qweather.sdk.response.** { *; }
