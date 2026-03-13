package com.sandeep.geminiapitesting.ui.chat

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sandeep.geminiapitesting.data.model.ChatMessage
import com.sandeep.geminiapitesting.data.repository.GeminiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {
    private val repository = GeminiRepository()
    
    var selectedModel by mutableStateOf("gemini-2.0-flash")
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    private val _chatHistory = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatHistory: StateFlow<List<ChatMessage>> = _chatHistory.asStateFlow()

    fun postRequest(query: String) {
        viewModelScope.launch {
            if (query.isBlank()) return@launch

            val userMessage = ChatMessage(text = query, isUser = true)
            _chatHistory.update { it + userMessage }

            _isLoading.value = true
            try {
                val result = repository.generateContent(selectedModel, query)
                
                if (result.error != null) {
                    _chatHistory.update { 
                        it + ChatMessage(text = "API Error: ${result.error.message ?: "Unknown error"}", isUser = false) 
                    }
                    return@launch
                }
                
                val aiResponseText = result.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text 
                    ?: "Error: No response text found."
                val aiMessage = ChatMessage(text = aiResponseText, isUser = false)

                _chatHistory.update { it + aiMessage }

            } catch (e: Exception) {
                val errorMessage = "Error: Failed to connect or receive a response. (${e.message})"
                _chatHistory.update { it + ChatMessage(text = errorMessage, isUser = false) }
            } finally {
                _isLoading.value = false
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        repository.close()
    }
}
