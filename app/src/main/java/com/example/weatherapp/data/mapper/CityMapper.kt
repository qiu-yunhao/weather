package com.example.weatherapp.data.mapper

import android.location.Location
import com.example.weatherapp.data.local.entity.CityEntity
import com.example.weatherapp.domain.model.City

object CityMapper {
    
    fun toEntity(city: City): CityEntity {
        return CityEntity(
            id = city.id,
            name = city.name,
            country = city.country,
            adminArea = city.adminArea,
            latitude = city.latitude,
            longitude = city.longitude,
            isCurrent = city.isCurrent,
            addedAt = city.addedAt,
            orderIndex = city.orderIndex
        )
    }
    
    fun toDomain(entity: CityEntity): City {
        return City(
            id = entity.id,
            name = entity.name,
            country = entity.country,
            adminArea = entity.adminArea,
            latitude = entity.latitude,
            longitude = entity.longitude,
            isCurrent = entity.isCurrent,
            addedAt = entity.addedAt,
            orderIndex = entity.orderIndex
        )
    }

    
    fun toDomainList(entities: List<CityEntity>): List<City> {
        return entities.map { toDomain(it) }
    }
    
    fun toEntityList(cities: List<City>): List<CityEntity> {
        return cities.map { toEntity(it) }
    }
}