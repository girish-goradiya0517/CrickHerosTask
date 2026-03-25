# CrickHerosTask 🏏

A modern, high-performance Android application built with **Jetpack Compose** and **XML/View-based UI**, following **Clean Architecture** principles and **MVI** state management. This project serves as a technical showcase for implementing real-time cricket scoring, social interactions (comments), and immersive media experiences.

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
Contains all UI-related components using both **Jetpack Compose** and **XML layouts**.
- **MVI Pattern**: Uses `State`, `Intent`, and `ViewModel` for predictable state transitions.
- **Navigation**: Type-safe navigation implementation using Compose Navigation.
- **Components**: Reusable UI widgets and screen-specific views in both Compose and XML.

### 4. **Core Layer** (`core`)
Shared utilities and infrastructure components.
- **Network**: Retrofit instance and generic API call handlers.
- **Common**: Shared constants and base classes.

---

## 🎨 Dual UI Implementation — Scoring Screen

The **Scoring Screen** has been intentionally implemented twice using two different Android UI approaches, demonstrating proficiency in both modern and traditional Android development.

### ✅ Implementation 1 — Jetpack Compose (Modern)

> Located in `presentation/scoring/ScoringScreen.kt`

Built entirely with declarative Compose UI. No XML files are involved in this implementation.

| Component | File |
|---|---|
| Main Screen | `ScoringScreen.kt` |
| Score Header | `ScoreHeader.kt` |
| Batsmen Stats | `BatsmenStats.kt` |
| Bowler & Recent Balls | `BowlerAndRecentBalls.kt` |
| Scoring Keypad | `ScoringKeypad.kt` |
| Quick Options Sheet | `QuickOptionsContent.kt` |

**Key Compose-specific details:**
- `ModalBottomSheet` with transparent container and custom drag handle for the Quick Options panel
- `IntrinsicSize` and `weight` modifiers for the keypad grid layout
- `horizontalScroll` + `Row` for the recent balls feed
- State hoisted to `ScoringScreen` via `remember { mutableStateOf(...) }`
- All colors sourced from the shared `ui/theme` package

---

### ✅ Implementation 2 — XML Layouts + Kotlin (Traditional)

> Located in `presentation/scoring/xml/`

Built using the standard Android View system with `ConstraintLayout`, `RecyclerView`, `BottomSheetDialogFragment`, and `ViewBinding`. All logic is written in Kotlin.

| Component | File |
|---|---|
| Activity Layout | `activity_scoring.xml` |
| Score Header | `component_score_header.xml` |
| Batsmen Stats | `component_batsmen_stats.xml` |
| Bowler & Recent Balls | `component_bowler_recent_balls.xml` |
| Scoring Keypad | `component_scoring_keypad.xml` |
| Quick Options Sheet | `fragment_quick_options_bottom_sheet.xml` |
| Bottom Sheet Fragment | `QuickOptionsBottomSheet.kt` |
| Quick Options Adapter | `QuickOptionsAdapter.kt` |

**Key XML/Kotlin-specific details:**
- `ConstraintLayout` with a **3-node vertical chain** (`toolbar → NestedScrollView → keypad`) to eliminate spacing gaps between components
- `NestedScrollView` with `layout_height="0dp"` (match constraint) to fill the exact space between toolbar and keypad
- `BottomSheetDialogFragment` with transparent window and `design_bottom_sheet` background cleared so the drag handle renders on the dark background — matching the design spec
- `RecyclerView` with `GridLayoutManager(spanCount = 4)` for the Quick Options grid
- `ViewBinding` used throughout for null-safe view access
- Drawables: `bg_bottom_sheet.xml` (white, rounded top corners), `bg_drag_handle.xml` (gray pill)

---

### Why Both?

> **Jetpack Compose** is Google's officially recommended UI toolkit for all new Android development as of 2021. It fully replaces XML layouts and offers a declarative, less verbose, and more testable approach to UI.
>
> **XML + Kotlin** represents the traditional View system used in the majority of production Android apps today. Understanding both is essential for working with legacy codebases, mixed projects, and migration scenarios.
>
> This project implements both to demonstrate complete Android UI proficiency.

---

## 🛠 Tech Stack

| Category | Technology |
|---|---|
| UI (Modern) | Jetpack Compose 1.x |
| UI (Traditional) | XML Layouts + ViewBinding |
| Architecture | Clean Architecture + MVI |
| Networking | Retrofit 2 + OkHttp 4 |
| Image Loading | Coil |
| Media | Media3 (ExoPlayer) |
| Concurrency | Kotlin Coroutines & Flow |
| Testing | Mockito-Kotlin, JUnit 4, Coroutines Test |

---

## ✨ Features

- **Immersive Splash Screen**: High-quality video transition using ExoPlayer.
- **Modern Cricket Scoring** *(Jetpack Compose)*: Declarative keypad interface with live Recent Balls feed, ModalBottomSheet quick options, and reactive state management.
- **Classic Cricket Scoring** *(XML + Kotlin)*: View-based keypad with ConstraintLayout, BottomSheetDialogFragment, and RecyclerView grid — fully matching the Compose version visually.
- **Interactive Comments**:
  - Paginated comment feed.
  - Shimmer loading effects.
  - Social reactions (Like, Love, Wow, etc.).
  - User tagging support.

---

## 🔧 Installation

1. Clone the repository.
2. Open in **Android Studio Meerkat | 2025.1.1** or later.
3. Sync Gradle and build the `:app` module.
4. Run on an emulator or physical device (API 26+).

---

## 📁 Project Structure

```
app/
└── src/main/
    ├── java/.../
    │   ├── domain/
    │   │   ├── model/
    │   │   ├── repository/
    │   │   └── usecase/
    │   ├── data/
    │   │   ├── remote/
    │   │   ├── dto/
    │   │   ├── mapper/
    │   │   └── repository/
    │   ├── presentation/
    │   │   ├── scoring/
    │   │   │   ├── ScoringScreen.kt          ← Compose
    │   │   │   ├── components/               ← Compose components
    │   │   │   └── xml/
    │   │   │       ├── ScoringActivity.kt    ← XML + Kotlin
    │   │   │       ├── QuickOptionsBottomSheet.kt
    │   │   │       └── QuickOptionsAdapter.kt
    │   │   └── comments/
    │   └── core/
    │       ├── network/
    │       └── common/
    └── res/
        ├── layout/
        │   ├── activity_scoring.xml
        │   ├── component_score_header.xml
        │   ├── component_batsmen_stats.xml
        │   ├── component_bowler_recent_balls.xml
        │   ├── component_scoring_keypad.xml
        │   └── fragment_quick_options_bottom_sheet.xml
        └── drawable/
            ├── bg_bottom_sheet.xml
            └── bg_drag_handle.xml
```