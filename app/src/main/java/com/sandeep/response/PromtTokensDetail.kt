package com.sandeep.response

import kotlinx.serialization.Serializable

@Serializable
data class PromtTokensDetail(
    val modality: String,
    val tokenCount: Int
)