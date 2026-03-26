package com.example.weatherapp.di

import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.remote.api.WeatherApi
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.io.IOException
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Base64
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private val legacyHosts = setOf(
        "https://api.qweather.com/",
        "https://devapi.qweather.com/",
        "https://geoapi.qweather.com/"
    )

    private val expirationFormatter: DateTimeFormatter = DateTimeFormatter
        .ofPattern("yyyy-MM-dd HH:mm:ss")
        .withZone(ZoneId.systemDefault())

    private data class Credential(
        val headerName: String,
        val headerValue: String
    )

    private fun isPlaceholderValue(value: String): Boolean {
        return value.contains("YOUR_KEY_ID") ||
            value.contains("YOUR_PROJECT_ID") ||
            value == "your_api_token_here" ||
            value == "your_api_key_here"
    }

    private fun decodeJwtPayload(token: String): String? {
        val parts = token.split(".")
        if (parts.size < 2) return null

        return try {
            val payload = parts[1]
                .replace('-', '+')
                .replace('_', '/')
                .let { value ->
                    val padding = (4 - value.length % 4) % 4
                    value + "=".repeat(padding)
                }
            String(Base64.getDecoder().decode(payload))
        } catch (_: Exception) {
            null
        }
    }

    private fun extractJwtExpirationSeconds(token: String): Long? {
        val payload = decodeJwtPayload(token) ?: return null
        val match = Regex("\"exp\"\\s*:\\s*(\\d+)").find(payload) ?: return null
        return match.groupValues[1].toLongOrNull()
    }

    private fun resolveCredential(): Credential {
        val apiKey = BuildConfig.WEATHER_API_KEY.trim()
        val apiToken = BuildConfig.WEATHER_API_TOKEN.trim()

        if (apiKey.isNotBlank() && !isPlaceholderValue(apiKey)) {
            return Credential(
                headerName = "X-QW-Api-Key",
                headerValue = apiKey
            )
        }

        if (apiToken.isBlank() || isPlaceholderValue(apiToken)) {
            throw IOException(
                "Missing QWeather credential. Set WEATHER_API_KEY or WEATHER_API_TOKEN in gradle.properties."
            )
        }

        val expirationSeconds = extractJwtExpirationSeconds(apiToken)
        if (expirationSeconds != null && Instant.now().epochSecond >= expirationSeconds) {
            val expiration = expirationFormatter.format(Instant.ofEpochSecond(expirationSeconds))
            throw IOException(
                "QWeather JWT expired at $expiration. Regenerate WEATHER_API_TOKEN or set WEATHER_API_KEY."
            )
        }

        return Credential(
            headerName = "Authorization",
            headerValue = "Bearer $apiToken"
        )
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

        return OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor)
            .addInterceptor { chain ->
                val apiHost = BuildConfig.WEATHER_API_HOST

                if (apiHost.isBlank() || legacyHosts.contains(apiHost)) {
                    throw IOException("Invalid QWeather API host. Set WEATHER_API_HOST to your dedicated API Host from the QWeather console.")
                }

                val credential = resolveCredential()
                val request = chain.request()
                    .newBuilder()
                    .header("Content-Type", "application/json")
                    .header(credential.headerName, credential.headerValue)
                    .build()

                chain.proceed(request)
            }
            .build()
    }

    @Provides
    @Singleton
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
        moshi: Moshi
    ): Retrofit {
        val baseUrl = BuildConfig.WEATHER_API_HOST.ifBlank { "https://invalid.qweather.local/" }
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    @Provides
    @Singleton
    fun provideWeatherApi(retrofit: Retrofit): WeatherApi {
        return retrofit.create(WeatherApi::class.java)
    }
}
