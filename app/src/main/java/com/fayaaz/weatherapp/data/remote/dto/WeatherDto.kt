package com.fayaaz.weatherapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Data Transfer Object (DTO) representing the raw JSON response from the
 * OpenWeatherMap Current Weather API (v2.5).
 *
 * Only fields used by the app are mapped here; extra fields in the JSON
 * response are safely ignored by kotlinx.serialization by default.
 *
 * API docs: https://openweathermap.org/current
 */
@Serializable
data class WeatherDto(
    @SerialName("name") val cityName: String,
    @SerialName("sys") val sys: SysDto,
    @SerialName("main") val main: MainDto,
    @SerialName("weather") val weather: List<WeatherDescriptionDto>,
    @SerialName("wind") val wind: WindDto
)

@Serializable
data class SysDto(
    @SerialName("country") val country: String
)

@Serializable
data class MainDto(
    @SerialName("temp") val temp: Double,
    @SerialName("feels_like") val feelsLike: Double,
    @SerialName("humidity") val humidity: Int
)

@Serializable
data class WeatherDescriptionDto(
    @SerialName("description") val description: String,
    @SerialName("icon") val icon: String
)

@Serializable
data class WindDto(
    @SerialName("speed") val speed: Double
)
