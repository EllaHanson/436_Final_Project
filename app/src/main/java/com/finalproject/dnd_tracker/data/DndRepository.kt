package com.finalproject.dnd_tracker.data

import com.finalproject.dnd_tracker.Character
import com.finalproject.dnd_tracker.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DndRepository(private val db: DndDatabase) {

    val characters: Flow<List<Character>> = db.characterDAO().getAllWithResources()
        .map { list -> list.map { it.toDomain() } }

    suspend fun prepopulateIfEmpty() {
        if (db.characterDAO().getCount() == 0) {
            addCharacter("Thorin", "Barbarian", 18, listOf(Resource("Rage", 2, 2)))
            addCharacter(
                "Elara", "Druid", 12, listOf(
                    Resource("Wildshape", 3, 3),
                    Resource("Channel Divinity", 1, 2)
                )
            )
        }
    }

    suspend fun addCharacter(name: String, characterClass: String, maxHp: Int, resources: List<Resource>) {
        val charId = db.characterDAO().insert(
            CharacterEntry(name = name, charClass = characterClass, charLevel = 1, currHp = maxHp, maxHp = maxHp)
        )
        resources.forEach { resource ->
            val existing = db.resourceOptionDAO().getByName(resource.name)
            val resOptId = existing?.id
                ?: db.resourceOptionDAO().insert(ResourceOption(resName = resource.name, defaultMaxUses = resource.maxUses))
            db.characterResourceDAO().insert(
                CharacterResource(charId = charId, resOptId = resOptId, remUses = resource.usesLeft)
            )
        }
    }

    suspend fun updateCharacterHp(charId: Int, newHp: Int) {
        db.characterDAO().updateHp(charId.toLong(), newHp)
    }

    suspend fun updateResourceUses(charId: Int, resName: String, newUses: Int) {
        val resOpt = db.resourceOptionDAO().getByName(resName) ?: return
        db.characterResourceDAO().updateUses(charId.toLong(), resOpt.id, newUses)
    }

    private fun CharacterWithResources.toDomain(): Character {
        return Character(
            id = character.id.toInt(),
            name = character.name,
            characterClass = character.charClass,
            resources = resources.map {
                Resource(
                    name = it.resourceOption.resName,
                    usesLeft = it.characterResource.remUses,
                    maxUses = it.resourceOption.defaultMaxUses
                )
            },
            currHp = character.currHp,
            maxHp = character.maxHp
        )
    }
}