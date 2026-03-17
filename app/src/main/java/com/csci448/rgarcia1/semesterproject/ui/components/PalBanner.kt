package com.csci448.rgarcia1.semesterproject.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable

@Composable
fun PalBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Red)
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text(
            text = "PAL",
            color = Color.White,
            fontSize = 36.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}