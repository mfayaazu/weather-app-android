package com.fayaaz.weatherapp.domain.usecase

import com.fayaaz.weatherapp.domain.model.Weather
import com.fayaaz.weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

/**
 * Use case that retrieves current weather for a given city.
 *
 * Validates the input and delegates to [WeatherRepository], keeping
 * the ViewModel free of business rules.
 *
 * @property repository The data abstraction injected by Hilt.
 */
class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    /**
     * Invokes the use case.
     *
     * @param cityName The city to fetch weather for. Must be non-blank.
     * @return A [Result] containing [Weather] or an exception.
     */
    suspend operator fun invoke(cityName: String): Result<Weather> {
        if (cityName.isBlank()) {
            return Result.failure(IllegalArgumentException("City name cannot be empty."))
        }
        return repository.getWeatherByCity(cityName.trim())
    }
}
