package com.sandeep.geminiapitesting.data.repository

import com.sandeep.geminiapitesting.BuildConfig
import com.sandeep.geminiapitesting.data.model.*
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
import kotlinx.serialization.json.Json

class GeminiRepository {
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

    suspend fun generateContent(model: String, query: String): GeminiResponse {
        val url = "https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent?key=${BuildConfig.API_KEY}"
        val response: HttpResponse = client.post(url) {
            contentType(ContentType.Application.Json)
            setBody(
                RequestBody(
                    contents = listOf(
                        Content(
                            parts = listOf(
                                Part(text = query)
                            )
                        )
                    )
                )
            )
        }
        return response.body<GeminiResponse>()
    }

    fun close() {
        client.close()
    }
}
