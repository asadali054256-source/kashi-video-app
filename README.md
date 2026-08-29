# Kashi Video Android App - Digital Clock with Multiple Timezones

A modern Android application that displays the current time in different time zones around the world.

## Features

✨ **Multi-Timezone Display**
- View current time in 10+ major world timezones
- Real-time updates every second
- Clean, modern Material 3 UI

🌍 **Supported Timezones**
- America/New_York
- Europe/London
- Europe/Paris
- Asia/Tokyo
- Asia/Shanghai
- Asia/Dubai
- Australia/Sydney
- UTC
- Asia/Kolkata
- America/Los_Angeles

⚙️ **Technologies Used**
- Kotlin
- Jetpack Compose
- Coroutines & Flow
- Hilt Dependency Injection
- Material 3 Design
- MVVM Architecture

## Project Structure

```
app/src/main/java/com/kashivideo/app/
├── MainActivity.kt                 # Entry point
├── KashiVideoApplication.kt        # Hilt application
├── model/
│   └── TimeZoneData.kt            # Timezone data model
├── repository/
│   └── TimeZoneRepository.kt       # Data repository
├── viewmodel/
│   └── ClockViewModel.kt           # UI state management
├── ui/
│   ├── screen/
│   │   └── ClockScreen.kt          # Clock UI composables
│   └── theme/
│       └── Theme.kt                # Material 3 theming
└── di/
    └── RepositoryModule.kt         # Dependency injection setup
```

## Getting Started

### Prerequisites
- Android Studio 2023.1+
- Android API 24+
- Kotlin 1.9+

### Build & Run

```bash
# Clone the repository
git clone https://github.com/asadali054256-source/kashi-video-app.git

# Open in Android Studio
cd kashi-video-app

# Build and run on emulator/device
./gradlew assembleDebug
```

## API Reference

### TimeZoneRepository

```kotlin
// Get all default timezones
fun getAllTimeZones(): List<TimeZoneData>

// Observe real-time updates
fun observeTimeUpdates(): Flow<List<TimeZoneData>>

// Get available timezone IDs
fun getAvailableTimeZones(): List<String>

// Get time for specific zone
fun getTimeForZone(zoneId: String): TimeZoneData
```

### ClockViewModel

```kotlin
// Selected timezones state
val selectedTimeZones: StateFlow<List<String>>

// Current times state
val timeZones: StateFlow<List<TimeZoneData>>

// Available timezones
val availableTimeZones: StateFlow<List<String>>

// Functions
fun updateSelectedTimeZones(timeZoneIds: List<String>)
fun addTimeZone(zoneId: String)
fun removeTimeZone(zoneId: String)
```

## Architecture

### MVVM Pattern
- **Model**: `TimeZoneData` - Represents timezone information
- **ViewModel**: `ClockViewModel` - Manages UI state and business logic
- **View**: Jetpack Compose `ClockScreen` - Renders the UI

### Data Flow
```
Repository (Flow) → ViewModel (StateFlow) → Compose UI
```

## Future Enhancements

- [ ] Add timezone selection/customization
- [ ] Save user preferences
- [ ] Analog clock display option
- [ ] Add weather information per timezone
- [ ] Alarm functionality for multiple timezones
- [ ] Widget support
- [ ] Dark/Light theme toggle

## Contributing

Feel free to fork this repository and submit pull requests for any improvements.

## License

MIT License - See LICENSE file for details

## Author

Asad Ali

---

**Note**: This is a sample implementation. For production use, consider adding:
- Error handling and logging
- Unit and integration tests
- Analytics tracking
- Performance optimizations
