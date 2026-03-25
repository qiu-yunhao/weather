package com.example.weatherapp.di

import com.example.weatherapp.data.repository.impl.CityRepositoryImpl
import com.example.weatherapp.data.repository.impl.WeatherRepositoryImpl
import com.example.weatherapp.domain.repository.CityRepository
import com.example.weatherapp.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    
    @Binds
    @Singleton
    fun bindWeatherRepository(impl: WeatherRepositoryImpl): WeatherRepository
    
    @Binds
    @Singleton
    fun bindCityRepository(impl: CityRepositoryImpl): CityRepository
}