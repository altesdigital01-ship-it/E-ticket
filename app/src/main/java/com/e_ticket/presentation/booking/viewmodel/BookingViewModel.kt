package com.e_ticket.presentation.booking.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class BookingViewModel @Inject constructor() : ViewModel() {
    private val _selectedSeats = MutableStateFlow<Set<String>>(emptySet())
    val selectedSeats: StateFlow<Set<String>> = _selectedSeats.asStateFlow()

    fun toggleSeatSelection(seatId: String) {
        val current = _selectedSeats.value
        if (current.contains(seatId)) {
            _selectedSeats.value = current - seatId
        } else {
            _selectedSeats.value = current + seatId
        }
    }

    private val _passengerName = MutableStateFlow("")
    val passengerName: StateFlow<String> = _passengerName.asStateFlow()

    private val _passengerPhone = MutableStateFlow("")
    val passengerPhone: StateFlow<String> = _passengerPhone.asStateFlow()

    fun updatePassengerInfo(name: String, phone: String) {
        _passengerName.value = name
        _passengerPhone.value = phone
    }
}
