package com.fayaaz.weatherapp.domain.repository

import com.fayaaz.weatherapp.domain.model.Weather

/**
 * Repository interface defining the contract for weather data retrieval.
 *
 * The domain layer depends only on this interface, making it completely
 * independent of the data source (REST API, cache, mock, etc.).
 */
interface WeatherRepository {

    /**
     * Fetches the current weather for the given city name.
     *
     * @param cityName The city to query (e.g. "London", "New York").
     * @return A [Result] wrapping [Weather] on success, or an exception on failure.
     */
    suspend fun getWeatherByCity(cityName: String): Result<Weather>
}
