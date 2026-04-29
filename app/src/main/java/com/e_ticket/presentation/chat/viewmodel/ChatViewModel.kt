package com.e_ticket.presentation.chat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.e_ticket.data.remote.api.ChatApi
import com.e_ticket.data.remote.api.ChatRequest
import com.e_ticket.domain.model.Message
import com.e_ticket.domain.model.MessageSender
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatApi: ChatApi
) : ViewModel() {
    private val _messages = MutableStateFlow(listOf(
        Message(
            id = UUID.randomUUID().toString(),
            sender = MessageSender.AI,
            content = "Bonjour ! Je suis l'assistant E-Ticket BF. Comment puis-je vous aider ?",
            timestamp = System.currentTimeMillis()
        )
    ))
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()

    private val _isTyping = MutableStateFlow(false)
    val isTyping: StateFlow<Boolean> = _isTyping.asStateFlow()

    fun sendMessage(content: String) {
        if (content.isBlank()) return

        val userMessage = Message(
            id = UUID.randomUUID().toString(),
            sender = MessageSender.USER,
            content = content,
            timestamp = System.currentTimeMillis()
        )
        
        _messages.value += userMessage

        viewModelScope.launch {
            _isTyping.value = true
            
            try {
                // Priorité aux réponses locales pour les questions fréquentes (économie d'API)
                val localResponse = getLocalResponse(content)
                val finalResponse = if (localResponse != null) {
                    delay(800) // Petit délai pour simuler la réflexion
                    localResponse
                } else {
                    // Appel au backend pour interroger l'IA (OpenAI)
                    val response = chatApi.sendMessage(ChatRequest(content))
                    response.reply
                }

                val botMessage = Message(
                    id = UUID.randomUUID().toString(),
                    sender = MessageSender.AI,
                    content = finalResponse,
                    timestamp = System.currentTimeMillis()
                )
                _messages.value += botMessage
            } catch (_: Exception) {
                val errorMessage = Message(
                    id = UUID.randomUUID().toString(),
                    sender = MessageSender.AI,
                    content = "Désolé, j'ai du mal à me connecter à mon cerveau artificiel. Veuillez vérifier votre connexion ou réessayer plus tard.",
                    timestamp = System.currentTimeMillis()
                )
                _messages.value += errorMessage
            } finally {
                _isTyping.value = false
            }
        }
    }

    private fun getLocalResponse(input: String): String? {
        val lowerInput = input.lowercase()
        return when {
            lowerInput.contains("réserver") || lowerInput.contains("ticket") || lowerInput.contains("voyage") -> 
                "Pour réserver, cliquez sur 'Bus' sur l'écran d'accueil, choisissez vos villes et laissez-vous guider !"
            lowerInput.contains("paiement") || lowerInput.contains("orange") || lowerInput.contains("moov") || lowerInput.contains("payer") -> 
                "Nous supportons Orange Money et Moov Money. Vous recevrez une demande de confirmation (OTP) sur votre téléphone."
            lowerInput.contains("colis") || lowerInput.contains("envoyer") -> 
                "L'envoi de colis est disponible via l'onglet dédié. Vous pouvez même suivre l'emplacement du bus en temps réel !"
            lowerInput.contains("agent") || lowerInput.contains("humain") || lowerInput.contains("aide") && lowerInput.contains("direct") -> 
                "Je vous transfère vers un agent du support technique... Un instant s'il vous plaît."
            else -> null
        }
    }
}
