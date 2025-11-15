package com.example.skinsmonkeys_compose

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.skinsmokeys_cmpose.R

@Composable
fun Logo(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
    ) {
        androidx.compose.foundation.Image(
            painter = painterResource(id = R.drawable.logo_monkey),
            contentDescription = "Логотип Skins Monkey",
            modifier = Modifier.size(80.dp),
            contentScale = ContentScale.Fit
        )
    }
}