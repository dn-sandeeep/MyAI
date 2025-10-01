package com.sandeep.geminiapitesting

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val id: Long = System.currentTimeMillis() // For LazyColumn
)