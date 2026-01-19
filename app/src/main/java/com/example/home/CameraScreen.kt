//package com.example.home
//
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.material3.Button
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.MutableState
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import com.example.home.Model.Screen
//import com.example.home.Model.ScreenData
//import kotlinx.serialization.decodeFromString
//import kotlinx.serialization.json.Json
//
//@Composable
//fun CameraScreen(jsonData : String,currentScreen: MutableState<String>) {
//    val json = Json { ignoreUnknownKeys = true }
//    val screens = json.decodeFromString<List<ScreenData>>(jsonData)
//
//    val cameraScreen = screens.find { it.id == "CameraScreen" }
//
//    if (cameraScreen != null) {
//        Column(
//            modifier = Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            cameraScreen.children?.forEach { child ->
//                when (child.type) {
//                    "ImageView" -> {
//                        ImageData(data = child)
//                    }
//
//                    "TextView" -> {
//                        TextComposableData(data = child)
//                    }
//
//                    "Button"->{
//                        Button(onClick = {  currentScreen.value = "HomeScreen"}) {
//                            child.text?.let { Text(text = it) }
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
