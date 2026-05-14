# News Hub - Global News Application

A modern Android application built with Kotlin and Jetpack Compose that provides real-time global news headlines using the GNews API.

## 🚀 Features

- **Top Headlines**: Stay updated with the latest news from around the world.
- **Regional News**: Easily switch between different countries (Pakistan, USA, UK, India, etc.) to see local headlines.
- **Offline Support**: Uses Room Database for local caching, allowing you to read previously loaded news even without an internet connection.
- **Detailed View**: Read full article descriptions and content previews within the app.
- **Modern UI**: Built entirely with Jetpack Compose and Material 3 for a sleek, responsive, and brand-consistent experience.
- **Clean Architecture**: Follows a structured approach with clear separation between Data, UI, and Business Logic.

## 🛠️ Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Networking**: [Retrofit](https://square.github.io/retrofit/) with Gson Converter
- **Local Storage**: [Room Persistence Library](https://developer.android.com/training/data-storage/room)
- **Image Loading**: [Coil](https://coil-kt.github.io/coil/)
- **Navigation**: [Jetpack Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- **Architecture**: MVVM (Model-View-ViewModel) with Repository Pattern
- **API**: [GNews API v4](https://gnews.io/)

## 📂 Project Structure

The project is organized following Clean Architecture principles:

- `data/model/`: Data classes for API responses and Room entities.
- `data/local/`: Room Database configuration and DAOs.
- `data/service/`: Retrofit API service interfaces.
- `data/repository/`: Single source of truth for data coordination.
- `ui/viewmodel/`: UI state management using ViewModels and StateFlow.
- `ui/screens/`: Composables for Splash, Home, and Detail screens.
- `ui/theme/`: Custom Material 3 theme, colors, and typography.

## ⚙️ Setup Instructions

1. **Clone the repository**
2. **API Key**: The project currently uses a default GNews API key. For production, please obtain your own key from [GNews.io](https://gnews.io/) and update it in `NewsApiService.kt`.
3. **Build & Run**: Open the project in Android Studio (Ladybug or newer) and run it on an emulator or physical device.

## 📸 Screenshots

*(Add screenshots here)*

---
Developed as part of the Quiz Project.
