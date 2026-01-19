package com.example.home.Model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable


@Serializable
data class Screen(
    val bottomAppBar: List<BottomAppBar>,
)

@Serializable
data class BottomAppBar(
    @SerializedName("action") val action: Action?=null,
    @SerializedName("icon") val icon: String?=null,
    @SerializedName("label") val label: String?=null
)