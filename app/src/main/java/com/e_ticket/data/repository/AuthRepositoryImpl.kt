package com.e_ticket.data.repository

import com.e_ticket.domain.model.User
import com.e_ticket.domain.model.UserRole
import com.e_ticket.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {

    override val currentUser: Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            val firebaseUser = firebaseAuth.currentUser
            if (firebaseUser != null) {
                val userRef = firestore.collection("users").document(firebaseUser.uid)
                val registration = userRef.addSnapshotListener { snapshot, error ->
                    if (error != null) {
                        return@addSnapshotListener
                    }
                    if (snapshot != null && snapshot.exists()) {
                        trySend(snapshot.toObject(User::class.java))
                    } else {
                        trySend(User(id = firebaseUser.uid, phone = firebaseUser.phoneNumber ?: ""))
                    }
                }
                // Cleanup snapshot listener when flow is closed
            } else {
                trySend(null)
            }
        }
        auth.addAuthStateListener(listener)
        awaitClose { 
            auth.removeAuthStateListener(listener)
        }
    }

    override suspend fun loginWithPhone(phoneNumber: String): Result<String> {
        // This usually requires an Activity for callbacks, returning a dummy or 
        // using a specific flow. For now, we'll keep the signature.
        return Result.success("dummy_verification_id")
    }

    override suspend fun verifyOtp(verificationId: String, otp: String, role: UserRole): Result<User> {
        return try {
            val credential = PhoneAuthProvider.getCredential(verificationId, otp)
            val result = auth.signInWithCredential(credential).await()
            val firebaseUser = result.user!!
            
            val userDoc = firestore.collection("users").document(firebaseUser.uid).get().await()
            val user = if (userDoc.exists()) {
                userDoc.toObject(User::class.java)!!
            } else {
                val newUser = User(
                    id = firebaseUser.uid, 
                    phone = firebaseUser.phoneNumber ?: "",
                    role = role
                )
                firestore.collection("users").document(firebaseUser.uid).set(newUser).await()
                newUser
            }
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout() {
        auth.signOut()
    }

    override suspend fun getUserProfile(uid: String): User? {
        return try {
            firestore.collection("users").document(uid).get().await().toObject(User::class.java)
        } catch (e: Exception) {
            null
        }
    }
}
