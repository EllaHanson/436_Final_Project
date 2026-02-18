package com.finalproject.dnd_tracker

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ResViewModel : ViewModel() {
    var resources by mutableStateOf(
        listOf(
            Resource(name = "Rage", usesLeft = 2, maxUses = 2),
            Resource(name = "Wildshape", usesLeft = 3, maxUses = 3),
            Resource(name = "Channel Divinity", usesLeft = 2, maxUses = 3),
            Resource(name = "Divine Sense", usesLeft = 0, maxUses = 3),
        )
    )

    fun changeResUsesLeft(resName: String, newUsesLeft: Int) {
        resources = resources.map { resource ->
            if (resource.name == resName && newUsesLeft in 0..resource.maxUses) {
                resource.copy(usesLeft = newUsesLeft)
            } else {
                resource
            }
        }
    }

}