package com.sandeep.response25
import kotlinx.serialization.Serializable

@Serializable
data class CandidateX(
    val content: ContentX,
    val finishReason: String,
    val index: Int? = null
)