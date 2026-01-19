package com.example.home.Model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class AppBar(
    @SerializedName("title") val title: String?= null,
    @SerializedName("type") val type: String?= null,
    @SerializedName("actions") val actions: Actions?= null,
    @SerializedName("navigationIcon") val navigationIcon: String?= null,
)