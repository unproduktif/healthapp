# HealthApp

A simple native Android application for tracking personal health records. Users register and log in with an email/password account, then record and browse entries describing a condition (disease/complaint), a description, and a risk level. Each user only sees their own health entries. The project was built as an assignment ("Tugas 4 - Pemrograman Bergerak") and is written entirely in Kotlin using local SQLite storage — there is no backend or network layer.

## Features

- **Register** — create an account with name, email, and password (`RegisterActivity`), stored in a local SQLite `users` table.
- **Login** — authenticate with email and password (`LoginActivity`); the logged-in user id is kept in `SharedPreferences`.
- **Add health record** — `InputHealthActivity` lets a user enter a condition name, description, and pick a risk level (Low / Medium / High) from a spinner.
- **View health records** — `HealthListActivity` shows the current user's records in a `RecyclerView` (via `HealthAdapter`), scoped to that user's id only.
- **Logout** — clears the stored session and returns to the login screen.

## Tech Stack

- Kotlin
- Android SDK (`minSdk` 24, `targetSdk`/`compileSdk` 36)
- AndroidX (AppCompat, Activity, ConstraintLayout, Material Components)
- `SQLiteOpenHelper` for local persistence (`health.db`, with `users` and `health_data` tables)
- Android `SharedPreferences` for session state
- Gradle (Kotlin DSL) build via the Gradle wrapper

## Getting Started

### Prerequisites

- Android Studio (recent version, e.g. Narwhal/Ladybug or newer)
- Android SDK with API level 36 installed (project `compileSdk`/`targetSdk` = 36, `minSdk` = 24)
- An Android emulator or a physical device running Android 7.0 (API 24) or later

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/unproduktif/healthapp.git
   ```
2. Open the project folder in Android Studio and let Gradle sync (or run `./gradlew build` from the command line).

## Usage

1. Run the app on an emulator or device (Android Studio's Run button, or `./gradlew installDebug`).
2. On first launch you land on the Login screen — tap the register link to create an account.
3. After registering, log in with the same email/password.
4. Use the floating action button on the list screen to add a new health entry (condition, description, risk level).
5. Added entries appear in the list, scoped to the logged-in user. Use the logout icon to end the session.

## Project Structure

```
app/src/main/java/com/example/healthapp/
├── MainActivity.kt          # Entry point, redirects to LoginActivity
├── adapter/
│   └── HealthAdapter.kt     # RecyclerView adapter for health entries
├── data/
│   ├── DatabaseHelper.kt    # SQLiteOpenHelper: users & health_data tables
│   └── HealthEntity.kt      # Data model for a health record
└── ui/
    ├── LoginActivity.kt
    ├── RegisterActivity.kt
    ├── HealthListActivity.kt
    └── InputHealthActivity.kt
```
