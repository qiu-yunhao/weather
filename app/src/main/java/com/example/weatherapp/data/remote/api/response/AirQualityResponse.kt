package com.example.weatherapp.data.remote.api.response

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AirQualityResponse(
    @Json(name = "code")
    val code: String?,
    @Json(name = "indexes")
    val indexes: List<AirQualityIndex>?,
    @Json(name = "pollutants")
    val pollutants: List<AirQualityPollutant>?
) {
    @JsonClass(generateAdapter = true)
    data class AirQualityIndex(
        @Json(name = "code")
        val code: String?,
        @Json(name = "name")
        val name: String?,
        @Json(name = "aqi")
        val aqi: Int?,
        @Json(name = "aqiDisplay")
        val aqiDisplay: String?,
        @Json(name = "level")
        val level: String?,
        @Json(name = "category")
        val category: String?,
        @Json(name = "primaryPollutant")
        val primaryPollutant: AirQualityPrimaryPollutant?
    )

    @JsonClass(generateAdapter = true)
    data class AirQualityPrimaryPollutant(
        @Json(name = "code")
        val code: String?,
        @Json(name = "name")
        val name: String?,
        @Json(name = "fullName")
        val fullName: String?
    )

    @JsonClass(generateAdapter = true)
    data class AirQualityPollutant(
        @Json(name = "code")
        val code: String?,
        @Json(name = "name")
        val name: String?,
        @Json(name = "fullName")
        val fullName: String?,
        @Json(name = "concentration")
        val concentration: AirQualityConcentration?
    )

    @JsonClass(generateAdapter = true)
    data class AirQualityConcentration(
        @Json(name = "value")
        val value: Double?,
        @Json(name = "unit")
        val unit: String?
    )
}
