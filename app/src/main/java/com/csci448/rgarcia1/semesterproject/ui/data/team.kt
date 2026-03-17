package com.csci448.rgarcia1.semesterproject.ui.data

data class Team(
    var name: String,
    var pokemon: MutableList<Pokemon?> = MutableList(6) { null },
    var optimizationTarget: String = "...."
)