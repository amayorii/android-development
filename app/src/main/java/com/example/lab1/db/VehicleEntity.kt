package com.example.lab1.db

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "vehicles",
    foreignKeys = [
        ForeignKey(
            entity = ManufacturerEntity::class,
            parentColumns = ["id"],
            childColumns = ["manufacturer_id"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["manufacturer_id"])]
)
data class VehicleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "manufacturer_id")
    val manufacturerId: Long,

    val model: String,

    @ColumnInfo(name = "vehicle_type")
    val vehicleType: String,

    val color: String = "",

    @ColumnInfo(name = "year_or_engine_volume")
    val yearOrEngineVolume: Int = 0,

    @ColumnInfo(name = "extra_type")
    val extraType: String = ""
)
