package com.finalproject.dnd_tracker.data

import androidx.room.*

@Dao
interface CharacterResourceDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(characterResource: CharacterResource)

    @Query("UPDATE character_resource SET remUses = :remUses WHERE charId = :charId AND resOptId = :resOptId")
    suspend fun updateUses(charId: Long, resOptId: Long, remUses: Int)
}