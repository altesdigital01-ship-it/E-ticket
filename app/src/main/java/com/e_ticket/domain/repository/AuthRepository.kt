package com.e_ticket.domain.repository

import com.e_ticket.domain.model.User
import com.e_ticket.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<User?>
    suspend fun loginWithPhone(phoneNumber: String): Result<String>
    suspend fun verifyOtp(verificationId: String, otp: String, role: UserRole): Result<User>
    suspend fun logout()
    suspend fun getUserProfile(uid: String): User?
}
