package com.sandeep.request

import kotlinx.serialization.Serializable

@Serializable
data class RequestBody(
    val contents: List<Content>
)