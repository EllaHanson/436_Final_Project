package com.finalproject.dnd_tracker

data class Character(
    val id: Int,
    val name: String,
    val characterClass: String,
    val resources: List<Resource>
)