# CrickHerosTask 🏏

A modern, high-performance Android application built with **Jetpack Compose**, following **Clean Architecture** principles and **MVI** state management. This project serves as a technical showcase for implementing real-time cricket scoring, social interactions (comments), and immersive media experiences.

---

## 🏗 Project Architecture

The project is structured into four distinct layers to ensure separation of concerns, scalability, and testability:

### 1. **Domain Layer** (`domain`)
The core business logic, independent of any other layer.
- **Models**: Plain Kotlin data classes (`Comment`, `CommentResponse`).
- **Repositories**: Interface definitions for data operations.
- **Use Cases**: Encapsulate specific business rules (e.g., `GetCommentsUseCase`).

### 2. **Data Layer** (`data`)
Responsible for data retrieval and persistence.
- **Remote**: Retrofit API interfaces and Data Transfer Objects (DTOs).
- **Mappers**: Convert DTOs to Domain models to prevent leaking implementation details.
- **Repositories**: Implementation of domain repository interfaces.

### 3. **Presentation Layer** (`presentation`)
Contains all UI-related components using **Jetpack Compose**.
- **MVI Pattern**: Uses `State`, `Intent`, and `ViewModel` for predictable state transitions.
- **Navigation**: Type-safe navigation implementation using Compose Navigation.
- **Components**: Reusable UI widgets and screen-specific views.

### 4. **Core Layer** (`core`)
Shared utilities and infrastructure components.
- **Network**: Retrofit instance and generic API call handlers.
- **Common**: Shared constants and base classes.

---

## 🛠 Tech Stack

- **UI**: Jetpack Compose (100%)
- **Architecture**: Clean Architecture + MVI
- **Networking**: Retrofit 2 + OkHttp 4
- **Image Loading**: Coil
- **Media**: Media3 (ExoPlayer) for Splash Screen video
- **Concurrency**: Kotlin Coroutines & Flow
- **Testing**: Mockito-Kotlin, JUnit 4, Coroutines Test

---

## ✨ Features

- **Immersive Splash Screen**: Features a high-quality video transition using ExoPlayer.
- **Modern Cricket Scoring**: High-fidelity keypad interface for tracking runs, wickets, and extras with a live "Recent Balls" feed.
- **Interactive Comments**: 
  - Paginated comment feed.
  - Shimmer loading effects.
  - Social reactions (Like, Love, Wow, etc.).
  - User tagging support.

---

## 🔧 Installation

1. Clone the repository.
2. Open in Android Studio Panda 2 | 2025.3.2
3. Sync Gradle and build the `:app` module.
4. Run on an emulator or physical device.
