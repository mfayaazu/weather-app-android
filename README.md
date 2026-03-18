# ⛅ WeatherApp — Android Weather Client

![Platform](https://img.shields.io/badge/Platform-Android-green?logo=android)
![Language](https://img.shields.io/badge/Language-Kotlin-blueviolet?logo=kotlin)
![Architecture](https://img.shields.io/badge/Architecture-MVVM%20%2B%20Clean-blue)
![UI](https://img.shields.io/badge/UI-Jetpack%20Compose-orange)
![Build](https://github.com/mfayaazu/weather-app-android/actions/workflows/build.yml/badge.svg)

A production-quality Android weather app powered by the [OpenWeatherMap API](https://openweathermap.org/api). Built with Kotlin, Jetpack Compose, Retrofit, and Hilt following Clean Architecture principles.

---

## ✨ Features

- 🔍 Search weather by city name
- 🌡️ Displays temperature, "feels like", humidity, and wind speed
- 🎨 Animated state transitions (Loading → Success / Error)
- 🌙 Automatic dark/light theme + Material You dynamic colour (Android 12+)
- 🔒 API key safely stored in `local.properties` (never committed)

---

## 🏗️ Architecture

This project follows **Clean Architecture** with three isolated layers:

```
app/
├── data/                       # Data layer — Retrofit, DTOs, repository implementation
│   ├── remote/
│   │   ├── api/
│   │   │   └── WeatherApiService.kt   ← Retrofit interface
│   │   └── dto/
│   │       └── WeatherDto.kt          ← API response data classes
│   └── repository/
│       └── WeatherRepositoryImpl.kt
│
├── domain/                     # Domain layer — pure Kotlin, no Android deps
│   ├── model/
│   │   └── Weather.kt              ← Clean domain model
│   ├── repository/
│   │   └── WeatherRepository.kt    ← Interface only
│   └── usecase/
│       └── GetWeatherUseCase.kt
│
├── presentation/               # Presentation layer — ViewModel + Compose UI
│   ├── WeatherViewModel.kt
│   ├── WeatherUiState.kt           ← Sealed class (Idle/Loading/Success/Error)
│   └── WeatherScreen.kt
│
└── di/                         # Hilt dependency injection
    └── AppModule.kt
```

**Data flow:**
```
WeatherScreen → WeatherViewModel → GetWeatherUseCase → WeatherRepository
                                                              ↕
                                                  WeatherRepositoryImpl
                                                       → Retrofit API
                                                       → OpenWeatherMap
```

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Kotlin | 2.0.0 | Primary language |
| Jetpack Compose | BOM 2024.06 | Declarative UI |
| Retrofit | 2.11.0 | HTTP client |
| OkHttp | 4.12.0 | HTTP layer + logging |
| Kotlinx Serialization | 1.7.1 | JSON parsing |
| Hilt | 2.51.1 | Dependency injection |
| Coroutines | 1.8.1 | Async operations |
| Material 3 | via Compose BOM | Design system |

---

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer  
- Android SDK 26+  
- JDK 17  
- A free [OpenWeatherMap API key](https://openweathermap.org/api)

### Configure API Key

1. Create a `local.properties` file in the **project root** (next to `settings.gradle.kts`):
   ```properties
   OPENWEATHER_API_KEY=your_actual_api_key_here
   ```
2. ⚠️ **Never commit** `local.properties` to Git — it's already in `.gitignore`.

### Build & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/YOUR_USERNAME/weather-app-android.git
   cd weather-app-android
   ```

2. **Add your API key** (see above).

3. **Open in Android Studio:**
   - Select `File > Open` and choose the project folder  
   - Wait for Gradle sync to complete

4. **Run the app:**
   - Click **Run ▶** or press `Shift + F10`
   - Select an emulator or device (API 26+)

---

## 📸 Screenshots

| Idle | Loading | Weather Result |
|---|---|---|
| *(run the app to generate)* | *(run the app to generate)* | *(run the app to generate)* |

---

## 📐 Key Design Decisions

| Decision | Rationale |
|---|---|
| **Sealed `WeatherUiState`** | Impossible to be in two states simultaneously; exhaustive `when` at compile time |
| **`Result<T>` in Repository** | Propagates errors without exceptions crossing layer boundaries |
| **Kotlinx Serialization** | Native Kotlin, compile-time safe, faster than Gson |
| **`ignoreUnknownKeys = true`** | Resilient to API additions without breaking the app |
| **API key in `BuildConfig`** | Key injected at build time from `local.properties`, never in source code |

---

## 📄 License

```
MIT License — Free to use and modify.
```
