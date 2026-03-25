package com.example.weatherapp.data.remote.api.response

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SearchCityResponse(
    @Json(name = "code")
    val code: String,
    
    @Json(name = "location")
    val locations: List<CityLocation>?
) {
    @JsonClass(generateAdapter = true)
    data class CityLocation(
        @Json(name = "id")
        val id: String,
        
        @Json(name = "name")
        val name: String,
        
        @Json(name = "country")
        val country: String,
        
        @Json(name = "adm1")
        val adminArea1: String?,
        
        @Json(name = "adm2")
        val adminArea2: String?,
        
        @Json(name = "lat")
        val latitude: String,
        
        @Json(name = "lon")
        val longitude: String,
        
        @Json(name = "tz")
        val timezone: String?,
        
        @Json(name = "utcOffset")
        val utcOffset: String?
    )
}