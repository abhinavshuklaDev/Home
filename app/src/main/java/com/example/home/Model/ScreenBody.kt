package com.example.home.Model

import kotlinx.serialization.Serializable

@Serializable
data class ScreenBody(
    val content: List<Content>?= null,
    val type: String?= null
)