package com.csci448.rgarcia1.semesterproject.ui.data

data class Pokemon(
    val id: Int = 0,
    val name: String = "",
    val type1: String = "",
    val type2: String? = null,
    val ability: String ="",
    val hiddenAbility: String? = null,
    val moveset: List<String> = listOf<String>(),
    val hp: Int = 0,
    val attack: Int = 0,
    val defense: Int = 0,
    val spAttack: Int = 0,
    val spDefense: Int = 0,
    val speed: Int = 0
)