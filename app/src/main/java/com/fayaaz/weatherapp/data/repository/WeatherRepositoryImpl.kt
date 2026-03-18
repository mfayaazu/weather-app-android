package com.fayaaz.weatherapp.data.repository

import com.fayaaz.weatherapp.BuildConfig
import com.fayaaz.weatherapp.data.remote.api.WeatherApiService
import com.fayaaz.weatherapp.data.remote.dto.WeatherDto
import com.fayaaz.weatherapp.domain.model.Weather
import com.fayaaz.weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

/**
 * Concrete implementation of [WeatherRepository] backed by the OpenWeatherMap REST API.
 *
 * Handles:
 * - Delegating network requests to [WeatherApiService]
 * - Mapping the API DTO ([WeatherDto]) to the domain model ([Weather])
 * - Wrapping network errors in [Result.failure] so the ViewModel can handle them gracefully
 *
 * @property apiService The Retrofit-generated API client injected by Hilt.
 */
class WeatherRepositoryImpl @Inject constructor(
    private val apiService: WeatherApiService
) : WeatherRepository {

    /**
     * Fetches current weather for [cityName], returning a [Result].
     *
     * On success, maps the HTTP response to a clean domain model.
     * On failure (e.g., no internet, city not found), wraps the exception in [Result.failure].
     */
    override suspend fun getWeatherByCity(cityName: String): Result<Weather> {
        return try {
            val dto = apiService.getCurrentWeather(
                cityName = cityName,
                apiKey = BuildConfig.OPENWEATHER_API_KEY
            )
            Result.success(dto.toDomain())
        } catch (e: kotlinx.coroutines.CancellationException) {
            // Always rethrow CancellationException — swallowing it breaks coroutine cancellation.
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ── Mapping helper ─────────────────────────────────────────────────────────

    private fun WeatherDto.toDomain(): Weather = Weather(
        cityName = cityName,
        country = sys.country,
        temperatureCelsius = main.temp,
        feelsLikeCelsius = main.feelsLike,
        humidity = main.humidity,
        description = weather.firstOrNull()?.description?.replaceFirstChar { it.uppercase() } ?: "",
        iconCode = weather.firstOrNull()?.icon ?: "01d",
        windSpeedMs = wind.speed
    )
}
