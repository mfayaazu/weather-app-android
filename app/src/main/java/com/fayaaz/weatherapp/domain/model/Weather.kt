package com.fayaaz.weatherapp.domain.model

/**
 * Domain model representing current weather conditions for a location.
 *
 * Intentionally decoupled from the API DTO ([com.fayaaz.weatherapp.data.remote.dto.WeatherDto])
 * to protect the presentation layer from API contract changes.
 *
 * @property cityName The display name of the queried city.
 * @property country ISO 3166-1 alpha-2 country code (e.g. "GB", "US").
 * @property temperatureCelsius Current temperature in degrees Celsius.
 * @property feelsLikeCelsius "Feels like" temperature in degrees Celsius.
 * @property humidity Relative humidity percentage (0–100).
 * @property description Short human-readable description (e.g. "light rain").
 * @property iconCode OpenWeatherMap icon code used to select a weather icon (e.g. "01d").
 * @property windSpeedMs Wind speed in metres per second.
 */
data class Weather(
    val cityName: String,
    val country: String,
    val temperatureCelsius: Double,
    val feelsLikeCelsius: Double,
    val humidity: Int,
    val description: String,
    val iconCode: String,
    val windSpeedMs: Double
) {
    /** Convenience property: temperature rounded to the nearest whole number. */
    val temperatureRounded: Int get() = temperatureCelsius.toInt()

    /** Returns the full URL for the OpenWeatherMap weather icon. */
    val iconUrl: String get() = "https://openweathermap.org/img/wn/$iconCode@2x.png"
}
