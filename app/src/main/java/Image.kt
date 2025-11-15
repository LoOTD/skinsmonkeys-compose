package com.example.skinsmonkeys_compose

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.skinsmokeys_cmpose.R
import androidx.compose.ui.Alignment

@Composable
fun ImageSection(modifier: Modifier = Modifier) {
    androidx.compose.foundation.Image(
        painter = painterResource(id = R.drawable.fade_awp),
        contentDescription = "AWP Fade",
        modifier = Modifier
            .fillMaxWidth()
            .height(172.dp)
            .padding(top = 32.dp),
        contentScale = ContentScale.Crop
    )

    androidx.compose.foundation.Image(
        painter = painterResource(id = R.drawable.awp_green),
        contentDescription = "AWP_Green",
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .padding(top = 32.dp),
        contentScale = ContentScale.Crop
    )

    androidx.compose.foundation.Image(
        painter = painterResource(id = R.drawable.awp_girl),
        contentDescription = "AWP_NEON",
        modifier = Modifier
            .fillMaxWidth()
            .height(172.dp)
            .padding(top = 32.dp),
        contentScale = ContentScale.Crop
    )

    Row( modifier = Modifier
        .fillMaxWidth()
        .padding(top = 32.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically)
    {
        androidx.compose.foundation.Image(
            painter = painterResource(id = R.drawable.lore),
            contentDescription = "Current image",
            modifier = Modifier
                .weight(1f)
                .height(180.dp)
                .padding(end = 8.dp),
            contentScale = ContentScale.Crop
        )

        androidx.compose.foundation.Image( // ← Просто Image, без androidx.compose.foundation.
            painter = painterResource(id = R.drawable.frog),
            contentDescription = "Sticker frog",
            modifier = Modifier
                .weight(1f) // ← Добавьте weight для равного распределения
                .height(180.dp)
                .padding(start = 8.dp), // ← измените top на start
            contentScale = ContentScale.Crop
        )
    }

    Row( modifier = Modifier
        .fillMaxWidth()
        .padding(top = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically)
    {
        androidx.compose.foundation.Image(
            painter = painterResource(id = R.drawable.knife2),
            contentDescription = "Current image",
            modifier = Modifier
                .weight(1f)
                .height(180.dp)
                .padding(end = 8.dp),
            contentScale = ContentScale.Crop
        )

        androidx.compose.foundation.Image(
            painter = painterResource(id = R.drawable.knife1),
            contentDescription = "Sticker frog",
            modifier = Modifier
                .weight(1f)
                .height(180.dp)
                .padding(start = 8.dp),
            contentScale = ContentScale.Crop

        )
    }
}