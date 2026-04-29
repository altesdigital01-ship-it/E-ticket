package com.e_ticket.data.remote.api

import retrofit2.http.Body
import retrofit2.http.POST

interface ChatApi {
    @POST("chat")
    suspend fun sendMessage(@Body request: ChatRequest): ChatResponse
}

data class ChatRequest(
    val message: String
)

data class ChatResponse(
    val reply: String
)
