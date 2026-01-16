package com.yatra.templetrip.data.repository

import com.yatra.templetrip.data.api.ChatMessage
import com.yatra.templetrip.data.api.ChatRequest
import com.yatra.templetrip.data.api.YatraApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor(
    private val api: YatraApi
) {
    fun sendMessage(message: String, history: List<ChatMessage>): Flow<Result<String>> = flow {
        emit(Result.Loading)
        try {
            val request = ChatRequest(message = message, history = history)
            val response = api.chat(null, request)
            if (response.isSuccessful && response.body() != null) {
                emit(Result.Success(response.body()!!.response))
            } else {
                emit(Result.Error("Failed to get response", response.code()))
            }
        } catch (e: Exception) {
            emit(Result.Error(e.message ?: "Unknown error"))
        }
    }
}
