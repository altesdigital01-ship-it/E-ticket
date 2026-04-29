package com.e_ticket.presentation.search.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.e_ticket.domain.model.Trip
import com.e_ticket.domain.repository.TripRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val tripRepository: TripRepository
) : ViewModel() {

    private val _trips = MutableStateFlow<List<Trip>>(emptyList())
    val trips: StateFlow<List<Trip>> = _trips.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // Debounce input: attendez 300ms avant de lancer la recherche
    private val _searchQuery = MutableStateFlow<Triple<String, String, String>?>(null)

    init {
        observeSearchQueries()
    }

    @OptIn(FlowPreview::class)
    private fun observeSearchQueries() {
        viewModelScope.launch {
            _searchQuery
                .debounce(300L)
                .collectLatest { query ->
                    query?.let { (departure, arrival, date) ->
                        executeSearch(departure, arrival, date)
                    }
                }
        }
    }

    fun searchTrips(departure: String, arrival: String, date: String) {
        _searchQuery.value = Triple(departure, arrival, date)
    }

    private suspend fun executeSearch(departure: String, arrival: String, date: String) {
        _isLoading.value = true
        _error.value = null
        try {
            tripRepository.searchTrips(departure, arrival, date).collectLatest { result ->
                _trips.value = result
                _isLoading.value = false
            }
        } catch (e: Exception) {
            _error.value = e.message ?: "Erreur lors de la recherche des voyages"
            _isLoading.value = false
        }
    }
}
