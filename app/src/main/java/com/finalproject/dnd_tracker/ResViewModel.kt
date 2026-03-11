package com.finalproject.dnd_tracker

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.finalproject.dnd_tracker.data.DndDatabase
import com.finalproject.dnd_tracker.data.DndRepository
import kotlinx.coroutines.launch

class ResViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = DndRepository(DndDatabase.getDatabase(application))

    val characters = mutableStateListOf<Character>()

    var resourceOptions by mutableStateOf(
        listOf(
            Resource(name = "Rage", usesLeft = 2, maxUses = 2),
            Resource(name = "Wildshape", usesLeft = 3, maxUses = 3),
            Resource(name = "Channel Divinity", usesLeft = 2, maxUses = 3),
            Resource(name = "Divine Sense", usesLeft = 0, maxUses = 3),
        )
    )

    init {
        viewModelScope.launch {
            repository.prepopulateIfEmpty()
            repository.characters.collect { dbCharacters ->
                characters.clear()
                characters.addAll(dbCharacters)
            }
        }
    }

    fun addCharacter(name: String, characterClass: String, maxHp: Int, resources: List<Resource>) {
        viewModelScope.launch {
            repository.addCharacter(name, characterClass, maxHp, resources)
        }
    }

    fun changeCharHp(charId: Int, deltaHp: Int, isHealing: Boolean) {
        viewModelScope.launch {
            val character = characters.find { it.id == charId } ?: return@launch
            val newHp = if (isHealing) {
                (character.currHp + deltaHp).coerceAtMost(character.maxHp)
            } else {
                (character.currHp - deltaHp).coerceAtLeast(0)
            }
            repository.updateCharacterHp(charId, newHp)
        }
    }

    fun changeResUsesLeft(charId: Int, resName: String, newUsesLeft: Int) {
        viewModelScope.launch {
            repository.updateResourceUses(charId, resName, newUsesLeft)
        }
    }
}