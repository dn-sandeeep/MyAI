package com.sandeep.response25
import kotlinx.serialization.Serializable

@Serializable
data class UsageMetadataX(
    val candidatesTokenCount: Int,
    val promptTokenCount: Int,
    val promptTokensDetails: List<PromptTokensDetailX>,
    val thoughtsTokenCount: Int? = null,
    val totalTokenCount: Int
)