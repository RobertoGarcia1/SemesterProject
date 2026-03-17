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
fun PokemonInfoScreen(navController: NavController) {
    Column {
        PalBanner()
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "Pokemon Information",
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text("Name: Example Pokemon")
            Spacer(modifier = Modifier.height(10.dp))
            Text("Type: Example Type")
            Spacer(modifier = Modifier.height(10.dp))
            Text("Stats: Coming Soon")
            Spacer(modifier = Modifier.height(30.dp))
            NavButton(
                text = "Back",
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    navController.popBackStack()
                },
                enabled = true
            )
        }
    }
}
