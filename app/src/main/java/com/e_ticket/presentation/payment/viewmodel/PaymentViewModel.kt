package com.e_ticket.presentation.payment.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import javax.inject.Inject

@HiltViewModel
class PaymentViewModel @Inject constructor() : ViewModel() {

    private val _paymentState = MutableStateFlow<PaymentState>(PaymentState.Idle)
    val paymentState: StateFlow<PaymentState> = _paymentState.asStateFlow()

    fun processPayment(method: String, amount: Double) {
        viewModelScope.launch {
            _paymentState.value = PaymentState.Processing
            try {
                // Timeout de 60 secondes pour les opérateurs Mobile Money
                withTimeout(60_000L) {
                    // TODO: Intégrer l'API réelle (Orange Money, Moov, Wave)
                    // val response = paymentRepository.initiatePayment(method, amount)
                    // Pour l'instant, simulation — à remplacer par l'appel réel
                    kotlinx.coroutines.delay(3000)
                    val transactionId = "TRANS-${System.currentTimeMillis()}"
                    _paymentState.value = PaymentState.Success(transactionId)
                }
            } catch (e: TimeoutCancellationException) {
                _paymentState.value = PaymentState.Timeout(
                    "Le paiement via $method a expiré. Vérifiez votre connexion et réessayez."
                )
            } catch (e: Exception) {
                _paymentState.value = PaymentState.Error(
                    e.message ?: "Une erreur réseau est survenue lors du paiement."
                )
            }
        }
    }

    fun resetState() {
        _paymentState.value = PaymentState.Idle
    }
}

sealed class PaymentState {
    object Idle : PaymentState()
    object Processing : PaymentState()
    data class Success(val transactionId: String) : PaymentState()
    data class Error(val message: String) : PaymentState()
    data class Timeout(val message: String) : PaymentState()
}
