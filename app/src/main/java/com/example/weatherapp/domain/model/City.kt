package com.example.weatherapp.domain.model

data class City(
    val id: String,
    val name: String,
    val country: String,
    val adminArea: String?,
    val latitude: Double,
    val longitude: Double,
    val isCurrent: Boolean = false,
    val addedAt: Long = System.currentTimeMillis(),
    val orderIndex: Int = 0
) {
    val displayName: String
        get() = if (adminArea != null) {
            "$name, $adminArea"
        } else {
            "$name, $country"
        }
}