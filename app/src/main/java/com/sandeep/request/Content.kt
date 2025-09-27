package com.sandeep.request

import kotlinx.serialization.Serializable

@Serializable
data class Content(
    val parts: List<Part>
)