package com.sandeep.response25

import kotlinx.serialization.Serializable
@Serializable
data class Content(
    val parts: List<Part>,
    val role: String
)