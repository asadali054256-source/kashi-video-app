-keep class com.kashivideo.app.** { *; }
-keep class com.kashivideo.app.model.** { *; }
-keep class com.kashivideo.app.repository.** { *; }
-keep class com.kashivideo.app.viewmodel.** { *; }

# Coroutines
-keepclassmembernames class kotlinx.** {
    volatile <fields>;
}

# Hilt
-keep class dagger.hilt.** { *; }
-keep @dagger.hilt.android.HiltAndroidApp class * { *; }
-keep @dagger.hilt.android.lifecycle.HiltViewModel class * { *; }

# Jetpack Compose
-keep class androidx.compose.** { *; }
