package com.example.home

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.home.Model.EventScreenModel
import com.example.home.Model.Screen
import com.example.home.Model.ScreenData
import com.google.gson.Gson
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AccountScreen(currentScreen:MutableList<String>, context: Context) {

    val gson = Gson()
    val eventScreen = gson.fromJson(readJsonFromAssets(context,"EventScreen.json"), EventScreenModel::class.java)

    Scaffold(
        topBar = {
            TopAppBar(title = { eventScreen.appBar?.title?.let { Text(text = it, textAlign = TextAlign.Center) } })
        },
        bottomBar = {
            BottomAppBarWithNavigation(currentScreen = currentScreen, context =context )
        }
    ) {
        when (eventScreen.screenBody?.type) {
            "Column" -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(500.dp)
                        .padding(50.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    eventScreen.screenBody.content?.forEach { item ->
                        item.src?.let { item.width?.toInt()
                            ?.let { it1 ->
                                item.height?.let { it2 ->
                                    RenderImage(it, it1, it2.toInt())
                                }
                            }
                        }

                        item.text?.let {
                            item.width?.let { it1 ->
                                item.height?.let { it2 ->
                                    RenderText(text = it, width = it1.toInt() , height = it2.toInt() )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
