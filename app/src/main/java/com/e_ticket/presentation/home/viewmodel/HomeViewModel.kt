package com.e_ticket.presentation.home.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.e_ticket.domain.model.User
import com.e_ticket.domain.repository.AuthRepository
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    val currentUser = authRepository.currentUser.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )
    private val _departureCity = MutableStateFlow("Ouagadougou")
    val departureCity: StateFlow<String> = _departureCity.asStateFlow()

    private val _arrivalCity = MutableStateFlow("Bobo-Dioulasso")
    val arrivalCity: StateFlow<String> = _arrivalCity.asStateFlow()

    private val _departureDate = MutableStateFlow("25 Mai 2024")
    val departureDate: StateFlow<String> = _departureDate.asStateFlow()

    private val _passengerCount = MutableStateFlow(1)
    val passengerCount: StateFlow<Int> = _passengerCount.asStateFlow()

    fun setDepartureCity(city: String) { _departureCity.value = city }
    fun setArrivalCity(city: String) { _arrivalCity.value = city }
    fun setDepartureDate(date: String) { _departureDate.value = date }
    fun setPassengerCount(count: Int) { _passengerCount.value = count }
}
