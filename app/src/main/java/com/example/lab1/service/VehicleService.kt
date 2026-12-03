package com.example.lab1.service

import com.example.lab1.db.VehicleEntity
import com.example.lab1.db.VehicleWithManufacturer
import com.example.lab1.interfaces.VehicleDao
import kotlinx.coroutines.flow.Flow

class VehicleService(
    private val vehicleDao: VehicleDao
) : BaseService<VehicleEntity>(vehicleDao, { it.id }) {

    fun getAllWithManufacturer(): Flow<List<VehicleWithManufacturer>> =
        vehicleDao.getAllWithManufacturer()
}
