package com.example.lab1.interfaces

import androidx.room.Dao
import androidx.room.Query
import com.example.lab1.db.ManufacturerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ManufacturerDao : BaseDao<ManufacturerEntity> {
    @Query("SELECT * FROM manufacturers ORDER BY name ASC")
    fun getAll(): Flow<List<ManufacturerEntity>>

    @Query("SELECT COUNT(*) FROM manufacturers")
    suspend fun count(): Int
}
