package com.example.lab1.interfaces

import com.example.lab1.CarItem
import com.example.lab1.MotorcycleItem
import com.example.lab1.db.ManufacturerEntity

sealed interface DialogState {
    data class CarForm(val car: CarItem? = null) : DialogState
    data class MotoForm(val moto: MotorcycleItem? = null) : DialogState
    data class ManufacturerForm(val manufacturer: ManufacturerEntity? = null) : DialogState
    data class ConfirmDelete(
        val title: String,
        val message: String,
        val action: suspend () -> Unit
    ) : DialogState
}
