package com.sandeep.response


import kotlinx.serialization.Serializable

@Serializable
data class Candidate(
    val avgLogprobs: Double,
    val content: ContentX,
    val finishReason: String
)