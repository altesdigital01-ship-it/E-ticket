package com.e_ticket.presentation.parcel.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.e_ticket.domain.model.Parcel
import com.e_ticket.domain.repository.ParcelRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ParcelViewModel @Inject constructor(
    private val parcelRepository: ParcelRepository
) : ViewModel() {

    private val _trackedParcel = MutableStateFlow<Parcel?>(null)
    val trackedParcel: StateFlow<Parcel?> = _trackedParcel.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun trackParcel(trackingNumber: String) {
        viewModelScope.launch {
            _isLoading.value = true
            parcelRepository.trackParcel(trackingNumber).collectLatest {
                _trackedParcel.value = it
                _isLoading.value = false
            }
        }
    }
}
