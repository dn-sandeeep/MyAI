package com.sandeep.response25

import kotlinx.serialization.Serializable

@Serializable
data class abc(
    val candidates: List<CandidateX>,
    val modelVersion: String,
    val responseId: String,
    val usageMetadata: UsageMetadataX
)