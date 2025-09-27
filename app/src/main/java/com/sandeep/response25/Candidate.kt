package com.sandeep.response25

import kotlinx.serialization.Serializable


@Serializable
data class Candidate(
    val content: Content,
    val finishReason: String,
    val index: Int
)
