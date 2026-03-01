package com.finalproject.dnd_tracker

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ResViewModel : ViewModel() {
    val characters = mutableStateListOf(
        Character(
            id = 0,
            name = "Thorin",
            characterClass = "Barbarian",
            resources = listOf(
                Resource(name = "Rage", usesLeft = 2, maxUses = 2)
            ),
            currHp = 18,
            maxHp = 18
        ),
        Character(
            id = 1,
            name = "Elara",
            characterClass = "Druid",
            resources = listOf(
                Resource(name = "Wildshape", usesLeft = 3, maxUses = 3),
                Resource(name = "Channel Divinity", usesLeft = 1, maxUses = 2)
            ),
            currHp = 9,
            maxHp = 12
        )
    )

    var resourceOptions by mutableStateOf(
        listOf(
            Resource(name = "Rage", usesLeft = 2, maxUses = 2),
            Resource(name = "Wildshape", usesLeft = 3, maxUses = 3),
            Resource(name = "Channel Divinity", usesLeft = 2, maxUses = 3),
            Resource(name = "Divine Sense", usesLeft = 0, maxUses = 3),
        )
    )

    fun changeResUsesLeft(charId: Int, resName: String, newUsesLeft: Int) {
        val character = characters[charId]

        val newResourceCounts = character.resources.map { resource ->
            if (resource.name == resName && newUsesLeft in 0..resource.maxUses) {
                resource.copy(usesLeft = newUsesLeft)
            } else {
                resource
            }
        }

        characters[charId] = character.copy(resources = newResourceCounts)
    }

    fun changeCharHp(charId: Int, deltaHp: Int, isHealing: Boolean) {
        val character = characters[charId]
        val currHp = character.currHp

        var newHp = currHp

        if (isHealing) {
            newHp = currHp + deltaHp
            if (newHp > character.maxHp) {
                newHp = character.maxHp
            }
        } else {
            newHp = currHp - deltaHp
            if (newHp < 0) {
                newHp = 0
            }
        }

        characters[charId] = character.copy(currHp = newHp)

    }
}