package com.example.home.Model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class LightScreenModel(
    @SerializedName("appBar") val appBar: AppBar?= null,
    @SerializedName("screenBody") val screenBody: ScreenBody?= null,
    @SerializedName("settingScreen") val settingScreen: SettingScreen?= null
)