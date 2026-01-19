package com.example.home.Model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class HomeScreenModel(
    @SerializedName("appBar") val appBar: AppBar?= null,
    @SerializedName("screenBody") val screenBody: ScreenBody?= null
)

@Serializable
data class Children(
    @SerializedName("height") val height: String?= null,
    @SerializedName("src") val src: String?= null,
    @SerializedName("text") val text: String?= null,
    @SerializedName("type") val type: String?= null,
    @SerializedName("width") val width: String?= null,
    @SerializedName("color") val color: String?= null,
    @SerializedName("name") val name: String?= null
)