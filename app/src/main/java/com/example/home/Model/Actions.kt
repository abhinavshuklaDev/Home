package com.example.home.Model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class Actions(
    @SerializedName("path") val path: String,
    @SerializedName("src") val src: String
)