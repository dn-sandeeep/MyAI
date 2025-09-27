package com.sandeep.response25

import kotlinx.serialization.Serializable
@Serializable
data class PromptTokensDetail(
    val modality: String,
    val tokenCount: Int
)