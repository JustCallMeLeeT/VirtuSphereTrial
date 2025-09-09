package com.example.pleaseimtired

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pleaseimtired.ui.theme.PLeaseImtiredTheme
import com.example.pleaseimtired.ui.theme.Translucent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PLeaseImtiredTheme {
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.fillMaxSize()) {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        MyMenu(modifier = Modifier.padding(innerPadding).fillMaxSize())
                    }
                }
            }
        }
    }
}

@Composable
fun MyMenu(modifier: Modifier = Modifier) {
    var currentIndex by remember { mutableStateOf(0) }
    val itemlist = listOf(
        Furni(name = "sofa", imageID = R.drawable.sofa),
    )

    fun updateIndex(offset: Int) {
        currentIndex = (currentIndex + offset + itemlist.size) % itemlist.size
    }


    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround,

        )
    {
        IconButton(onClick = {
            updateIndex(-1)
        }) {
            Icon(painter = painterResource(id = R.drawable.outline_add_24), contentDescription = "previous")
        }

        Circular(imageID = itemlist[currentIndex].imageID)


        IconButton(onClick = {
            updateIndex(1)
        }) {
            Icon(painter = painterResource(id = R.drawable.outline_add_2_24), contentDescription = "next")
        }
    }
}

@Composable
fun Circular(modifier: Modifier = Modifier, imageID: Int) {
    Box(
        modifier = modifier
            .size(140.dp)
            .clip(CircleShape)
            .border(width = 3.dp, color = Translucent, shape = CircleShape)
    ) {
        Image(painter = painterResource(id = imageID), contentDescription = null, contentScale = ContentScale.FillBounds, modifier = Modifier.fillMaxSize())
    }
}

data class Furni(var name: String, var imageID: Int)