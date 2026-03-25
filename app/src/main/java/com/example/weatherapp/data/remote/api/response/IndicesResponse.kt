package com.example.weatherapp.data.remote.api.response

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class IndicesResponse(
    @Json(name = "code")
    val code: String,
    
    @Json(name = "daily")
    val dailyIndices: List<LifeIndex>?
) {
    @JsonClass(generateAdapter = true)
    data class LifeIndex(
        @Json(name = "date")
        val date: String,
        
        @Json(name = "type")
        val type: String,
        
        @Json(name = "name")
        val name: String,
        
        @Json(name = "level")
        val level: String,
        
        @Json(name = "category")
        val category: String,
        
        @Json(name = "text")
        val description: String
    )
}