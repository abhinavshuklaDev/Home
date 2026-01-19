package com.example.home.Model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class SettingScreen(
    @SerializedName("appBar") val appBar: AppBar,
    @SerializedName("screenBody") val screenBody: ScreenBody
)