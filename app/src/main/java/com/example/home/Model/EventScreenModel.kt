package com.example.home.Model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class EventScreenModel(
    @SerializedName("appBar") val appBar: AppBar?= null,
    @SerializedName("screenBody") val screenBody: ScreenBody?= null
)