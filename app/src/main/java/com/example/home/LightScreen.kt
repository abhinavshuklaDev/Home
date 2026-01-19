package com.example.home

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.times
import coil.compose.rememberAsyncImagePainter
import com.example.home.Model.LightScreenModel
import com.github.skydoves.colorpicker.compose.AlphaTile
import com.github.skydoves.colorpicker.compose.HsvColorPicker
import com.github.skydoves.colorpicker.compose.rememberColorPickerController
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlin.math.roundToInt


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LightScreen(currentScreen:MutableList<String>,context:Context) {
    val json = Json { ignoreUnknownKeys = true }
    val lightScreen = json.decodeFromString<LightScreenModel>(readJsonFromAssets(context,"LightScreen.json"))
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            currentScreen.add("assets/HomeScreen.json")
                        },
                        modifier = Modifier
                            .background(Color.Transparent),

                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(lightScreen.appBar?.navigationIcon),
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
                        )
                    }},
                title = {
                    lightScreen.appBar?.title?.let{
                        Text(modifier = Modifier.padding(start = 120.dp),textAlign = TextAlign.Center,text = it, fontSize = 24.sp)
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            currentScreen.add(lightScreen.appBar?.actions?.path?:"SettingScreen")
                        },
                        modifier = Modifier
                            .background(Color.Transparent),
                    ){
                        Image(
                            painter = rememberAsyncImagePainter(lightScreen.appBar?.actions?.src),
                            contentDescription = null,
                            contentScale = ContentScale.Fit ,

                        )
                    }

                },
            )
        }
    ){
        Column(
            Modifier
                .padding(top = 50.dp)
                .height(200.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            lightScreen.screenBody?.content?.forEach { item->
                item.height?.toInt()
                    ?.let { it1 ->
                        item.width?.toInt()?.let { it2 ->
                            Modifier
                                .height(it1.dp)
                                .width(it2.dp)
                        }
                    }?.let {
                        item.text?.let { it1 ->
                            Text(
                                text = it1,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                color = Color.Black
                            )
                        }
                        Image(
                            painter = rememberAsyncImagePainter(item.src),
                            contentDescription =item.text.toString(),
                            modifier = it.fillMaxWidth()
                        )
                    }
            }

        }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 250.dp),
            content = {
           item {  BrightnessControl() }
            item { TabBar() }
                item { DataScreen(lightScreen = lightScreen) }
        })
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingData(currentScreen:MutableList<String>,context:Context) {
    val json = Json { ignoreUnknownKeys = true }
    val settingScreen = json.decodeFromString<LightScreenModel>(readJsonFromAssets(context,"LightScreen.json")).settingScreen

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            currentScreen.add( "assets/LightScreen.json")
                        },
                        modifier = Modifier
                            .background(Color.Transparent),
                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(settingScreen?.appBar?.navigationIcon),
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
                        )
                    }},
                title = {
                    settingScreen?.appBar?.title?.let{
                        Text(
                            text = it,
                            fontSize = 24.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
            )
        }
    ){
        Column(
            Modifier
                .padding(start = 16.dp, top = 60.dp, end = 16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            settingScreen?.screenBody?.content?.forEach { item->
                Card(
                    elevation = CardDefaults.cardElevation(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),

                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp, top = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = item.text?:"", fontSize = 19.sp,modifier = Modifier.padding(top=12.dp))
                        Row(horizontalArrangement = Arrangement.End) {
                            Text(text = item.deviceName?:"",fontSize = 19.sp, modifier = Modifier.padding(end=5.dp))
                            IconButton(
                                onClick = {
                                    currentScreen.add( "assets/LightScreen.json")
                                },
                                modifier = Modifier
                                    .background(Color.Transparent),
                            ) {
                                Image(
                                    painter = rememberAsyncImagePainter(item.icon),
                                    contentDescription = null,
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.padding(bottom = 8.dp).height(22.dp)
                                )
                            }

                        }
                    }
                }
                when(item.type){
                    "Button"->{
                        Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                            Button(onClick = { /*TODO*/ },colors = ButtonDefaults.buttonColors(Color.Red)) {
                                Text(text = item.buttonText?:"Delete device")
                            }
                        }
                    }
                }
            }
        }
    }
}





