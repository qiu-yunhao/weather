package com.example.weatherapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cities")
data class CityEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val country: String,
    val adminArea: String? = null,
    val latitude: Double,
    val longitude: Double,
    val isCurrent: Boolean = false,
    val addedAt: Long = System.currentTimeMillis(),
    val orderIndex: Int = 0
)