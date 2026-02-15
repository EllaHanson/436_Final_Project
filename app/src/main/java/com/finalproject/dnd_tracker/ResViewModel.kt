package com.finalproject.dnd_tracker

import androidx.lifecycle.ViewModel

class ResViewModel : ViewModel() {
    var resources = listOf(
        Resource(name = "Rage", usesLeft = 2, maxUses = 2),
        Resource(name = "Wildshape", usesLeft = 3, maxUses = 3)
        )
}