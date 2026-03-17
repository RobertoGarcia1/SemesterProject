package com.csci448.rgarcia1.semesterproject.ui.data

import androidx.compose.runtime.mutableStateListOf

object TeamManager {
    val teams = mutableStateListOf<Team>()
    var currentTeam: Team? = null
    fun createTeam(name: String) {
        val team = Team(name)
        teams.add(team)
    }
    fun deleteTeam(team: Team) {
        teams.remove(team)
        if (currentTeam == team) {
            currentTeam = null
        }
    }
    fun loadTeam(team: Team) {
        currentTeam = team
    }
}