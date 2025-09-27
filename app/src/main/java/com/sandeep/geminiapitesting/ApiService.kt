package com.sandeep.geminiapitesting

import androidx.annotation.OptIn
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.util.UnstableApi
import com.sandeep.request.Content
import com.sandeep.request.Part
import com.sandeep.request.RequestBody
import com.sandeep.response25.abc
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json


private const val API_KEY = "AIzaSyDBSyBGWEf7sTaf4Q9OcZLFvQmtfqM9Hm4"
private const val MODEL_NAME = "gemini-2.5-flash"

class ApiService : ViewModel() {
    var selectedModel by mutableStateOf("gemini-2.0-flash")
    private val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(
                Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                }
            )
        }
    }

    private val _responseText = MutableStateFlow("")
    var responseText: StateFlow<String> = _responseText

    @OptIn(UnstableApi::class)
    fun postRequest(query: String) {
        viewModelScope.launch {
                val url =
                    "https://generativelanguage.googleapis.com/v1beta/models/$selectedModel:generateContent?key=$API_KEY"


                val response: HttpResponse =
                    client.post(url) {
                        // Set the content type to application/json
                        contentType(ContentType.Application.Json)
                        // Set the request body using our data classes
                        setBody(
                            RequestBody(
                                contents = listOf(
                                    Content(
                                        parts = listOf(
                                            Part(
                                                query
                                            )
                                        )
                                    )
                                )
                            )
                        )
                    }
                _responseText.value = response.body<abc>().candidates.first().content.parts.first().text
        }
    }

    override fun onCleared() {
        super.onCleared()
        client.close()
    }
}




