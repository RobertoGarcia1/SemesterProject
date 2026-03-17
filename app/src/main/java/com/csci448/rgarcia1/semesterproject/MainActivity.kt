package com.csci448.rgarcia1.semesterproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.csci448.rgarcia1.semesterproject.ui.theme.SemesterProjectTheme
import androidx.navigation.compose.*
import com.csci448.rgarcia1.semesterproject.ui.data.*
import com.csci448.rgarcia1.semesterproject.ui.screens.*
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if(TeamManager.teams.isEmpty()){
            TeamManager.createTeam("Example Team")
        }
        setContent {
            val navController = rememberNavController()
            NavHost(
                navController = navController, startDestination = "login"
            ){
                composable("login"){
                    LoginScreen(navController)
                }
                composable("team_select"){
                    TeamSelectScreen(navController)
                }
                composable("pokemon_select"){
                    PokemonSelectScreen(navController)
                }
                composable("pokemon_search"){
                    PokemonSearchScreen(navController)
                }
                composable("recommended_team"){
                    RecommendedTeamScreen(navController)
                }
                composable("loading_screen"){
                    LoadingScreen(navController)
                }
                composable("pokemon_info"){
                    PokemonInfoScreen(navController)
                }
            }

        }
    }
}
