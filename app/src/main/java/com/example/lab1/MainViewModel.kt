package com.example.lab1

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab1.db.AppDatabase
import com.example.lab1.db.ManufacturerEntity
import com.example.lab1.db.VehicleEntity
import com.example.lab1.interfaces.DialogState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TransportRepository(AppDatabase.getDatabase(application))

    val items: StateFlow<List<TransportItem>> = repository.getCombinedTransportItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val manufacturers: StateFlow<List<ManufacturerEntity>> = repository.manufacturers.getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activeDialog = MutableStateFlow<DialogState?>(null)

    init {
        viewModelScope.launch { repository.seedInitialDataIfEmpty() }
    }

    fun openDialog(dialog: DialogState) { activeDialog.value = dialog }
    fun dismissDialog() { activeDialog.value = null }

    fun saveCar(carId: Long?, manufacturerId: Long, model: String, color: String, year: Int) {
        saveAndDismiss {
            repository.vehicles.save(
                VehicleEntity(
                    id = carId ?: 0,
                    manufacturerId = manufacturerId,
                    model = model.trim(),
                    vehicleType = "CAR",
                    color = color.trim(),
                    yearOrEngineVolume = year
                )
            )
        }
    }

    fun saveMoto(motoId: Long?, manufacturerId: Long, model: String, engineVolume: Int, type: String) {
        saveAndDismiss {
            repository.vehicles.save(
                VehicleEntity(
                    id = motoId ?: 0,
                    manufacturerId = manufacturerId,
                    model = model.trim(),
                    vehicleType = "MOTORCYCLE",
                    yearOrEngineVolume = engineVolume,
                    extraType = type.trim()
                )
            )
        }
    }

    fun saveManufacturer(id: Long?, name: String, country: String) {
        saveAndDismiss {
            repository.manufacturers.save(
                ManufacturerEntity(
                    id = id ?: 0,
                    name = name.trim(),
                    country = country.trim()
                )
            )
        }
    }

    fun deleteManufacturer(manufacturer: ManufacturerEntity) {
        openDialog(
            DialogState.ConfirmDelete(
                title = "Видалити бренд",
                message = "Видалити бренд '${manufacturer.name}'? Також видаляться всі його авто та мотоцикли (Foreign Key CASCADE).",
                action = { repository.manufacturers.delete(manufacturer) }
            )
        )
    }

    fun deleteVehicle(id: Long, manufacturerId: Long, name: String) {
        openDialog(
            DialogState.ConfirmDelete(
                title = "Видалити транспорт",
                message = "Видалити '$name' з бази даних?",
                action = {
                    repository.vehicles.delete(
                        VehicleEntity(id = id, manufacturerId = manufacturerId, model = "", vehicleType = "")
                    )
                }
            )
        )
    }

    fun confirmDeleteAction(action: suspend () -> Unit) {
        saveAndDismiss(action)
    }

    private fun saveAndDismiss(block: suspend () -> Unit) {
        viewModelScope.launch {
            block()
            dismissDialog()
        }
    }
}
