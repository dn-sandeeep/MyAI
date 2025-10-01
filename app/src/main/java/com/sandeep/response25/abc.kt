package com.sandeep.response25

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName


@Serializable
data class abc(

    val candidates: List<CandidateX>? = null,
    val modelVersion: String? = null,
    val responseId: String? = null,
    val usageMetadata: UsageMetadataX? = null,

    @SerialName("error")
    val error: String? = null
)