@Composable
fun TabBar() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Color", "Temperature")
    TabRow(
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 46.dp),
        selectedTabIndex = selectedTab,
        containerColor = Color.LightGray,
        contentColor = Color.Black,
        indicator = { tabPositions ->
            TabRowDefaults.Indicator(
                Modifier.tabIndicatorOffset(tabPositions[selectedTab])
            )
        },
        divider = { TabRowDefaults }
    ) {
        tabs.forEachIndexed { index, title ->
            Tab(
                text = { Text(title) },
                selected = selectedTab == index,
                onClick = { selectedTab = index }
            )
        }
    }
    when(selectedTab) {
        0 -> ColorPicker()
        1 -> ColorPicker()
    }
}

@Composable
fun DataScreen(lightScreen:LightScreenModel){
    lightScreen.screenBody?.content?.forEach {item->
        when(item.type){
            "Row"->Row(
                modifier= Modifier
                    .padding(top = 10.dp, start = 16.dp, end = 16.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            )
            {
                item.children?.forEach {rowItem ->
                    rowItem.text?.let { it1 -> Text(text = it1) }
                }
            }
            "ScenesTextView"->
                item.text?.let {
                    Text(
                        text = it,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp, start = 16.dp, end = 16.dp)
                    )
                }

            "LazyRow"->{
                FilledCardExample(lightScreen)
            }

            "ColorScenesTextView"->{
                item.text?.let {
                    Text(
                        text = it,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp, start = 16.dp, end = 16.dp)
                    )
                }
            }

            "ColorRow"->{
                ColorScenes(lightScreen)
            }
        }
    }
}

@Composable
fun ColorPicker() {
    val controller = rememberColorPickerController()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(all = 30.dp)
    ) {
        HsvColorPicker(
            modifier = Modifier
                .fillMaxWidth()
                .height(450.dp)
                .padding(10.dp),
            controller = controller,
            onColorChanged = {}
        )

        AlphaTile(
            modifier = Modifier
                .width(60.dp)
                .height(60.dp)
                .clip(RoundedCornerShape(6.dp)),
            controller = controller
        )
    }
}

@Composable
fun ColorScenes(lightScreen: LightScreenModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.SpaceEvenly
    ){
        lightScreen.screenBody?.content?.forEach{ content ->
                    content.colorScenes?.forEach{ item->
                        val colorInt = parseHexColor(item.color)
                        Card(
                            modifier = Modifier
                                .padding(8.dp)
                                .width(150.dp)
                                .height(190.dp),
                            shape = RectangleShape,
                            elevation = CardDefaults.cardElevation(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp)
                                    .background(color = colorInt)
                            )
                            item.name?.let { text->
                                Text(
                                    text = text,
                                    style =  MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(start = 8.dp),
                                )
                            }

                        }
                    }
                }
            }
}

fun parseHexColor(hex: String?): Color {
    val cleanHex = if (hex?.startsWith("#") == true) hex.substring(1) else hex
    val colorInt = cleanHex?.toLongOrNull(16)?.toInt() ?: 0

    return if (cleanHex?.length == 6) {
        Color(colorInt or -0x1000000)
    } else {
        Color(colorInt)
    }
}



@SuppressLint("SuspiciousIndentation")
@Composable
fun FilledCardExample(lightScreen: LightScreenModel){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.SpaceEvenly
    ){
     lightScreen.screenBody?.content?.forEach{ content ->
         content.colors?.forEach{ item->
                    val colorInt = parseHexColor(item.color)
                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .width(150.dp)
                            .height(190.dp),
                        shape = RectangleShape,
                        elevation = CardDefaults.cardElevation(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .background(color = colorInt)
                        )
                        item.name?.let { text->
                                Text(
                                    text = text,
                                    style =  MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(start = 8.dp),
                                )
                            }

                    }
                }
            }
    }
}

@Composable
fun BrightnessControl() {
    var sliderPosition by remember { mutableStateOf(0.5f) }
    val steps = 50
    val sliderRange = 0f..1f
    val sliderStep = (sliderRange.endInclusive - sliderRange.start) / steps
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp - 36.dp

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
            .height(50.dp)
            .background(Color.LightGray)
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    sliderPosition =
                        (sliderPosition + dragAmount.x / size.width).coerceIn(sliderRange)
                    sliderPosition = (sliderPosition / sliderStep).roundToInt() * sliderStep
                    change.consume()
                }
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(sliderPosition * screenWidth)
                .background(Color.Gray)
        )
        Box(
            modifier = Modifier
                .height(50.dp)
                .width(15.dp)
                .offset(x = sliderPosition * screenWidth - 5.dp)
                .background(Color.DarkGray, CircleShape)
        )

        val brightnessPercentage = (sliderPosition * 100).roundToInt()
        Text(
            text = "$brightnessPercentage% brightness",
            color = Color.White,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}













