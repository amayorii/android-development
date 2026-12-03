package com.example.lab1.interfaces

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import com.example.lab1.db.VehicleEntity
import com.example.lab1.db.VehicleWithManufacturer
import kotlinx.coroutines.flow.Flow

@Dao
interface VehicleDao : BaseDao<VehicleEntity> {
    @Transaction
    @Query("SELECT * FROM vehicles")
    fun getAllWithManufacturer(): Flow<List<VehicleWithManufacturer>>
}
