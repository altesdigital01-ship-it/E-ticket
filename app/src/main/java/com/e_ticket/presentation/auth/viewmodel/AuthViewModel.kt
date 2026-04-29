package com.e_ticket.presentation.auth.viewmodel

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.e_ticket.domain.model.UserRole
import com.e_ticket.domain.repository.AuthRepository
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    // Rate limiting: cooldown après chaque envoi OTP
    private val _otpCooldown = MutableStateFlow(0)
    val otpCooldown: StateFlow<Int> = _otpCooldown.asStateFlow()
    private var cooldownJob: Job? = null

    private var verificationTimeoutJob: Job? = null

    fun sendOtp(phone: String, activity: Activity) {
        if (_otpCooldown.value > 0) return // Rate limiting côté client

        _authState.value = AuthState.Loading

        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            override fun onVerificationCompleted(credential: com.google.firebase.auth.PhoneAuthCredential) {
                viewModelScope.launch {
                    try {
                        firebaseAuth.signInWithCredential(credential).addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                _authState.value = AuthState.Success
                            } else {
                                _authState.value = AuthState.Error(
                                    task.exception?.message ?: "Échec de la vérification automatique"
                                )
                            }
                        }
                    } catch (e: Exception) {
                        _authState.value = AuthState.Error(e.message ?: "Erreur inattendue")
                    }
                }
            }

            override fun onVerificationFailed(e: FirebaseException) {
                verificationTimeoutJob?.cancel()
                _authState.value = AuthState.Error(e.message ?: "Échec de la vérification")
            }

            override fun onCodeSent(
                verificationId: String,
                token: PhoneAuthProvider.ForceResendingToken
            ) {
                verificationTimeoutJob?.cancel()
                _authState.value = AuthState.CodeSent(verificationId)
                startOtpCooldown()
            }

            override fun onCodeAutoRetrievalTimeOut(verificationId: String) {
                // Timeout de récupération automatique — l'utilisateur doit saisir le code manuellement
                if (_authState.value is AuthState.Loading) {
                    _authState.value = AuthState.CodeSent(verificationId)
                }
            }
        }

        // Timeout de vérification : 90 secondes maximum
        verificationTimeoutJob = viewModelScope.launch {
            delay(90_000L)
            if (_authState.value is AuthState.Loading) {
                _authState.value = AuthState.Error(
                    "Le délai d'envoi du code OTP a expiré. Réessayez."
                )
            }
        }

        val options = PhoneAuthOptions.newBuilder(firebaseAuth)
            .setPhoneNumber(phone)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    fun verifyOtp(verificationId: String, otp: String, role: UserRole) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.verifyOtp(verificationId, otp, role)
            if (result.isSuccess) {
                _authState.value = AuthState.Success
            } else {
                _authState.value = AuthState.Error(
                    result.exceptionOrNull()?.message ?: "Code OTP invalide. Vérifiez et réessayez."
                )
            }
        }
    }

    fun resetState() {
        verificationTimeoutJob?.cancel()
        _authState.value = AuthState.Idle
    }

    private fun startOtpCooldown(seconds: Int = 30) {
        cooldownJob?.cancel()
        cooldownJob = viewModelScope.launch {
            for (i in seconds downTo 0) {
                _otpCooldown.value = i
                if (i > 0) delay(1000L)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        verificationTimeoutJob?.cancel()
        cooldownJob?.cancel()
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class CodeSent(val verificationId: String) : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}
