package com.finalproject.dnd_tracker.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        CharacterEntry::class,
        ResourceOption::class,
        CharacterResource::class
    ],
    version = 1

)
abstract class DndDatabase : RoomDatabase() {
}