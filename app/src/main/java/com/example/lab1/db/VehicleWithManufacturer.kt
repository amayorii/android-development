package com.example.lab1.db

import androidx.room.Embedded
import androidx.room.Relation

data class VehicleWithManufacturer(
    @Embedded
    val vehicle: VehicleEntity,

    @Relation(
        parentColumn = "manufacturer_id",
        entityColumn = "id"
    )
    val manufacturer: ManufacturerEntity
)
