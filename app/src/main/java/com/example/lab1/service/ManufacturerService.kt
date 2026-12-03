package com.example.lab1.service

import com.example.lab1.db.ManufacturerEntity
import com.example.lab1.interfaces.ManufacturerDao
import kotlinx.coroutines.flow.Flow

class ManufacturerService(
    private val manufacturerDao: ManufacturerDao
) : BaseService<ManufacturerEntity>(manufacturerDao, { it.id }) {

    fun getAll(): Flow<List<ManufacturerEntity>> = manufacturerDao.getAll()

    suspend fun count(): Int = manufacturerDao.count()
}
