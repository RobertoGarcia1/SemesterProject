package com.csci448.rgarcia1.semesterproject.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.csci448.rgarcia1.semesterproject.R

@Composable
fun TeamButton(
    teamName: String,
    onTeamClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(Color.LightGray)
                .clickable { onTeamClick() },
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = teamName,
                fontSize = 18.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
        Box(
            modifier = Modifier
                .width(60.dp)
                .fillMaxHeight()
                .background(Color.Red)
                .clickable { onDeleteClick() },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.trashcan),
                contentDescription = "trashcan",
                modifier = Modifier.size(80.dp)
            )
        }

    }
}