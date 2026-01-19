package com.example.home

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.home.Model.HomeScreenModel
import com.google.gson.Gson

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MonitoringScreen(currentScreen:MutableList<String>, context: Context) {
    val gson = Gson()
    val homeScreen = gson.fromJson(readJsonFromAssets(context,"HomeScreen.json"), HomeScreenModel::class.java)

    Scaffold(
        modifier = Modifier
            .fillMaxHeight(),
        topBar = {
            TopAppBar(title = { homeScreen.appBar?.title?.let { Text(text = it, textAlign = TextAlign.Center) } })
        },
        bottomBar = {
            BottomAppBarWithNavigation(currentScreen = currentScreen, context =context )
        }
    ){
        when (homeScreen.screenBody?.type) {
            "Column" -> {
                Column(
                    modifier = Modifier
                        .padding(50.dp),
                ) {
                    homeScreen.screenBody.content?.forEach { rowItem ->
                        RenderRowItem(currentScreen,rowItem)
                    }
                }
            }
        }
    }
}