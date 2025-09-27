package com.sandeep.response

import kotlinx.serialization.Serializable
import response.UsageMetadata

@Serializable
data class ResponseBody(
    val candidates: List<Candidate>,
    val modelVersion: String,
    val responseId: String,
    val usageMetadata: UsageMetadata
)