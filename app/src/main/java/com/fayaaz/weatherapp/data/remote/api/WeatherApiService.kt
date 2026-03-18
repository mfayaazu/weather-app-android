package com.fayaaz.weatherapp.data.remote.api

import com.fayaaz.weatherapp.data.remote.dto.WeatherDto
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit interface for the OpenWeatherMap Current Weather API.
 *
 * Documentation: https://openweathermap.org/current
 *
 * Base URL: https://api.openweathermap.org/data/2.5/
 */
interface WeatherApiService {

    /**
     * Fetches current weather data for a given city name.
     *
     * @param cityName The city to query (e.g. "London", "Stockholm").
     * @param apiKey Your OpenWeatherMap API key (injected via Hilt, stored in BuildConfig).
     * @param units Temperature units — "metric" returns Celsius.
     * @return A [WeatherDto] with current conditions.
     */
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") cityName: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): WeatherDto
}
