package com.fayaaz.weatherapp.presentation

import com.fayaaz.weatherapp.domain.model.Weather

/**
 * Sealed class representing every possible state of the weather screen.
 *
 * Using a sealed class instead of separate boolean flags makes impossible
 * states unrepresentable (e.g., you cannot be both Loading and showing an Error).
 */
sealed class WeatherUiState {

    /** The user has not searched for anything yet. */
    data object Idle : WeatherUiState()

    /** A network request is in progress. */
    data object Loading : WeatherUiState()

    /**
     * The request completed successfully.
     *
     * @property weather The fetched weather data.
     */
    data class Success(val weather: Weather) : WeatherUiState()

    /**
     * The request failed.
     *
     * @property message A user-friendly description of what went wrong.
     */
    data class Error(val message: String) : WeatherUiState()
}
