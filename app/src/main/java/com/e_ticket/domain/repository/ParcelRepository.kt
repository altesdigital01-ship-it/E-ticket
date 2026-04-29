package com.e_ticket.domain.repository

import com.e_ticket.domain.model.Parcel
import kotlinx.coroutines.flow.Flow

interface ParcelRepository {
    fun trackParcel(trackingNumber: String): Flow<Parcel?>
    fun getParcelsByUser(userId: String): Flow<List<Parcel>>
}
