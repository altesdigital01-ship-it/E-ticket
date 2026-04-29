package com.e_ticket.data.repository

import com.e_ticket.domain.model.Trip
import com.e_ticket.domain.repository.TripRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class TripRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : TripRepository {

    override fun searchTrips(departure: String, arrival: String, date: String): Flow<List<Trip>> = callbackFlow {
        val query = firestore.collection("trips")
            .whereEqualTo("departureCity", departure)
            .whereEqualTo("arrivalCity", arrival)
            // .whereEqualTo("departureDate", date) // On simplifie pour l'exemple

        val subscription = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            if (snapshot != null) {
                val trips = snapshot.toObjects(Trip::class.java)
                trySend(trips)
            }
        }
        awaitClose { subscription.remove() }
    }

    override fun getTripById(tripId: String): Flow<Trip?> = callbackFlow {
        val subscription = firestore.collection("trips").document(tripId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    trySend(snapshot.toObject(Trip::class.java))
                }
            }
        awaitClose { subscription.remove() }
    }
}
