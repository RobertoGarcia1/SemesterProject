package com.csci448.rgarcia1.semesterproject.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.csci448.rgarcia1.semesterproject.ui.components.NavButton
import com.csci448.rgarcia1.semesterproject.ui.components.PalBanner
import com.csci448.rgarcia1.semesterproject.ui.data.TeamManager

@Composable
fun PokemonSelectScreen(navController: NavController) {
    val team = TeamManager.currentTeam
    var dropdownExpanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf("....") }
    val options = listOf(
        "....",
        "example option1",
        "example option2",
        "example option3"
    )

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        PalBanner()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = team?.name ?: "Team",
                fontSize = 22.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Team Optimized for:",
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Box {
                NavButton(
                    selectedOption,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { dropdownExpanded = true },
                    enabled = true
                )
                DropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false }
                ) {
                    options.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                selectedOption = option
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            repeat(3) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    repeat(2) {
                        NavButton(
                            text = "+",
                            modifier = Modifier.size(120.dp),
                            onClick = {
                                navController.navigate("pokemon_search")
                            },
                            enabled = true
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    navController.navigate("recommended_team")
                },
                enabled = selectedOption != "....",
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Next")
            }
        }
    }
}