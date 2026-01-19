package com.example.home
import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.home.Model.Content
import com.example.home.Model.HomeScreenModel
import com.google.gson.Gson


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(currentScreen:MutableList<String>,context:Context) {
    val gson = Gson()
    val homeScreen = gson.fromJson(readJsonFromAssets(context,"HomeScreen.json"), HomeScreenModel::class.java)

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    homeScreen.appBar?.title?.let {
                        Text(text = it, fontSize = 24.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )}
                    },
            )
        },
        bottomBar = {
            BottomAppBarWithNavigation(currentScreen = currentScreen, context =context )
        }
    ){
    when (homeScreen.screenBody?.type) {
        "Column" -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 85.dp)

            ) {
                homeScreen.screenBody.content?.forEach { rowItem ->
                    item{RenderRowItem(currentScreen,rowItem)}
                }
            }
        }
    }
}
}

@Composable
fun RenderRowItem(currentScreen: MutableList<String>,rowItem: Content) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                currentScreen.add(rowItem.action?.path ?: "")
            },
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        rowItem.children?.forEach { childItem ->
            when (childItem.type) {
                "ImageView" -> childItem.src?.let { childItem.width?.toInt()
                    ?.let { it1 -> childItem.height?.let { it2 -> RenderImage(it, it1, it2.toInt()) } } }
                "TextView" -> childItem.text?.let { childItem.width?.let { it1 -> childItem.height?.let { it2 -> RenderText(it, it1.toInt(), it2.toInt()) } } }
            }
        }
    }
}

@Composable
fun RenderImage(imageUrl: String, width: Int, height: Int) {
    val painter: Painter = rememberAsyncImagePainter(imageUrl)
    Image(
        painter = painter,
        contentDescription = null,
        modifier = Modifier.size(width.dp, height.dp),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun RenderText(text: String, width: Int, height: Int) {
    Text(
        text = text,
        textAlign=TextAlign.Center,
        modifier = Modifier.size(width.dp, height.dp)
    )
}










