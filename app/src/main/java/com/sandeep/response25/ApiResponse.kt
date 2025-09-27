package com.sandeep.response25

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse(
    val candidates: List<Candidate>,
    val usageMetadata: UsageMetadata,
    val modelVersion: String,
    val responseId: String
)