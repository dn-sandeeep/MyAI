package com.sandeep.response

import kotlinx.serialization.Serializable
@Serializable
data class ContentX(
    val parts: List<PartX>,
    val role: String
)