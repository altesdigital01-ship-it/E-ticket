package com.e_ticket.data.remote

import com.e_ticket.domain.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // AUTHENTIFICATION
    @POST("api/auth/register")
    suspend fun register(@Body user: User): Response<AuthResponse>

    @POST("api/auth/login")
    suspend fun login(@Body credentials: LoginRequest): Response<AuthResponse>

    // SOCIÉTÉS (ADMIN)
    @POST("api/companies")
    suspend fun createCompany(@Body company: Company): Response<Company>

    @PATCH("api/companies/{id}/approve")
    suspend fun approveCompany(@Path("id") id: String): Response<Company>

    // TRAJETS
    @POST("api/trips")
    suspend fun createTrip(@Body trip: Trip): Response<Trip>

    @GET("api/trips")
    suspend fun getTrips(): Response<List<Trip>>

    // TICKETS
    @POST("api/tickets")
    suspend fun buyTicket(@Body ticketRequest: TicketRequest): Response<Ticket>

    @GET("api/tickets/verify/{qr_code}")
    suspend fun verifyTicket(@Path("qr_code") qrCode: String): Response<Ticket>
}

data class AuthResponse(val token: String, val user: User)
data class LoginRequest(val email: String, val phone: String) // Adapté selon votre logique
data class TicketRequest(val tripId: String, val userId: String, val amount: Double)
