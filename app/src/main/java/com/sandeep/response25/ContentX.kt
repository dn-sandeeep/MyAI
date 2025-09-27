package com.sandeep.response25
import kotlinx.serialization.Serializable

@Serializable
data class ContentX(
    val parts: List<PartX>,
    val role: String
)