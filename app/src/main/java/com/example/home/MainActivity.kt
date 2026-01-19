package com.example.home

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.home.ui.theme.HomeTheme
import java.io.IOException
import java.io.InputStream

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HomeTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val context = applicationContext
                    NavigationScreen(context)
                }
            }
        }
    }
}

@Composable
fun NavigationScreen(context: Context) {
    val backStack = remember { mutableStateListOf("assets/HomeScreen.json") }

    BackHandler {
        if (backStack.size > 1) {
            backStack.removeLast()
        } else {
            (context as Activity).finish()
        }
    }
    val currentScreen = backStack.last()
    Column {
        when (currentScreen) {
            "assets/HomeScreen.json" -> HomeScreen(backStack,context)
            "assets/EventScreen.json" -> EventScreen(backStack,context)
            "assets/MonitoringScreen.json"-> MonitoringScreen(backStack, context)
            "assets/AccountScreen.json"-> AccountScreen(backStack, context)
            "assets/LightScreen.json" -> LightScreen(backStack,context)
            "SettingScreen"-> SettingData(backStack,context)

        }
    }
}


fun readJsonFromAssets(context: Context, filePath: String): String {
    return try {
        val inputStream: InputStream = context.assets.open(filePath)
        val size = inputStream.available()
        val buffer = ByteArray(size)
        inputStream.read(buffer)
        inputStream.close()
        String(buffer, Charsets.UTF_8)
    } catch (e: IOException) {
        e.printStackTrace()
        ""
    }
}



