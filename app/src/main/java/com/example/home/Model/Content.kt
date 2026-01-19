package com.example.home.Model

import android.transition.Scene
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class Content(
    @SerializedName("action") val action: Action?= null,
    @SerializedName("children") val children: List<Children>?= null,
    @SerializedName("colors") val colors: List<Colors>?= null,
    @SerializedName("colorScenes") val colorScenes: List<Colors>?= null,
    @SerializedName("id") val id: String?= null,
    @SerializedName("type") val type: String?= null,
    @SerializedName("height") val height: String?= null,
    @SerializedName("src") val src: String?= null,
    @SerializedName("text") val text: String?= null,
    @SerializedName("width") val width: String?= null,
    @SerializedName("icon") val icon: String?= null,
    @SerializedName("buttonText") val buttonText: String?= null,
    @SerializedName("deviceName") val deviceName: String?= null,
    @SerializedName("deviceIcon") val deviceIcon: String?= null
)

@Serializable
data class Colors(
    @SerializedName("color") var color: String?= null,
    @SerializedName("name") var name: String?= null
)