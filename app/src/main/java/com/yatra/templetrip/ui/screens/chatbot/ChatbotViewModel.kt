package com.yatra.templetrip.ui.screens.chatbot

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yatra.templetrip.data.api.ChatMessage
import com.yatra.templetrip.data.repository.ChatRepository
import com.yatra.templetrip.data.repository.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChatbotUiState(
    val messages: List<ChatMessage> = listOf(
        ChatMessage(
            role = "assistant",
            content = "Namaste! 🙏 I am Nandi, your divine guide for this sacred Yatra. Ask me about temple timings, live crowd updates, or help planning your pilgrimage. Har Har Mahadev!"
        )
    ),
    val inputText: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ChatbotViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatbotUiState())
    val uiState = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.update { it.copy(inputText = text) }
    }

    fun sendMessage(customMessage: String? = null) {
        val messageToSend = customMessage ?: _uiState.value.inputText.trim()
        if (messageToSend.isBlank() || _uiState.value.isLoading) return

        // Add user message
        val userMessage = ChatMessage(role = "user", content = messageToSend)
        _uiState.update { 
            it.copy(
                messages = it.messages + userMessage,
                inputText = "",
                isLoading = true,
                error = null
            )
        }

        viewModelScope.launch {
            // Send history (last 10 messages)
            val history = _uiState.value.messages.takeLast(10)

            chatRepository.sendMessage(messageToSend, history).collect { result ->
                when (result) {
                    is Result.Success -> {
                        val botMessage = ChatMessage(role = "assistant", content = result.data)
                        _uiState.update { 
                            it.copy(
                                messages = it.messages + botMessage,
                                isLoading = false
                            )
                        }
                    }
                    is Result.Error -> {
                        val errorMessage = ChatMessage(
                            role = "assistant", 
                            content = "I apologize, but I'm having trouble connecting right now. Please try again later. 🙏"
                        )
                        _uiState.update { 
                            it.copy(
                                messages = it.messages + errorMessage,
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                    is Result.Loading -> {
                        // Already handled by isLoading = true
                    }
                }
            }
        }
    }
}
