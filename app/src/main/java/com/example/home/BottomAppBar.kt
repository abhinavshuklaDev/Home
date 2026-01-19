package com.example.home

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.home.Model.BottomAppBar
import com.example.home.Model.Screen
import com.google.gson.Gson


@Composable
fun BottomAppBarWithNavigation(currentScreen:MutableList<String>,context: Context) {
    val gson = Gson()
    val bottomAppBarItems = gson.fromJson(readJsonFromAssets(context,"sample.json"), Screen::class.java).bottomAppBar
    BottomAppBar(
        modifier = Modifier
            .fillMaxWidth()
            .height(57.dp),
        containerColor = Color.White,
        contentColor = Color.Black,
        tonalElevation = 16.dp,
        contentPadding = PaddingValues(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(1f),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            for (item in bottomAppBarItems) {
                NavigationItem(currentScreen, item)
            }
        }
    }
}


@Composable
fun NavigationItem(currentScreen:MutableList<String>, bottomAppBar: BottomAppBar) {
    IconButton(
        onClick = {
            currentScreen.add(bottomAppBar.action?.path ?: "assets/HomeScreen.json")
        }
    ) {
        AsyncImage(
            model = bottomAppBar.icon,
            contentDescription = bottomAppBar.label,
            modifier = Modifier.size(32.dp)
        )
    }
}

