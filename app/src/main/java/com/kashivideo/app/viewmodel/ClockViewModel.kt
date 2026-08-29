package com.kashivideo.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kashivideo.app.model.TimeZoneData
import com.kashivideo.app.repository.TimeZoneRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClockViewModel @Inject constructor(
    private val timeZoneRepository: TimeZoneRepository
) : ViewModel() {

    private val _timeZones = MutableStateFlow<List<TimeZoneData>>(emptyList())
    val timeZones: StateFlow<List<TimeZoneData>> = _timeZones.asStateFlow()

    private val _selectedTimeZones = MutableStateFlow<List<String>>(
        listOf(
            "America/New_York",
            "Europe/London",
            "Asia/Tokyo",
            "Australia/Sydney"
        )
    )
    val selectedTimeZones: StateFlow<List<String>> = _selectedTimeZones.asStateFlow()

    private val _availableTimeZones = MutableStateFlow<List<String>>(emptyList())
    val availableTimeZones: StateFlow<List<String>> = _availableTimeZones.asStateFlow()

    init {
        startTimeUpdates()
        loadAvailableTimeZones()
    }

    private fun startTimeUpdates() {
        viewModelScope.launch {
            timeZoneRepository.observeTimeUpdates().collect { times ->
                _timeZones.value = times.filter { it.id in _selectedTimeZones.value }
            }
        }
    }

    private fun loadAvailableTimeZones() {
        viewModelScope.launch {
            _availableTimeZones.value = timeZoneRepository.getAvailableTimeZones()
        }
    }

    fun updateSelectedTimeZones(timeZoneIds: List<String>) {
        _selectedTimeZones.value = timeZoneIds
    }

    fun addTimeZone(zoneId: String) {
        val current = _selectedTimeZones.value.toMutableList()
        if (!current.contains(zoneId)) {
            current.add(zoneId)
            _selectedTimeZones.value = current
        }
    }

    fun removeTimeZone(zoneId: String) {
        val current = _selectedTimeZones.value.toMutableList()
        current.remove(zoneId)
        _selectedTimeZones.value = current
    }
}
