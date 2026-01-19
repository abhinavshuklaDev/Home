package com.example.home.Model
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable






@Serializable
data class Item(
    @SerializedName("id") val id: String,
    @SerializedName("action") val action: Action,
    @SerializedName("children") val children: List<ItemChild>?
)

@Serializable
data class ItemChild(
    @SerializedName("type") val type: String,
    @SerializedName("src") val src: String,
    @SerializedName("width") val width: String,
    @SerializedName("height") val height: String,
    @SerializedName("text") val text: String
)

@Serializable
data class ScreenData(
    @SerializedName("id") val id: String?=null,
    @SerializedName("children") val children: List<ScreenElement>?=null
)

@Serializable
data class ScreenElement(
    @SerializedName("type") val type: String?=null,
    @SerializedName("src") val src: String?=null,
    @SerializedName("width") val width: String?=null,
    @SerializedName("height") val height: String?=null,
    @SerializedName("text") val text: String?=null,
    @SerializedName("action") val action: Action?=null,
    @SerializedName("children") val children: List<ScreenElement>? = null
)





