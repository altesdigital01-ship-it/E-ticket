package com.e_ticket.domain.model

import java.util.Date

// ---- User ----
enum class UserRole { PASSENGER, AGENT, ADMIN }

data class User(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val role: UserRole = UserRole.PASSENGER,
    val companyId: String? = null,
    val profileImageUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

// ---- Company ----
enum class CompanyStatus { PENDING, ACTIVE, BLOCKED }

data class Company(
    val id: String = "",
    val name: String = "",
    val rccmNumber: String = "",
    val ownerName: String = "",
    val contact: String = "",
    val logoUrl: String = "",
    val status: CompanyStatus = CompanyStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis()
)

// ---- Trip ----
enum class TripStatus { ACTIVE, CLOSED, SCHEDULED, ONGOING, COMPLETED, CANCELLED }

data class Trip(
    val id: String = "",
    val busId: String = "",
    val companyId: String = "",
    val createdBy: String = "",
    val departureCity: String = "",
    val arrivalCity: String = "",
    val departureTime: Long = 0,
    val arrivalTime: Long = 0,
    val priceTicket: Double = 0.0,
    val priceColis: Double = 0.0,
    val price: Double = 0.0,
    val totalSeats: Int = 0,
    val availableSeats: Int = 0,
    val status: TripStatus = TripStatus.ACTIVE
)

// ---- Ticket ----
enum class TicketStatus { VALID, USED, CANCELLED, BOOKED, REFUNDED }

data class Ticket(
    val id: String = "",
    val tripId: String = "",
    val userId: String = "",
    val passengerId: String = "",
    val passengerName: String = "",
    val seatNumber: String = "",
    val qrCode: String = "",
    val qrCodeData: String = "",
    val pricePaid: Double = 0.0,
    val price: Double = 0.0,
    val bookingDate: Long = System.currentTimeMillis(),
    val status: TicketStatus = TicketStatus.VALID,
    val createdAt: Long = System.currentTimeMillis()
)

// ---- Parcel ----
enum class ParcelStatus { PENDING, IN_TRANSIT, DELIVERED, CANCELLED }

data class Parcel(
    val id: String = "",
    val tripId: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val senderPhone: String = "",
    val receiverName: String = "",
    val receiverPhone: String = "",
    val weight: Double = 0.0,
    val description: String = "",
    val price: Double = 0.0,
    val status: ParcelStatus = ParcelStatus.PENDING,
    val sentAt: Long = System.currentTimeMillis(),
    val trackingNumber: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

// ---- Bus ----
enum class BusType { STANDARD, VIP, MINIBUS }

data class Bus(
    val id: String = "",
    val companyId: String = "",
    val plateNumber: String = "",
    val busType: BusType = BusType.STANDARD,
    val totalSeats: Int = 0,
    val isActive: Boolean = true
)

// ---- Message ----
enum class MessageSender { USER, AI }
enum class MessageStatus { SENT, DELIVERED, READ }

data class Message(
    val id: String = "",
    val content: String = "",
    val sender: MessageSender = MessageSender.USER,
    val status: MessageStatus = MessageStatus.SENT,
    val timestamp: Long = System.currentTimeMillis()
)

// ---- TransportCompany (extended Company model for admin UI) ----
data class TransportCompany(
    val id: String = "",
    val name: String = "",
    val sigle: String = "",
    val rccm: String = "",
    val ifu: String = "",
    val city: String = "",
    val phone: String = "",
    val logoUrl: String = "",
    val status: CompanyStatus = CompanyStatus.PENDING,
    val rating: Float = 0f,
    val totalTrips: Int = 0,
    val isVerified: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
