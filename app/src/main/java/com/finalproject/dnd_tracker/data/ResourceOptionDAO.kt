package com.finalproject.dnd_tracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ResourceOptionDAO {
    @Query("SELECT * FROM resource_options ORDER BY resName")
    fun getAll(): Flow<List<ResourceOption>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(option: ResourceOption)
}