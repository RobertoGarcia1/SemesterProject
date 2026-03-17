package com.csci448.rgarcia1.semesterproject.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.csci448.rgarcia1.semesterproject.ui.components.NavButton
import com.csci448.rgarcia1.semesterproject.ui.components.PalBanner

@Composable
fun RecommendedTeamScreen(navController: NavController) {

    Column {
        PalBanner()
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "Recommended Team",
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            repeat(3) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    repeat(2) { index ->
                        NavButton(
                            text = "?",
                            modifier = Modifier.size(120.dp),
                            onClick = {
                                navController.navigate("pokemon_info")
                            },
                            enabled = true
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
            Spacer(modifier = Modifier.height(30.dp))
            NavButton(
                text = "Finalize",
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    navController.navigate("team_select") {
                        popUpTo("login")
                    }
                },
                enabled = true
            )
        }
    }
}