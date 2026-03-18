package com.fayaaz.weatherapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fayaaz.weatherapp.domain.usecase.GetWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Weather screen.
 *
 * Owns the search query state and the [WeatherUiState], and orchestrates
 * calls to [GetWeatherUseCase] in response to user actions.
 *
 * @property getWeather Use case that fetches weather from the API.
 */
@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeather: GetWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)

    /** The observable UI state consumed by the Compose screen. */
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    /** The current text in the search field. */
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    /** Called every time the user types in the search field. */
    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    /**
     * Triggers a weather lookup for the current [searchQuery].
     * Transitions: Idle/Error → Loading → Success | Error
     */
    fun onSearch() {
        val city = _searchQuery.value
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading
            getWeather(city)
                .onSuccess { weather ->
                    _uiState.value = WeatherUiState.Success(weather)
                }
                .onFailure { exception ->
                    _uiState.value = WeatherUiState.Error(
                        message = exception.message ?: "An unexpected error occurred."
                    )
                }
        }
    }
}
