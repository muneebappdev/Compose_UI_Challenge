package com.speechify.composeuichallenge.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage




@Composable
fun SearchField(onValueChange: (String) -> Unit) {
    TextField(value = "", onValueChange = {}, placeholder = {
        Text("Search Books")
    })
}

@Composable
fun ListItems() {
    Box(
        modifier = Modifier
            .height(120.dp)
            .fillMaxWidth()
    ) {
        Row {
            AsyncImage(
                model = "",
                contentDescription = "",
                modifier = Modifier
                    .aspectRatio(3f / 4f)
                    .fillMaxHeight()
            )
        }
    }
}

//Animation
@Composable
fun Animations() {
    LazyColumn {
        items(100) {
            ListItems()
        }
    }
}