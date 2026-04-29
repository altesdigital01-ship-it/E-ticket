package com.e_ticket.data.repository

import com.e_ticket.domain.model.Parcel
import com.e_ticket.domain.repository.ParcelRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class ParcelRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : ParcelRepository {

    override fun trackParcel(trackingNumber: String): Flow<Parcel?> = callbackFlow {
        val query = firestore.collection("parcels")
            .whereEqualTo("trackingNumber", trackingNumber)
            .limit(1)

        val subscription = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            if (snapshot != null && !snapshot.isEmpty) {
                trySend(snapshot.documents[0].toObject(Parcel::class.java))
            } else {
                trySend(null)
            }
        }
        awaitClose { subscription.remove() }
    }

    override fun getParcelsByUser(userId: String): Flow<List<Parcel>> = callbackFlow {
        val subscription = firestore.collection("parcels")
            .whereEqualTo("senderId", userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    trySend(snapshot.toObjects(Parcel::class.java))
                }
            }
        awaitClose { subscription.remove() }
    }
}
