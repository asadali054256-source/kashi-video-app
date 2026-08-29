package com.kashivideo.app.model

import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

data class TimeZoneData(
    val id: String,
    val displayName: String,
    val currentTime: String,
    val offset: String
) {
    companion object {
        fun from(zoneId: ZoneId): TimeZoneData {
            val zonedDateTime = ZonedDateTime.now(zoneId)
            val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")
            val offsetFormatter = DateTimeFormatter.ofPattern("Z")
            
            return TimeZoneData(
                id = zoneId.id,
                displayName = zoneId.id.replace("_", " "),
                currentTime = zonedDateTime.format(timeFormatter),
                offset = zonedDateTime.format(offsetFormatter)
            )
        }
    }
}
