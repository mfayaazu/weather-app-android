package com.fayaaz.weatherapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for the Weather App.
 *
 * Annotated with [HiltAndroidApp] to trigger Hilt's code generation
 * and initialise the application-scoped dependency injection graph.
 */
@HiltAndroidApp
class WeatherApplication : Application()
