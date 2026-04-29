package com.e_ticket.domain.repository

import com.e_ticket.domain.model.Trip
import kotlinx.coroutines.flow.Flow

interface TripRepository {
    fun searchTrips(departure: String, arrival: String, date: String): Flow<List<Trip>>
    fun getTripById(tripId: String): Flow<Trip?>
}
