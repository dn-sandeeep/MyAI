package com.sandeep.response25
import kotlinx.serialization.Serializable

@Serializable
data class PromptTokensDetailX(
    val modality: String,
    val tokenCount: Int
)