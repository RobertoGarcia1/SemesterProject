package com.csci448.rgarcia1.semesterproject.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.csci448.rgarcia1.semesterproject.R
import com.csci448.rgarcia1.semesterproject.ui.components.NavButton
import com.csci448.rgarcia1.semesterproject.ui.components.PalBanner

@Composable
fun TeamSelectScreen(navController: NavController) {

    var showDialog by remember { mutableStateOf(false) }
    var teamName by remember { mutableStateOf("") }

    Column {

        PalBanner()

        Column(modifier = Modifier.padding(24.dp)) {

            NavButton(
                "Create New Team",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                onClick = { showDialog = true },
                enabled = true
            )

            Spacer(modifier = Modifier.height(24.dp))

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
                        .clickable {
                            navController.navigate("pokemon_select")
                        },
                    contentAlignment = Alignment.CenterStart
                ) {

                    Text(
                        text = "Example Team 1",
                        fontSize = 18.sp,
                        modifier = Modifier.padding(start = 16.dp)
                    )

                }

                Box(
                    modifier = Modifier
                        .width(60.dp)
                        .fillMaxHeight()
                        .background(Color.DarkGray),
                    contentAlignment = Alignment.Center
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.trashcan),
                        contentDescription = "Trash",
                        modifier = Modifier.size(28.dp)
                    )

                }

            }

        }

    }

    if (showDialog) {

        AlertDialog(
            onDismissRequest = { showDialog = false },

            title = { Text("Name your team") },

            text = {

                OutlinedTextField(
                    value = teamName,
                    onValueChange = { teamName = it },
                    label = { Text("Team Name") }
                )

            },

            confirmButton = {

                NavButton(
                    "OK",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        showDialog = false
                        teamName = ""
                        navController.navigate("pokemon_select")
                    },
                    enabled = teamName.isNotBlank()
                )

            }

        )

    }

}