package com.kashivideo.app.repository

import com.kashivideo.app.model.TimeZoneData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import java.time.ZoneId
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TimeZoneRepository @Inject constructor() {

    private val defaultTimeZones = listOf(
        "America/New_York",
        "Europe/London",
        "Europe/Paris",
        "Asia/Tokyo",
        "Asia/Shanghai",
        "Asia/Dubai",
        "Australia/Sydney",
        "UTC",
        "Asia/Kolkata",
        "America/Los_Angeles"
    )

    fun getAllTimeZones(): List<TimeZoneData> {
        return defaultTimeZones.map { zoneId ->
            TimeZoneData.from(ZoneId.of(zoneId))
        }
    }

    fun observeTimeUpdates(): Flow<List<TimeZoneData>> = flow {
        while (true) {
            val currentTimes = getAllTimeZones()
            emit(currentTimes)
            delay(1000) // Update every second
        }
    }.flowOn(Dispatchers.Default)

    fun getAvailableTimeZones(): List<String> {
        return ZoneId.getAvailableZoneIds().sorted().toList()
    }

    fun getTimeForZone(zoneId: String): TimeZoneData {
        return TimeZoneData.from(ZoneId.of(zoneId))
    }
}
