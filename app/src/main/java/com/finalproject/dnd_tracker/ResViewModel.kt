package com.finalproject.dnd_tracker

import androidx.lifecycle.ViewModel

class ResViewModel : ViewModel() {
    var characters = listOf(
        Character(
            id = 0,
            name = "Thorin",
            characterClass = "Barbarian",
            resources = listOf(
                Resource(name = "Rage", usesLeft = 2, maxUses = 2)
            )
        ),
        Character(
            id = 1,
            name = "Elara",
            characterClass = "Druid",
            resources = listOf(
                Resource(name = "Wildshape", usesLeft = 3, maxUses = 3)
            )
        )
    )
}