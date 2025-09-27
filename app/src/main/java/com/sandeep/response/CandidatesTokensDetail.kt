package com.sandeep.response

import kotlinx.serialization.Serializable
@Serializable
data class CandidatesTokensDetail(
    val modality: String,
    val tokenCount: Int
)