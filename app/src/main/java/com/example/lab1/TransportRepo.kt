package com.example.lab1

import com.example.lab1.db.AppDatabase
import com.example.lab1.db.ManufacturerEntity
import com.example.lab1.db.VehicleEntity
import com.example.lab1.service.ManufacturerService
import com.example.lab1.service.VehicleService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class TransportRepository(db: AppDatabase) {

    val manufacturers = ManufacturerService(db.manufacturerDao())
    val vehicles = VehicleService(db.vehicleDao())

    suspend fun seedInitialDataIfEmpty() {
        if (manufacturers.count() != 0) return

        val bmwId = manufacturers.insert(ManufacturerEntity(name = "BMW", country = "Німеччина"))
        val toyotaId = manufacturers.insert(ManufacturerEntity(name = "Toyota", country = "Японія"))
        val yamahaId = manufacturers.insert(ManufacturerEntity(name = "Yamaha", country = "Японія"))

        vehicles.insert(VehicleEntity(manufacturerId = bmwId, model = "M3", vehicleType = "CAR", color = "Синій", yearOrEngineVolume = 2022))
        vehicles.insert(VehicleEntity(manufacturerId = toyotaId, model = "Camry", vehicleType = "CAR", color = "Чорний", yearOrEngineVolume = 2020))
        vehicles.insert(VehicleEntity(manufacturerId = yamahaId, model = "YZF-R6", vehicleType = "MOTORCYCLE", color = "Синій", yearOrEngineVolume = 600, extraType = "Sportbike"))
    }

    fun getCombinedTransportItems(): Flow<List<TransportItem>> {
        return combine(
            manufacturers.getAll(),
            vehicles.getAllWithManufacturer()
        ) { brandList, vehicleList ->
            buildList {
                if (brandList.isNotEmpty()) {
                    add(PopularBrandsItem(id = "brands_header", brands = brandList))
                }
                vehicleList.forEach { (v, m) ->
                    if (v.vehicleType == "CAR") {
                        add(
                            CarItem(
                                id = "car_${v.id}",
                                dbId = v.id,
                                manufacturerId = v.manufacturerId,
                                brand = m.name,
                                model = v.model,
                                color = v.color,
                                year = v.yearOrEngineVolume
                            )
                        )
                    } else {
                        add(
                            MotorcycleItem(
                                id = "moto_${v.id}",
                                dbId = v.id,
                                manufacturerId = v.manufacturerId,
                                brand = m.name,
                                model = v.model,
                                engineVolume = v.yearOrEngineVolume,
                                type = v.extraType.ifBlank { "Standard" }
                            )
                        )
                    }
                }
            }
        }
    }
}
